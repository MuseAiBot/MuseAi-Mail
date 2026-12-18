package com.museai.mail

import android.annotation.SuppressLint
import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Environment
import android.os.Message
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.URLUtil
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.webkit.ProfileStore
import androidx.webkit.WebSettingsCompat
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature

/**
 * Live WebView pool, max [MAX_LIVE] at once (LRU eviction).
 *
 * Isolation rule: each account gets its own AndroidX WebView profile
 * named by its UUID. If attaching that profile fails at runtime the
 * pane FAILS CLOSED with an isolation error page. It never falls back
 * to the shared profile, because HUN and TAT sharing cookies while
 * looking isolated is worse than a visible error. The only shared-
 * profile path is a WebView too old for MULTI_PROFILE at all, which
 * MainActivity banners loudly.
 *
 * Navigation rule (ported from desktop policy.js): mail panes load
 * https in-pane only on the service's own hosts/domains or a known
 * auth host. Other https/mailto/tel links leave to the system
 * browser/app. data:/blob: top-level navigation is blocked. Surf Fed
 * browses https anywhere; http is upgraded to https.
 */
class WebPool(
    private val activity: Activity,
    private val darkMode: () -> Boolean = { true },
    private val onTitle: (accountUuid: String, title: String?) -> Unit,
    private val onFileChooser: (ValueCallback<Array<Uri>>, WebChromeClient.FileChooserParams) -> Unit,
    private val onNavigate: (accountUuid: String, url: String) -> Unit = { _, _ -> },
    private val onIsolationError: (account: Account) -> Unit = {}
) {
    companion object {
        const val MAX_LIVE = 3

        // Auth / SSO hosts a webmail login legitimately bounces
        // through. Same list as desktop/src/lib/policy.js.
        val AUTH_HOSTS = setOf(
            "accounts.google.com", "login.live.com", "login.microsoftonline.com",
            "login.yahoo.com", "appleid.apple.com", "idmsa.apple.com",
            "account.proton.me", "login.aol.com", "passport.yandex.com",
            "oauth.yandex.com", "nid.naver.com", "accounts.kakao.com",
            "ptlogin2.qq.com", "ssl.ptlogin2.qq.com", "reg.163.com",
            "dl.reg.163.com", "auth.zoho.com", "accounts.zoho.com",
            "login.orange.fr", "id.orange.fr", "login.mailgun.com",
            "dashboard.atomicmail.ai", "accounts.firefox.com"
        )

        // Providers that serve their own dark theme. In Auto mode we
        // neither invert nor algorithmically darken these, so dark
        // never becomes light.
        val NATIVE_DARK_SERVICES = setOf("proton", "tuta")
    }

    /** True when each account can have its own cookie/storage profile. */
    val multiProfileSupported: Boolean =
        WebViewFeature.isFeatureSupported(WebViewFeature.MULTI_PROFILE)

    // accessOrder = true gives LRU iteration order (eldest first).
    private val pool = LinkedHashMap<String, WebView>(MAX_LIVE + 1, 0.75f, true)
    private val accountsByUuid = mutableMapOf<String, Account>()
    private val cookieManagers = mutableMapOf<String, CookieManager>()
    private val displayed = mutableSetOf<String>()
    private val isolationFailed = mutableSetOf<String>()

    var surfStartUrl: String = "https://www.fedpromptly.com/"

    fun setDisplayed(uuids: Collection<String>) {
        displayed.clear()
        displayed.addAll(uuids)
    }

    @SuppressLint("SetJavaScriptEnabled")
    fun obtain(account: Account): WebView {
        pool[account.uuid]?.let { return it }
        evictIfNeeded()
        val webView = WebView(activity)
        accountsByUuid[account.uuid] = account
        val cookieManager = attachProfile(webView, account)
        if (cookieManager == null) {
            // Fail closed: no shared-profile fallback, no webmail load.
            isolationFailed += account.uuid
            webView.setBackgroundColor(Color.parseColor("#07101F"))
            webView.loadDataWithBaseURL(
                null,
                isolationErrorHtml(account),
                "text/html",
                "utf-8",
                null
            )
            pool[account.uuid] = webView
            onIsolationError(account)
            return webView
        }
        cookieManagers[account.uuid] = cookieManager
        configure(webView, account, cookieManager)
        pool[account.uuid] = webView
        // Profile MUST be set before loadUrl, or the account would load
        // (and sign in) inside the default/shared profile.
        webView.setBackgroundColor(Color.parseColor("#07101F"))
        webView.loadUrl(if (account.uuid == SURF_UUID) surfStartUrl else account.service().webmailUrl)
        return webView
    }

    fun peek(uuid: String): WebView? = pool[uuid]

    fun activeWebView(uuid: String?): WebView? = uuid?.let { pool[it] }

    fun destroy(uuid: String) {
        pool.remove(uuid)?.let { detachAndDestroy(it) }
        cookieManagers.remove(uuid)
        accountsByUuid.remove(uuid)
        displayed.remove(uuid)
        isolationFailed.remove(uuid)
    }

    fun destroyAll() {
        pool.values.forEach { detachAndDestroy(it) }
        pool.clear()
        cookieManagers.clear()
        accountsByUuid.clear()
        displayed.clear()
        isolationFailed.clear()
    }

    /**
     * Delete an account's session for real: destroy the live view,
     * clear its profile cookies/cache/history, delete the AndroidX
     * profile, then verify the profile is gone. Returns true only
     * when the wipe is verified. On a WebView without multi-profile
     * there is no per-account session to wipe without nuking every
     * account, so this returns false and the caller must say so.
     */
    fun wipeAccount(uuid: String): Boolean {
        val view = pool.remove(uuid)
        if (view != null) {
            try {
                view.stopLoading()
                view.clearHistory()
                view.clearFormData()
                view.clearCache(true)
            } catch (e: Exception) {
                // Continue to profile deletion regardless.
            }
            detachAndDestroy(view)
        }
        displayed.remove(uuid)
        accountsByUuid.remove(uuid)
        isolationFailed.remove(uuid)
        if (!multiProfileSupported) {
            cookieManagers.remove(uuid)
            return false
        }
        return try {
            val store = ProfileStore.getInstance()
            val profile = store.getProfile(uuid)
            if (profile != null) {
                try {
                    profile.cookieManager.removeAllCookies(null)
                    profile.cookieManager.flush()
                } catch (e: Exception) {
                    // Profile deletion below is the real wipe.
                }
            }
            cookieManagers.remove(uuid)?.let { cm ->
                try {
                    cm.removeAllCookies(null)
                    cm.flush()
                } catch (e: Exception) {
                    // Verified by getProfile check below.
                }
            }
            store.deleteProfile(uuid)
            store.getProfile(uuid) == null
        } catch (e: Exception) {
            false
        }
    }

    // ---------- dark mode ----------

    /**
     * Effective dark treatment for one account:
     * global off or pref off -> "off"
     * pref dark -> forced invert CSS only (algorithmic OFF)
     * pref auto -> algorithmic/native dark only (invert OFF), and
     *   nothing at all for native-dark providers. Never both, so
     *   already-dark webmail is never double-darkened or inverted
     *   back to light.
     */
    private fun effectiveDark(account: Account): String {
        if (!darkMode()) return "off"
        return when (account.darkPref.lowercase()) {
            "off" -> "off"
            "dark" -> "dark"
            else -> "auto"
        }
    }

    private fun algorithmicSupported(): Boolean =
        WebViewFeature.isFeatureSupported(WebViewFeature.ALGORITHMIC_DARKENING)

    fun applyDarkToAll() {
        pool.forEach { (uuid, view) ->
            val account = accountsByUuid[uuid] ?: return@forEach
            applyDark(view, account)
        }
    }

    fun applyDark(view: WebView, account: Account) {
        val mode = effectiveDark(account)
        val nativeDark = account.serviceId in NATIVE_DARK_SERVICES
        val algorithmic = mode == "auto" && !nativeDark && algorithmicSupported()
        if (algorithmicSupported()) {
            try {
                WebSettingsCompat.setAlgorithmicDarkeningAllowed(view.settings, algorithmic)
            } catch (e: Exception) {
                // Older WebView: invert fallback below still applies.
            }
        }
        // Invert only for forced Dark, or Auto when algorithmic
        // darkening is unavailable and the provider is not native-dark.
        val invert = mode == "dark" ||
            (mode == "auto" && !nativeDark && !algorithmicSupported())
        if (!invert) {
            view.evaluateJavascript(
                "var e=document.getElementById('museai-dark');if(e)e.remove();",
                null
            )
            return
        }
        val css = "html{background:#07101f!important;filter:invert(0.92) hue-rotate(185deg) saturate(0.82) brightness(0.94)!important}" +
            "img,video,canvas,picture{filter:invert(1) hue-rotate(180deg)!important}"
        val js = "(function(){var e=document.getElementById('museai-dark');" +
            "if(!e){e=document.createElement('style');e.id='museai-dark';document.documentElement.appendChild(e);}" +
            "e.textContent=" + org.json.JSONObject.quote(css) + ";})();"
        view.evaluateJavascript(js, null)
    }

    // ---------- navigation policy ----------

    private fun hostMatches(host: String, domain: String): Boolean =
        host == domain || host.endsWith(".$domain")

    private fun serviceHosts(account: Account): Set<String> {
        val service = account.service()
        val hosts = mutableSetOf<String>()
        for (u in listOf(service.webmailUrl, service.loginUrl, account.customUrl ?: "")) {
            if (u.isNotBlank()) {
                try {
                    Uri.parse(u).host?.lowercase()?.let { hosts += it }
                } catch (e: Exception) {
                    // Ignore malformed catalog/custom URL.
                }
            }
        }
        service.domains.forEach { hosts += it.lowercase() }
        return hosts
    }

    /** https on the service's own hosts/domains or a known auth host. */
    fun isAllowedInPane(account: Account, uri: Uri): Boolean {
        if (uri.scheme?.lowercase() != "https") return false
        val host = uri.host?.lowercase() ?: return false
        if (AUTH_HOSTS.any { hostMatches(host, it) }) return true
        return serviceHosts(account).any { hostMatches(host, it) }
    }

    private fun openExternal(uri: Uri) {
        try {
            activity.startActivity(
                Intent(Intent.ACTION_VIEW, uri)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
        } catch (e: Exception) {
            Toast.makeText(
                activity,
                "No app found for ${uri.scheme} links",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    /**
     * Returns true when the navigation was handled (blocked, sent
     * external, or upgraded) and the WebView must not load it as-is.
     */
    private fun handleNavigation(view: WebView, account: Account, uri: Uri, isMainFrame: Boolean): Boolean {
        val scheme = uri.scheme?.lowercase() ?: return true
        if (!isMainFrame) {
            // Subframes (captcha, embeds): https only, never data/blob
            // surprises at top level; frames stay frames.
            return scheme != "https" && scheme != "about"
        }
        val isSurf = account.uuid == SURF_UUID
        return when (scheme) {
            "about" -> uri.toString() != "about:blank"
            "https" -> {
                if (isSurf || isAllowedInPane(account, uri)) {
                    false
                } else {
                    // External https link from mail: system browser,
                    // never inside the signed-in account frame.
                    openExternal(uri)
                    true
                }
            }
            "http" -> {
                val upgraded = uri.buildUpon().scheme("https").build()
                if (isSurf || isAllowedInPane(account, upgraded)) {
                    Toast.makeText(activity, "Upgraded to https", Toast.LENGTH_SHORT).show()
                    view.loadUrl(upgraded.toString())
                } else {
                    openExternal(upgraded)
                }
                true
            }
            "mailto", "tel" -> {
                openExternal(uri)
                true
            }
            "data", "blob" -> {
                Toast.makeText(
                    activity,
                    "Blocked $scheme link in mail pane",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }
            else -> {
                Toast.makeText(
                    activity,
                    "Blocked ${scheme} link",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }
        }
    }

    // ---------- internals ----------

    private fun evictIfNeeded() {
        while (pool.size >= MAX_LIVE) {
            val victim = pool.keys.firstOrNull { it !in displayed } ?: return
            destroy(victim)
        }
    }

    private fun detachAndDestroy(webView: WebView) {
        (webView.parent as? ViewGroup)?.removeView(webView)
        webView.stopLoading()
        webView.webChromeClient = null
        webView.destroy()
    }

    private fun isolationErrorHtml(account: Account): String =
        "<html><body style=\"background:#07101f;color:#f2f4ff;font-family:sans-serif;padding:24px\">" +
            "<h2>Isolation error</h2>" +
            "<p>MuseAi-Mail could not attach the isolated profile for " +
            account.label.replace("<", "").replace(">", "") +
            ", so this pane was not loaded. Loading it in a shared " +
            "profile could mix this account's sign-in with another " +
            "account's.</p><p>Update Android System WebView, then " +
            "restart MuseAi-Mail.</p></body></html>"

    /**
     * Give this account its own profile (cookies + storage) named by
     * its UUID. Returns null when multi-profile is supported but
     * attaching fails: the caller fails closed. Shared default
     * profile is returned only when MULTI_PROFILE is unavailable on
     * this WebView at all (bannered in MainActivity).
     */
    private fun attachProfile(webView: WebView, account: Account): CookieManager? {
        if (multiProfileSupported) {
            return try {
                val profile = ProfileStore.getInstance()
                    .getOrCreateProfile(account.uuid)
                WebViewCompat.setProfile(webView, profile.name)
                val cm = profile.cookieManager
                cm.setAcceptCookie(true)
                cm.setAcceptThirdPartyCookies(webView, true)
                cm
            } catch (e: Exception) {
                null
            }
        }
        val cm = CookieManager.getInstance()
        cm.setAcceptCookie(true)
        cm.setAcceptThirdPartyCookies(webView, true)
        return cm
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun configure(webView: WebView, account: Account, cookieManager: CookieManager) {
        with(webView.settings) {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            loadsImagesAutomatically = true
            mediaPlaybackRequiresUserGesture = true
            setSupportMultipleWindows(true)
            javaScriptCanOpenWindowsAutomatically = true
            builtInZoomControls = true
            displayZoomControls = false
            loadWithOverviewMode = true
            useWideViewPort = true
            // Webmail must never see a "wv" WebView user agent if it can
            // be helped: several providers block embedded sign-in. A
            // plain Chrome-like UA keeps sign-in pages working.
            userAgentString = userAgentString
                ?.replace("; wv", "")
                ?.replace("Version/4.0 ", "")
            mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
        }
        webView.setBackgroundColor(Color.parseColor("#07101F"))
        applyDark(webView, account)

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String?) {
                super.onPageFinished(view, url)
                applyDark(view, account)
                if (!url.isNullOrBlank()) onNavigate(account.uuid, url)
            }

            override fun doUpdateVisitedHistory(view: WebView, url: String?, isReload: Boolean) {
                super.doUpdateVisitedHistory(view, url, isReload)
                if (!url.isNullOrBlank()) onNavigate(account.uuid, url)
            }

            override fun shouldOverrideUrlLoading(
                view: WebView,
                request: WebResourceRequest
            ): Boolean {
                val url = request.url ?: return true
                return handleNavigation(view, account, url, request.isForMainFrame)
            }
        }

        webView.webChromeClient = object : WebChromeClient() {
            override fun onReceivedTitle(view: WebView, title: String?) {
                onTitle(account.uuid, title)
            }

            override fun onShowFileChooser(
                view: WebView,
                filePathCallback: ValueCallback<Array<Uri>>,
                fileChooserParams: FileChooserParams
            ): Boolean {
                onFileChooser(filePathCallback, fileChooserParams)
                return true
            }

            // Popups (OAuth windows, target=_blank) stay in the SAME
            // account profile and obey the same navigation policy:
            // allowed hosts load into this pane, everything else
            // goes external. A popup whose profile cannot attach is
            // destroyed, never loaded shared.
            override fun onCreateWindow(
                view: WebView,
                isDialog: Boolean,
                isUserGesture: Boolean,
                resultMsg: Message
            ): Boolean {
                val popup = WebView(activity)
                if (attachProfile(popup, account) == null) {
                    popup.destroy()
                    onIsolationError(account)
                    return false
                }
                popup.settings.javaScriptEnabled = true
                popup.settings.domStorageEnabled = true
                popup.setBackgroundColor(Color.parseColor("#07101F"))
                popup.webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(
                        popupView: WebView,
                        request: WebResourceRequest
                    ): Boolean {
                        val url = request.url ?: return true
                        val handled = handleNavigation(webView, account, url, true)
                        if (!handled) webView.loadUrl(url.toString())
                        popupView.destroy()
                        return true
                    }
                }
                val transport = resultMsg.obj as? WebView.WebViewTransport
                    ?: return false
                transport.webView = popup
                resultMsg.sendToTarget()
                return true
            }
        }

        webView.setDownloadListener { url, userAgent, contentDisposition, mimeType, _ ->
            try {
                if (!url.startsWith("https://")) {
                    Toast.makeText(
                        activity,
                        "Blocked non-https download",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setDownloadListener
                }
                val request = DownloadManager.Request(Uri.parse(url))
                // Cookies from THIS account's profile, so signed-in
                // attachment downloads do not bounce to a login page.
                cookieManager.getCookie(url)?.let { request.addRequestHeader("Cookie", it) }
                if (!userAgent.isNullOrBlank()) {
                    request.addRequestHeader("User-Agent", userAgent)
                }
                request.setMimeType(mimeType)
                request.setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                )
                request.setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    URLUtil.guessFileName(url, contentDisposition, mimeType)
                )
                val dm = activity.getSystemService(Context.DOWNLOAD_SERVICE)
                    as DownloadManager
                dm.enqueue(request)
                Toast.makeText(activity, "Downloading", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(activity, "Download failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
