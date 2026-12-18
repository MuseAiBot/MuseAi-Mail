package com.museai.mail

import android.app.AlertDialog
import android.content.Intent
import android.content.res.Configuration
import android.graphics.BitmapFactory
import android.graphics.Color
import android.widget.ImageView
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.net.toUri

/**
 * MuseAi-Mail Android v0.2.1.
 *
 * Simple webview app, clean frame: each mail service opens its own
 * webmail in an isolated webview, sub-account icons GM1/GM2 with +
 * below to add, rename to HUN/TAT style, pencil icon upper right
 * corner of the icon. No IMAP/OAuth protocol client, no ads, no
 * subscription begging, no social clutter.
 */
class MainActivity : ComponentActivity() {

    private lateinit var state: AppState
    private lateinit var pool: WebPool
    private lateinit var railContainer: LinearLayout
    private lateinit var contentContainer: FrameLayout
    private lateinit var modeBar: LinearLayout
    private val unread = mutableMapOf<String, Int>()
    private var lastTouchedUuid: String? = null
    private var surfAddr: EditText? = null
    private var fileCallback: ValueCallback<Array<Uri>>? = null

    private val fileLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val uris = WebChromeClient.FileChooserParams.parseResult(
            result.resultCode, result.data
        )
        fileCallback?.onReceiveValue(uris)
        fileCallback = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Catalog.init(this)
        state = Store.load(this)
        pool = WebPool(
            activity = this,
            darkMode = { state.darkMode },
            onTitle = { uuid, title -> onWebTitle(uuid, title) },
            onNavigate = { uuid, url -> onWebNavigate(uuid, url) },
            onIsolationError = { account ->
                Toast.makeText(
                    this,
                    "Isolation error: ${account.label} was not loaded in a shared profile",
                    Toast.LENGTH_LONG
                ).show()
            },
            onFileChooser = { callback, params ->
                fileCallback?.onReceiveValue(null)
                fileCallback = callback
                try {
                    fileLauncher.launch(params.createIntent())
                } catch (e: Exception) {
                    fileCallback?.onReceiveValue(null)
                    fileCallback = null
                    Toast.makeText(this, "No file picker found", Toast.LENGTH_SHORT).show()
                }
            }
        )
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Back targets the pane the user is actually looking
                // at: Surf in SURF mode, last-touched pane in split,
                // selected account in single. Never hidden mail.
                val targetUuid = when (state.mode) {
                    ViewMode.SURF -> SURF_UUID
                    ViewMode.SPLIT2, ViewMode.SPLIT3 ->
                        lastTouchedUuid?.takeIf { it in state.paneUuids }
                            ?: state.selectedUuid
                    else -> state.selectedUuid
                }
                val active = pool.activeWebView(targetUuid)
                when {
                    active != null && active.canGoBack() -> active.goBack()
                    state.mode != ViewMode.SINGLE -> setMode(ViewMode.SINGLE)
                    else -> {
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        })
        buildUi()
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        // Rotation must not destroy live WebViews or compose drafts:
        // configChanges keeps the activity (and pool) alive, we only
        // rebuild the chrome layout for the new orientation. Panes
        // reattach the same pooled WebViews in renderContent.
        surfAddr = null
        buildUi()
    }

    override fun onPause() {
        super.onPause()
        Store.save(this, state)
    }

    override fun onDestroy() {
        pool.destroyAll()
        super.onDestroy()
    }

    // ---------- layout ----------

    private fun isLandscape(): Boolean =
        resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    private fun buildUi() {
        val landscape = isLandscape()
        val root = LinearLayout(this).apply {
            orientation = if (landscape) LinearLayout.HORIZONTAL else LinearLayout.VERTICAL
            setBackgroundColor(COLOR_BG)
        }

        railContainer = LinearLayout(this).apply {
            orientation = if (landscape) LinearLayout.VERTICAL else LinearLayout.HORIZONTAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
        }
        val railScroll: View = if (landscape) {
            ScrollView(this).apply {
                setBackgroundColor(COLOR_PANEL)
                addView(railContainer)
                layoutParams = LinearLayout.LayoutParams(dp(132), ViewGroup.LayoutParams.MATCH_PARENT)
            }
        } else {
            HorizontalScrollView(this).apply {
                setBackgroundColor(COLOR_PANEL)
                isHorizontalScrollBarEnabled = false
                addView(railContainer)
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }
        }

        val rightColumn = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.MATCH_PARENT, 1f
            )
        }
        rightColumn.addView(topBar())
        if (!pool.multiProfileSupported) rightColumn.addView(fallbackBanner())
        modeBar = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(8), dp(6), dp(8), dp(6))
            setBackgroundColor(COLOR_PANEL)
        }
        rightColumn.addView(modeBar)
        contentContainer = FrameLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
            )
            setBackgroundColor(COLOR_BG)
        }
        rightColumn.addView(contentContainer)

        if (landscape) {
            root.addView(railScroll)
            root.addView(rightColumn)
        } else {
            // Portrait: top bar + mode live in rightColumn above the rail
            // visually by ordering column first with wrap height is messy,
            // so portrait root is: header column (wrap), rail, content.
            // Rebuild simply: rightColumn holds everything, rail inserted.
            rightColumn.addView(railScroll, 1)
            rightColumn.layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            )
            root.addView(rightColumn)
        }
        setContentView(root)
        renderAll()
    }

    private fun topBar(): View {
        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(8), dp(8), dp(8))
            setBackgroundColor(COLOR_BG)
        }
        val titles = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }
        titles.addView(text("MUSEAI-MAIL", 22f, COLOR_TEXT, bold = true))
        titles.addView(text("NO ADS  •  NO BLOAT  •  NO SUBSCRIPTION BEGGING", 10f, COLOR_RED, bold = true))
        bar.addView(titles)
        bar.addView(smallButton("+ SERVICE") { showAddServiceDialog() })
        return bar
    }

    private fun fallbackBanner(): View = text(
        "This WebView does not support isolated profiles, so only one " +
            "signed-in account per service will stick. Update Android " +
            "System WebView for HUN + TAT at the same time.",
        12f, Color.parseColor("#FFD166")
    ).apply {
        setPadding(dp(12), dp(8), dp(12), dp(8))
        setBackgroundColor(Color.parseColor("#2A2110"))
    }

    private fun renderAll() {
        renderModeBar()
        addModeExtras()
        renderRail()
        renderContent()
        Store.save(this, state)
    }

    private fun renderModeBar() {
        modeBar.removeAllViews()
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        modeBar.addView(row)
        listOf(
            ViewMode.SINGLE to "SINGLE",
            ViewMode.SPLIT2 to "SPLIT 2",
            ViewMode.SPLIT3 to "SPLIT 3",
            ViewMode.STACK to "STACK",
            ViewMode.SURF to "🌊 SURF FED"
        ).forEach { (mode, label) ->
            val selected = state.mode == mode
            val b = smallButton(label) { setMode(mode) }
            b.background = rounded(
                if (selected) COLOR_BLUE else COLOR_PANEL2,
                if (selected) COLOR_BLUE else COLOR_BORDER
            )
            b.setTextColor(if (selected) Color.WHITE else COLOR_MUTED)
            b.layoutParams = LinearLayout.LayoutParams(0, dp(48), 1f).apply {
                marginEnd = dp(6)
            }
            row.addView(b)
        }
    }

    private fun themeColors(): IntArray = when (state.theme) {
        "violet" -> intArrayOf(Color.parseColor("#12071F"), Color.parseColor("#7C3AED"), Color.parseColor("#E879F9"))
        "teal" -> intArrayOf(Color.parseColor("#02181A"), Color.parseColor("#0D9488"), Color.parseColor("#2DD4BF"))
        "sunset" -> intArrayOf(Color.parseColor("#1A0B12"), Color.parseColor("#EA580C"), Color.parseColor("#FBBF24"))
        else -> intArrayOf(Color.parseColor("#07101F"), Color.parseColor("#2563EB"), Color.parseColor("#38BDF8"))
    }
    private fun gradientBg(): GradientDrawable = GradientDrawable(
        GradientDrawable.Orientation.TL_BR, themeColors()
    )
    private fun iconView(serviceId: String, sizeDp: Int): ImageView {
        val iv = ImageView(this)
        iv.layoutParams = LinearLayout.LayoutParams(dp(sizeDp), dp(sizeDp))
        try {
            assets.open("icons/$serviceId.png").use { iv.setImageBitmap(BitmapFactory.decodeStream(it)) }
        } catch (e: Exception) { iv.setBackgroundColor(COLOR_BLUE) }
        return iv
    }
    private fun setMode(mode: ViewMode) {
        state.mode = mode
        renderAll()
    }

    private fun addModeExtras() {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(6), 0, 0)
        }
        modeBar.addView(row)
        val dark = smallButton(if (state.darkMode) "🌙 DARK ON" else "☀️ DARK OFF") {
            state.darkMode = !state.darkMode
            pool.applyDarkToAll()
            renderAll()
        }
        dark.layoutParams = LinearLayout.LayoutParams(0, dp(48), 1f).apply { marginEnd = dp(6) }
        row.addView(dark)
        val bottedBtn = smallButton(if (state.mailList == "botted") "👤 HUMAN MAIL" else "🤖 BOTTED MAIL") {
            state.mailList = if (state.mailList == "botted") "human" else "botted"
            renderAll()
        }
        bottedBtn.layoutParams = LinearLayout.LayoutParams(0, dp(48), 1f).apply { marginEnd = dp(6) }
        row.addView(bottedBtn)
        val theme = smallButton("🎨 ${state.theme.uppercase()}") {
            val i = THEMES.indexOf(state.theme)
            state.theme = THEMES[(i + 1) % THEMES.size]
            renderAll()
        }
        theme.layoutParams = LinearLayout.LayoutParams(0, dp(48), 1f)
        row.addView(theme)
        modeBar.background = gradientBg()
    }

    /** Accounts in the current list only. Botted never leaks into
     *  Human and human never leaks into Botted, anywhere: rail,
     *  stack, split panes, and the pane picker all use this. */
    private fun visibleAccounts(): List<Account> =
        if (state.mailList == "botted") {
            state.accounts.filter { Catalog.isBotted(it.serviceId) }
        } else {
            state.accounts.filter { !Catalog.isBotted(it.serviceId) }
        }

    // ---------- rail ----------

    private fun renderRail() {
        railContainer.removeAllViews()
        railContainer.orientation =
            if (state.mailList == "botted" || isLandscape()) {
                LinearLayout.VERTICAL
            } else {
                LinearLayout.HORIZONTAL
            }
        if (state.mailList == "botted") {
            railContainer.addView(text(
                "🤖 BOTTED MAIL\nAI AGENTS ONLY — NOT HUMAN MAIL\nAgent inboxes + disposable public mail. Swap back for the original human list.",
                13f, Color.parseColor("#FBBF24"), bold = true
            ).apply {
                setPadding(dp(8), dp(8), dp(8), dp(10))
                layoutParams = LinearLayout.LayoutParams(
                    if (isLandscape()) ViewGroup.LayoutParams.MATCH_PARENT else dp(340),
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            })
            Catalog.botted.forEach { service ->
                val row = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(dp(6), dp(6), dp(6), dp(6))
                    isClickable = true
                    setOnClickListener { addSubAccount(service) }
                }
                row.addView(iconView(service.id, 36))
                row.addView(text("  ${service.name}\n  tap + add bot account", 12f, COLOR_TEXT, bold = true))
                railContainer.addView(row)
            }
            val botAccounts = visibleAccounts()
            botAccounts.forEach { account -> railContainer.addView(accountTile(account)) }
            return
        }
        railContainer.addView(text(
            "👤 HUMAN MAIL — original list",
            12f, COLOR_TEXT, bold = true
        ).apply { setPadding(dp(8), dp(6), dp(8), dp(6)) })
        val landscape = isLandscape()
        val groups = visibleAccounts().groupBy { it.serviceId }
        // Catalog order first, custom services after.
        val orderedIds = (Catalog.services.map { it.id } + groups.keys)
            .distinct().filter { groups.containsKey(it) }

        orderedIds.forEach { serviceId ->
            val accounts = groups.getValue(serviceId)
            val service = accounts.first().service()
            val group = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(4), dp(4), dp(4), dp(4))
            }
            group.addView(text(service.name.uppercase(), 10f, COLOR_MUTED, bold = true).apply {
                setPadding(dp(2), dp(2), dp(2), dp(4))
            })
            val tiles = LinearLayout(this).apply {
                orientation = if (landscape) LinearLayout.VERTICAL else LinearLayout.HORIZONTAL
            }
            accounts.forEach { account -> tiles.addView(accountTile(account)) }
            tiles.addView(plusTile(service))
            group.addView(tiles)
            railContainer.addView(group)
        }

        // Forwarding-only entries, visually different: dashed/muted,
        // labelled, never presented as inboxes.
        val fwdGroup = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(4), dp(4), dp(4), dp(4))
        }
        fwdGroup.addView(text("FORWARDING ONLY", 10f, COLOR_MUTED, bold = true).apply {
            setPadding(dp(2), dp(2), dp(2), dp(4))
        })
        val fwdTiles = LinearLayout(this).apply {
            orientation = if (landscape) LinearLayout.VERTICAL else LinearLayout.HORIZONTAL
        }
        Catalog.forwarding.forEach { service -> fwdTiles.addView(forwardingTile(service)) }
        fwdGroup.addView(fwdTiles)
        railContainer.addView(fwdGroup)
    }

    private fun accountTile(account: Account): View {
        val service = account.service()
        val selected = account.uuid == state.selectedUuid
        val frame = FrameLayout(this).apply {
            layoutParams = if (isLandscape()) {
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(84)).apply {
                    bottomMargin = dp(6)
                }
            } else {
                LinearLayout.LayoutParams(dp(84), dp(84)).apply { marginEnd = dp(6) }
            }
            background = rounded(
                COLOR_PANEL2,
                if (selected) parseColor(service.colorHex) else COLOR_BORDER,
                strokeWidth = if (selected) dp(2) else dp(1)
            )
            isClickable = true
            setOnClickListener { selectAccount(account) }
        }
        val center = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
        center.addView(iconView(service.id, 30).apply {
            layoutParams = LinearLayout.LayoutParams(dp(30), dp(30)).apply { gravity = Gravity.CENTER_HORIZONTAL }
        })
        center.addView(text(account.label, 15f, COLOR_TEXT, bold = true).apply {
            gravity = Gravity.CENTER
        })
        center.addView(text(service.initials, 10f, parseColor(service.colorHex), bold = true).apply {
            gravity = Gravity.CENTER
        })
        frame.addView(center)

        // Pencil icon, upper right corner of the icon: rename.
        frame.addView(text("✎", 14f, COLOR_MUTED).apply {
            setPadding(dp(6), dp(2), dp(6), dp(6))
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.TOP or Gravity.END
            )
            isClickable = true
            setOnClickListener { showRenameDialog(account) }
        })
        val count = unread[account.uuid] ?: 0
        if (count > 0) {
            frame.addView(text(count.toString(), 11f, Color.WHITE, bold = true).apply {
                setPadding(dp(6), dp(1), dp(6), dp(1))
                background = rounded(COLOR_RED, COLOR_RED, radius = dp(10))
                layoutParams = FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP or Gravity.START
                ).apply { topMargin = dp(4); marginStart = dp(4) }
            })
        }
        return frame
    }

    private fun plusTile(service: Service): View {
        // + below (landscape) / after (portrait) the sub-accounts:
        // clicking it makes the next one, GM2, GM3, ...
        return text("+", 24f, COLOR_MUTED, bold = true).apply {
            gravity = Gravity.CENTER
            layoutParams = if (isLandscape()) {
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44))
            } else {
                LinearLayout.LayoutParams(dp(56), dp(84)).apply { marginEnd = dp(6) }
            }
            background = rounded(COLOR_BG, COLOR_BORDER)
            isClickable = true
            setOnClickListener { addSubAccount(service) }
        }
    }

    private fun forwardingTile(service: Service): View {
        return text("${service.initials}\nno mailbox", 11f, COLOR_MUTED).apply {
            gravity = Gravity.CENTER
            layoutParams = if (isLandscape()) {
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)).apply {
                    bottomMargin = dp(6)
                }
            } else {
                LinearLayout.LayoutParams(dp(84), dp(84)).apply { marginEnd = dp(6) }
            }
            background = rounded(COLOR_BG, COLOR_BORDER)
            alpha = 0.75f
            isClickable = true
            setOnClickListener { showForwardingDialog(service) }
        }
    }

    // ---------- content ----------

    private fun renderContent() {
        contentContainer.removeAllViews()
        when (state.mode) {
            ViewMode.SINGLE -> {
                val visible = visibleAccounts()
                val account = visible.firstOrNull { it.uuid == state.selectedUuid }
                    ?: visible.firstOrNull()
                if (account == null) {
                    pool.setDisplayed(emptyList())
                    contentContainer.addView(emptyListView())
                    return
                }
                state.selectedUuid = account.uuid
                pool.setDisplayed(listOf(account.uuid))
                contentContainer.addView(pane(account, showPicker = false))
            }
            ViewMode.SPLIT2 -> renderSplit(2)
            ViewMode.SPLIT3 -> renderSplit(3)
            ViewMode.STACK -> renderStack()
            ViewMode.SURF -> renderSurf()
        }
    }

    private fun emptyListView(): View = text(
        if (state.mailList == "botted") {
            "🤖 BOTTED MAIL\nNo bot accounts yet. Tap a service in the rail to add one."
        } else {
            "👤 HUMAN MAIL\nNo human accounts in this list."
        },
        16f, COLOR_MUTED, bold = true
    ).apply {
        gravity = Gravity.CENTER
        setPadding(dp(24), dp(24), dp(24), dp(24))
        layoutParams = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
    }

    private fun renderSurf() {
        pool.surfStartUrl = state.surfUrl
        pool.setDisplayed(listOf(SURF_UUID))
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            )
            background = gradientBg()
        }
        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(8), dp(6), dp(8), dp(6))
        }
        bar.addView(iconView("surf-fed", 34))
        val addr = EditText(this).apply {
            surfAddr = this
            setText(state.surfUrl)
            setSingleLine(true)
            setTextColor(COLOR_TEXT)
            setHintTextColor(COLOR_MUTED)
            hint = "Address or search the web"
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }
        bar.addView(addr)
        fun go(raw: String) {
            val q = raw.trim()
            if (q.startsWith("http://")) {
                Toast.makeText(
                    this,
                    "http is not secure here, upgraded to https",
                    Toast.LENGTH_SHORT
                ).show()
            }
            val url = when {
                q.startsWith("http://") -> "https://" + q.removePrefix("http://")
                q.startsWith("https://") -> q
                Regex("^[\\w-]+(\\.[\\w-]+)+.*").matches(q) -> "https://" + q
                else -> "https://duckduckgo.com/?q=" + Uri.encode(q)
            }
            state.surfUrl = url
            pool.surfStartUrl = url
            val wv = pool.obtain(surfAccount)
            wv.loadUrl(url)
            Store.save(this, state)
        }
        bar.addView(smallButton("GO") { go(addr.text.toString()) })
        bar.addView(smallButton("←") { pool.peek(SURF_UUID)?.let { if (it.canGoBack()) it.goBack() } })
        bar.addView(smallButton("→") { pool.peek(SURF_UUID)?.let { if (it.canGoForward()) it.goForward() } })
        bar.addView(smallButton("↻") { pool.peek(SURF_UUID)?.reload() })
        bar.addView(smallButton("⌂") { go("https://www.fedpromptly.com/") })
        bar.addView(smallButton("🧹 CLEAR") { confirmClearSurf() })
        column.addView(bar)
        val webView = pool.obtain(surfAccount)
        (webView.parent as? ViewGroup)?.removeView(webView)
        webView.layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        )
        column.addView(webView)
        contentContainer.addView(column)
    }

    private fun renderSplit(paneCount: Int) {
        ensurePanes(paneCount)
        val accounts = state.paneUuids.take(paneCount).mapNotNull { state.account(it) }
        if (accounts.isEmpty()) {
            pool.setDisplayed(emptyList())
            contentContainer.addView(emptyListView())
            return
        }
        pool.setDisplayed(accounts.map { it.uuid })
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
        accounts.forEachIndexed { index, account ->
            val paneView = pane(account, showPicker = true, paneIndex = index)
            paneView.layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
            )
            column.addView(paneView)
            if (index < accounts.lastIndex) {
                column.addView(View(this).apply {
                    setBackgroundColor(COLOR_BLUE)
                    layoutParams = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, dp(3)
                    )
                })
            }
        }
        contentContainer.addView(column)
    }

    private fun ensurePanes(paneCount: Int) {
        val visible = visibleAccounts()
        state.paneUuids.retainAll(visible.map { it.uuid }.toSet())
        // Selected account first, then the rest in rail order.
        val preferred = listOfNotNull(state.selectedUuid) +
            visible.map { it.uuid }
        preferred.distinct().forEach { uuid ->
            if (state.paneUuids.size >= paneCount) return@forEach
            if (uuid !in state.paneUuids) state.paneUuids += uuid
        }
        while (state.paneUuids.size > paneCount && paneCount > 0) {
            // Keep the first paneCount for this mode; extra panes return
            // when switching back to split 3 via ensurePanes refill.
            state.paneUuids.removeAt(state.paneUuids.lastIndex)
        }
    }

    private fun renderStack() {
        // Stack is a preview list, honestly: every account showing as a
        // card, tap to open it live. 14 live webviews would be heavy
        // and slow; split 2-3 is the live multi-view.
        pool.setDisplayed(emptyList())
        val scroll = ScrollView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(12))
        }
        column.addView(text(
            "STACK PREVIEW — tap a card to open it live. " +
                "Split 2-3 keeps webviews live; a full live stack gets heavy and slow.",
            12f, COLOR_MUTED
        ).apply { setPadding(0, 0, 0, dp(10)) })
        visibleAccounts().forEach { account ->
            column.addView(stackCard(account))
        }
        scroll.addView(column)
        contentContainer.addView(scroll)
    }

    private fun stackCard(account: Account): View {
        val service = account.service()
        val frame = FrameLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = dp(10) }
            background = rounded(COLOR_PANEL, parseColor(service.colorHex))
            setPadding(dp(14), dp(12), dp(14), dp(12))
            isClickable = true
            setOnClickListener { selectAccount(account, openSingle = true) }
        }
        val body = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        body.addView(text(account.label, 30f, COLOR_TEXT, bold = true))
        body.addView(text(
            "${service.name}  •  ${service.webmailUrl}" +
                (unread[account.uuid]?.takeIf { it > 0 }?.let { "  •  $it unread" } ?: ""),
            13f, COLOR_MUTED
        ))
        frame.addView(body)
        frame.addView(text("✎", 18f, COLOR_MUTED).apply {
            setPadding(dp(8), dp(4), dp(8), dp(8))
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.TOP or Gravity.END
            )
            isClickable = true
            setOnClickListener { showRenameDialog(account) }
        })
        return frame
    }

    /** One live webview pane with header. */
    private fun pane(account: Account, showPicker: Boolean, paneIndex: Int = 0): View {
        val service = account.service()
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(10), dp(4), dp(6), dp(4))
            setBackgroundColor(COLOR_PANEL)
        }
        val title = text(
            "${account.label}  •  ${service.name}",
            15f, COLOR_TEXT, bold = true
        ).apply {
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }
        header.addView(title)
        if (showPicker) {
            header.addView(smallButton("ACCOUNT ▾") { showPanePicker(paneIndex) })
            header.addView(smallButton("OPEN") {
                selectAccount(account, openSingle = true)
            })
        }
        header.addView(smallButton(darkPrefLabel(account)) {
            cycleDarkPref(account)
        })
        header.addView(smallButton("↻") { pool.peek(account.uuid)?.reload() })
        header.addView(text("✎", 18f, COLOR_MUTED).apply {
            setPadding(dp(8), dp(4), dp(8), dp(4))
            isClickable = true
            setOnClickListener { showRenameDialog(account) }
        })
        column.addView(header)

        val webView = pool.obtain(account)
        (webView.parent as? ViewGroup)?.removeView(webView)
        webView.layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        )
        webView.setOnTouchListener { _, _ ->
            lastTouchedUuid = account.uuid
            false
        }
        column.addView(webView)
        return column
    }

    private fun darkPrefLabel(account: Account): String =
        "🌙 " + account.darkPref.uppercase()

    private fun cycleDarkPref(account: Account) {
        val i = DARK_PREFS.indexOf(account.darkPref.lowercase())
        account.darkPref = DARK_PREFS[(i + 1) % DARK_PREFS.size]
        pool.applyDarkToAll()
        Toast.makeText(
            this,
            "${account.label} dark: ${account.darkPref.uppercase()} " +
                "(Auto = native/algorithmic, Dark = forced invert, Off = provider colors)",
            Toast.LENGTH_SHORT
        ).show()
        renderAll()
    }

    private fun confirmClearSurf() {
        AlertDialog.Builder(this)
            .setTitle("Clear Surf Fed history and cookies?")
            .setMessage(
                "This wipes the Surf Fed browsing profile: cookies, " +
                    "storage, and history. Mail accounts are not touched."
            )
            .setPositiveButton("Clear") { _, _ ->
                val wiped = pool.wipeAccount(SURF_UUID)
                state.surfUrl = "https://www.fedpromptly.com/"
                pool.surfStartUrl = state.surfUrl
                Toast.makeText(
                    this,
                    if (wiped) "Surf Fed history and cookies cleared"
                    else "Surf Fed profile could not be verified wiped on this WebView",
                    Toast.LENGTH_LONG
                ).show()
                renderAll()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun onWebNavigate(uuid: String, url: String) {
        if (uuid != SURF_UUID) return
        if (!url.startsWith("https://")) return
        state.surfUrl = url
        pool.surfStartUrl = url
        val addr = surfAddr
        if (addr != null && !addr.isFocused && addr.text.toString() != url) {
            addr.setText(url)
        }
        Store.save(this, state)
    }

    // ---------- actions ----------

    private fun selectAccount(account: Account, openSingle: Boolean = false) {
        state.selectedUuid = account.uuid
        lastTouchedUuid = account.uuid
        if (openSingle) state.mode = ViewMode.SINGLE
        if (state.mode == ViewMode.SPLIT2 || state.mode == ViewMode.SPLIT3) {
            // Rail pick loads into the first pane.
            if (state.paneUuids.isEmpty()) state.paneUuids += account.uuid
            else state.paneUuids[0] = account.uuid
        }
        renderAll()
    }

    private fun addSubAccount(service: Service) {
        val existing = state.accounts.count { it.serviceId == service.id }
        var n = existing + 1
        var label = "${service.initials}$n"
        while (state.accounts.any { it.label.equals(label, ignoreCase = true) }) {
            n++
            label = "${service.initials}$n"
        }
        val account = Account(serviceId = service.id, label = label)
        state.accounts += account
        state.selectedUuid = account.uuid
        renderAll()
        Toast.makeText(this, "Added $label — tap ✎ to rename", Toast.LENGTH_SHORT).show()
    }

    private fun showRenameDialog(account: Account) {
        val input = EditText(this).apply {
            setText(account.label)
            setSelection(text.length)
            hint = "HUN, TAT, GM1..."
            setSingleLine(true)
        }
        AlertDialog.Builder(this)
            .setTitle("Rename ${account.service().name} account")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val newLabel = input.text.toString().trim().uppercase()
                if (newLabel.isNotBlank()) {
                    account.label = newLabel.take(12)
                    renderAll()
                }
            }
            .setNeutralButton("Delete account") { _, _ ->
                if (state.accounts.size <= 1) {
                    Toast.makeText(this, "Keep at least one account", Toast.LENGTH_SHORT).show()
                } else {
                    val wiped = pool.wipeAccount(account.uuid)
                    state.accounts.remove(account)
                    Toast.makeText(
                        this,
                        if (wiped) {
                            "Deleted ${account.label} and wiped its signed-in session"
                        } else {
                            "Deleted ${account.label}, but its session could not be " +
                                "verified wiped on this WebView"
                        },
                        Toast.LENGTH_LONG
                    ).show()
                    state.paneUuids.remove(account.uuid)
                    if (state.selectedUuid == account.uuid) {
                        state.selectedUuid = state.accounts.firstOrNull()?.uuid
                    }
                    renderAll()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showPanePicker(paneIndex: Int) {
        val visible = visibleAccounts()
        val labels = visible.map {
            "${it.label} — ${it.service().name}"
        }.toTypedArray()
        AlertDialog.Builder(this)
            .setTitle("Put which account in this pane?")
            .setItems(labels) { _, which ->
                val chosen = visible[which]
                // If it is already in another pane, swap panes.
                val otherIndex = state.paneUuids.indexOf(chosen.uuid)
                if (otherIndex >= 0 && otherIndex != paneIndex &&
                    paneIndex < state.paneUuids.size
                ) {
                    val tmp = state.paneUuids[paneIndex]
                    state.paneUuids[paneIndex] = chosen.uuid
                    state.paneUuids[otherIndex] = tmp
                } else if (paneIndex < state.paneUuids.size) {
                    state.paneUuids[paneIndex] = chosen.uuid
                } else {
                    state.paneUuids += chosen.uuid
                }
                state.selectedUuid = chosen.uuid
                renderAll()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showAddServiceDialog() {
        // Searchable picker over the full catalog in the current
        // list: human mode shows human mailboxes + forwarding-only,
        // botted mode shows only botted services. The two lists
        // never mix in the picker either.
        val bottedMode = state.mailList == "botted"
        val entries = mutableListOf<Pair<String, () -> Unit>>()
        if (bottedMode) {
            Catalog.botted.forEach { service ->
                entries += "${service.name}  [${service.group}]" to { addSubAccount(service) }
            }
        } else {
            Catalog.services.forEach { service ->
                entries += "${service.name}  [${service.group}]" to { addSubAccount(service) }
            }
            Catalog.forwarding.forEach { service ->
                entries += "${service.name} (forwarding only, no mailbox)" to {
                    showForwardingDialog(service)
                }
            }
            entries += "Custom webmail URL..." to { showCustomUrlDialog() }
        }

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(8), dp(16), dp(0))
        }
        val search = EditText(this).apply {
            hint = "Search ${Catalog.totalCount} services..."
            setSingleLine(true)
        }
        val listView = ListView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(420)
            )
        }
        container.addView(search)
        container.addView(listView)

        var filtered: List<Pair<String, () -> Unit>> = entries
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            filtered.map { it.first }.toMutableList()
        )
        listView.adapter = adapter

        val dialog = AlertDialog.Builder(this)
            .setTitle(
                if (bottedMode) "Add botted service (AI agents / disposable)"
                else "Add mail service (${Catalog.services.size} human + ${Catalog.forwarding.size} forwarding)"
            )
            .setView(container)
            .setNegativeButton("Cancel", null)
            .create()

        listView.setOnItemClickListener { _, _, position, _ ->
            val action = filtered.getOrNull(position)?.second
            dialog.dismiss()
            action?.invoke()
        }
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val q = s?.toString()?.trim()?.lowercase() ?: ""
                filtered = if (q.isBlank()) entries
                else entries.filter { it.first.lowercase().contains(q) }
                adapter.clear()
                adapter.addAll(filtered.map { it.first })
                adapter.notifyDataSetChanged()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
        dialog.show()
    }

    private fun showCustomUrlDialog() {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), dp(0))
        }
        val nameInput = EditText(this).apply {
            hint = "Name, e.g. Work mail"
            setSingleLine(true)
        }
        val urlInput = EditText(this).apply {
            hint = "https://mail.example.com/"
            setSingleLine(true)
        }
        container.addView(nameInput)
        container.addView(urlInput)
        AlertDialog.Builder(this)
            .setTitle("Custom webmail")
            .setView(container)
            .setPositiveButton("Add") { _, _ ->
                var url = urlInput.text.toString().trim()
                if (url.isNotBlank() && !url.contains("://")) url = "https://$url"
                val uri = runCatching { url.toUri() }.getOrNull()
                if (uri == null || uri.scheme != "https" || uri.host.isNullOrBlank()) {
                    Toast.makeText(
                        this, "Enter a valid https webmail URL", Toast.LENGTH_LONG
                    ).show()
                    return@setPositiveButton
                }
                val name = nameInput.text.toString().trim().ifBlank { uri.host ?: "Custom" }
                val account = Account(
                    serviceId = "custom",
                    label = name.take(3).uppercase() + "1",
                    customName = name,
                    customUrl = url
                )
                state.accounts += account
                state.selectedUuid = account.uuid
                state.mode = ViewMode.SINGLE
                renderAll()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showForwardingDialog(service: Service) {
        AlertDialog.Builder(this)
            .setTitle("${service.name} — forwarding only")
            .setMessage(
                "This is not a mailbox. There is no inbox to log in to " +
                    "here — mail forwards to a real mailbox, and that " +
                    "mailbox is the account you open in MuseAi-Mail.\n\n" +
                    "You can open its management page in your browser."
            )
            .setPositiveButton("Open management page") { _, _ ->
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, service.webmailUrl.toUri()))
                } catch (e: Exception) {
                    Toast.makeText(this, "No browser found", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Close", null)
            .show()
    }

    private fun onWebTitle(uuid: String, title: String?) {
        // Unread count from page title, e.g. "Inbox (3) - Gmail".
        val count = title?.let {
            Regex("""\((\d+)\)""").find(it)?.groupValues?.get(1)?.toIntOrNull()
        } ?: 0
        if (unread[uuid] != count) {
            unread[uuid] = count
            renderRail()
        }
    }

    // ---------- small view helpers ----------

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun parseColor(hex: String): Int =
        runCatching { Color.parseColor(hex) }.getOrDefault(COLOR_BLUE)

    private fun rounded(
        fill: Int,
        stroke: Int,
        radius: Int = dp(10),
        strokeWidth: Int = dp(1)
    ): GradientDrawable = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        cornerRadius = radius.toFloat()
        setColor(fill)
        setStroke(strokeWidth, stroke)
    }

    private fun text(
        value: String,
        sizeSp: Float,
        color: Int,
        bold: Boolean = false
    ): TextView = TextView(this).apply {
        text = value
        textSize = sizeSp
        setTextColor(color)
        if (bold) setTypeface(typeface, Typeface.BOLD)
    }

    private fun smallButton(label: String, onClick: () -> Unit): Button =
        Button(this).apply {
            text = label
            textSize = 12f
            isAllCaps = false
            setTextColor(COLOR_TEXT)
            background = rounded(COLOR_PANEL2, COLOR_BORDER)
            setPadding(dp(10), dp(4), dp(10), dp(4))
            minWidth = 0
            minimumWidth = 0
            setOnClickListener { onClick() }
        }

    companion object {
        private val COLOR_BG = Color.parseColor("#07080D")
        private val COLOR_PANEL = Color.parseColor("#10131D")
        private val COLOR_PANEL2 = Color.parseColor("#171B29")
        private val COLOR_BORDER = Color.parseColor("#2A3045")
        private val COLOR_TEXT = Color.parseColor("#F2F4FF")
        private val COLOR_MUTED = Color.parseColor("#9AA3B8")
        private val COLOR_RED = Color.parseColor("#FF2E4D")
        private val COLOR_BLUE = Color.parseColor("#2E7CF6")
    }
}
