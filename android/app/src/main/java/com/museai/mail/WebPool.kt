package com.museai.mail

import android.annotation.SuppressLint
import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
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
import androidx.webkit.WebViewCompat
import androidx.webkit.WebSettingsCompat
import androidx.webkit.WebViewFeature
import android.graphics.Color

/**
 * Live WebView pool, max [MAX_LIVE] at once (LRU eviction).
 *
 * Real webmail is heavy: 14 live webviews would be the Microsoft Store
 * bloat all over again. Single = 1 live, split = 2-3 live, stack is a
 * preview list with no live webviews. Evicted accounts keep their
 * profile cookies, so reopening one is still signed in.
 */
class WebPool(
    private val activity: Activity,
    private val darkMode: () -> Boolean = { true },
    private val onTitle: (accountUuid: String, title: String?) -> Unit,
    private val onFileChooser: (ValueCallback<Array<Uri>>, WebChromeClient.FileChooserParams) -> Unit
) {
    companion object {
        const val MAX_LIVE = 3
    }

    /** True when each account can have its own cookie/storage profile. */
    val multiProfileSupported: Boolean =
        WebViewFeature.isFeatureSupported(WebViewFeature.MULTI_PROFILE)

    // accessOrder = true gives LRU iteration order (eldest first).
    private val pool = LinkedHashMap<String, WebView>(MAX_LIVE + 1, 0.75f, true)
    private val cookieManagers = mutableMapOf<String, CookieManager>()
    private val displayed = mutableSetOf<String>()

    fun setDisplayed(uuids: Collection<String>) {
        displayed.clear()
        displayed.addAll(uuids)
    }

    @SuppressLint("SetJavaScriptEnabled")
    fun obtain(account: Account): WebView {
        pool[account.uuid]?.let { return it }
        evictIfNeeded()
        val webView = WebView(activity)
        val cookieManager = attachProfile(webView, account)
        cookieManagers[account.uuid] = cookieManager
        configure(webView, account, cookieManager)
        pool[account.uuid] = webView
        // Profile MUST be set before loadUrl, or the account would load
        // (and sign in) inside the default/shared profile.
        webView.setBackgroundColor(Color.parseColor("#07101F"))
        webView.loadUrl(if (account.uuid == SURF_UUID) surfStartUrl else account.service().webmailUrl)
        return webView
    }

    var surfStartUrl: String = "https://www.fedpromptly.com/"
    fun applyDarkToAll() { pool.values.forEach { injectDark(it) } }
    fun injectDark(view: WebView) {
        if (!darkMode()) {
            view.evaluateJavascript("var e=document.getElementById('museai-dark');if(e)e.remove();", null)
            return
        }
        val css = "html{background:#07101f!important;filter:invert(0.92) hue-rotate(185deg) saturate(0.82) brightness(0.94)!important}" +
            "img,video,canvas,picture{filter:invert(1) hue-rotate(180deg)!important}"
        val js = "(function(){var e=document.getElementById('museai-dark');" +
            "if(!e){e=document.createElement('style');e.id='museai-dark';document.documentElement.appendChild(e);}" +
            "e.textContent=" + org.json.JSONObject.quote(css) + ";})();"
        view.evaluateJavascript(js, null)
    }
    fun peek(uuid: String): WebView? = pool[uuid]

    fun activeWebView(uuid: String?): WebView? = uuid?.let { pool[it] }

    fun destroy(uuid: String) {
        pool.remove(uuid)?.let { detachAndDestroy(it) }
        cookieManagers.remove(uuid)
        displayed.remove(uuid)
    }

    fun destroyAll() {
        pool.values.forEach { detachAndDestroy(it) }
        pool.clear()
        cookieManagers.clear()
        displayed.clear()
    }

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

    /**
     * Give this account its own profile (cookies + storage) named by its
     * UUID. Fallback when MULTI_PROFILE is unavailable: shared default
     * profile, which means only one signed-in account per service —
     * MainActivity shows a banner saying exactly that.
     */
    private fun attachProfile(webView: WebView, account: Account): CookieManager {
        if (multiProfileSupported) {
            try {
                val profile = ProfileStore.getInstance()
                    .getOrCreateProfile(account.uuid)
                WebViewCompat.setProfile(webView, profile.name)
                val cm = profile.cookieManager
                cm.setAcceptCookie(true)
                cm.setAcceptThirdPartyCookies(webView, true)
                return cm
            } catch (e: Exception) {
                // Fall through to shared profile rather than crash.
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
        if (WebViewFeature.isFeatureSupported(WebViewFeature.ALGORITHMIC_DARKENING)) {
            WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.settings, darkMode())
        }

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String?) {
                super.onPageFinished(view, url)
                injectDark(view)
            }
            override fun shouldOverrideUrlLoading(
                view: WebView,
                request: WebResourceRequest
            ): Boolean {
                val url = request.url ?: return false
                return when (url.scheme?.lowercase()) {
                    "http", "https", "about", "data", "blob" -> false
                    else -> {
                        // mailto:, tel:, intent:, market: etc. leave the app.
                        try {
                            activity.startActivity(
                                Intent(Intent.ACTION_VIEW, url)
                                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            )
                        } catch (e: Exception) {
                            Toast.makeText(
                                activity,
                                "No app found for ${url.scheme} links",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        true
                    }
                }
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

            // Popups (OAuth windows, target=_blank) open in the SAME
            // account profile and load into this pane, never a new
            // shared-profile window that would lose the sign-in.
            override fun onCreateWindow(
                view: WebView,
                isDialog: Boolean,
                isUserGesture: Boolean,
                resultMsg: Message
            ): Boolean {
                val popup = WebView(activity)
                attachProfile(popup, account)
                popup.settings.javaScriptEnabled = true
                popup.settings.domStorageEnabled = true
                popup.webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(
                        popupView: WebView,
                        request: WebResourceRequest
                    ): Boolean {
                        val url = request.url?.toString() ?: return true
                        webView.loadUrl(url)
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
                if (url.startsWith("blob:") || url.startsWith("data:")) {
                    Toast.makeText(
                        activity,
                        "This download type is not supported yet",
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
