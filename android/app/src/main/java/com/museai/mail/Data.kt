package com.museai.mail

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/** A mail service from the catalog, or a custom URL. */
data class Service(
    val id: String,
    val name: String,
    val webmailUrl: String,
    val colorHex: String,
    val initials: String,
    val forwardingOnly: Boolean = false,
    val group: String = "",
    val loginUrl: String = "",
    val domains: List<String> = emptyList()
)

/**
 * One sub-account tile, e.g. Gmail GM1 renamed to HUN.
 * [uuid] is also its isolated WebView profile name, so HUN and TAT can
 * stay signed in to Gmail at the same time.
 *
 * [darkPref] is per account: "auto" (algorithmic/native dark, no invert,
 * so already-dark providers are not inverted to light), "dark" (forced
 * invert CSS), or "off".
 */
data class Account(
    val uuid: String = UUID.randomUUID().toString(),
    val serviceId: String,
    var label: String,
    val customName: String? = null,
    val customUrl: String? = null,
    var darkPref: String = "auto"
) {
    fun service(): Service = Catalog.byId(serviceId) ?: Service(
        id = serviceId,
        name = customName ?: "Custom mail",
        webmailUrl = customUrl ?: "about:blank",
        colorHex = "#5B6478",
        initials = (customName ?: "CU").take(2).uppercase(),
        group = "custom"
    )
}

enum class ViewMode { SINGLE, SPLIT2, SPLIT3, STACK, SURF }
val THEMES = listOf("blue", "violet", "teal", "sunset")
val DARK_PREFS = listOf("auto", "dark", "off")
const val SURF_UUID = "surf-fed-instance"
val surfAccount = Account(uuid = SURF_UUID, serviceId = "surf-fed", label = "Surf Fed")

data class AppState(
    val accounts: MutableList<Account> = mutableListOf(),
    var mode: ViewMode = ViewMode.SINGLE,
    var selectedUuid: String? = null,
    /** Account uuids shown in split panes, in order. */
    val paneUuids: MutableList<String> = mutableListOf(),
    var darkMode: Boolean = true,
    var theme: String = "blue",
    var surfUrl: String = "https://www.fedpromptly.com/",
    var mailList: String = "human"
) {
    fun account(uuid: String?): Account? = accounts.firstOrNull { it.uuid == uuid }
    fun selected(): Account? = account(selectedUuid) ?: accounts.firstOrNull()
}

object Catalog {
    // Full catalog ships in assets/services.json (same file as
    // repo/services.json; 71 services at v0.2.1 copy): human mailbox
    // + 6 forwarding-only + 8 botted (4 AI-agent + 4 disposable). The hardcoded lists
    // below are only a fallback if the asset cannot be parsed.
    var services: List<Service> = fallbackHuman()
        private set
    var forwarding: List<Service> = fallbackForwarding()
        private set
    var botted: List<Service> = fallbackBotted()
        private set
    var loadedFromAssets: Boolean = false
        private set
    var totalCount: Int = services.size + forwarding.size + botted.size
        private set

    val surf = Service("surf-fed", "Surf Fed", "https://www.fedpromptly.com/", "#2563EB", "SF", group = "surf")

    fun init(context: Context) {
        if (loadedFromAssets) return
        try {
            val raw = context.assets.open("services.json").bufferedReader().use { it.readText() }
            val arr = JSONObject(raw).optJSONArray("services") ?: return
            val all = mutableListOf<Service>()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val domains = mutableListOf<String>()
                val dArr = o.optJSONArray("domains")
                if (dArr != null) {
                    for (j in 0 until dArr.length()) {
                        dArr.optString(j).takeIf { it.isNotBlank() }?.let { domains += it }
                    }
                }
                val group = o.optString("group")
                var name = o.optString("name")
                if (group == "disposable" && !name.contains("public", ignoreCase = true)) {
                    name = "$name (public disposable)"
                }
                all += Service(
                    id = o.optString("id"),
                    name = name,
                    webmailUrl = o.optString("webmailUrl"),
                    colorHex = o.optString("color", "#2563EB"),
                    initials = o.optString("initials", "??"),
                    forwardingOnly = o.optBoolean("forwardingOnly", group == "forwarding"),
                    group = group,
                    loginUrl = o.optString("loginUrl"),
                    domains = domains
                )
            }
            val clean = all.filter { it.id.isNotBlank() && it.webmailUrl.startsWith("https://") }
            if (clean.size < 60) return
            forwarding = clean.filter { it.forwardingOnly || it.group == "forwarding" }
            botted = clean.filter { it.group == "ai-agents-botted" || it.group == "disposable" }
            // Human list: real mailboxes only. Mailinator and the other
            // disposable/public services live ONLY in BOTTED MAIL.
            services = clean.filter { it !in forwarding && it !in botted }
            totalCount = clean.size
            loadedFromAssets = true
        } catch (e: Exception) {
            // Keep hardcoded fallback; app must still open.
        }
    }

    fun isBotted(serviceId: String): Boolean = botted.any { it.id == serviceId }

    fun byId(id: String): Service? =
        if (id == "surf-fed") surf
        else services.firstOrNull { it.id == id }
            ?: botted.firstOrNull { it.id == id }
            ?: forwarding.firstOrNull { it.id == id }

    private fun fallbackHuman(): List<Service> = listOf(
        Service("gmail", "Gmail", "https://mail.google.com/", "#EA4335", "GM", group = "big-webmail", loginUrl = "https://accounts.google.com/", domains = listOf("gmail.com", "googlemail.com")),
        Service("outlook", "Outlook / Hotmail", "https://outlook.live.com/mail/", "#0078D4", "OL", group = "big-webmail", loginUrl = "https://login.live.com/", domains = listOf("outlook.com", "hotmail.com", "live.com", "msn.com")),
        Service("yahoo", "Yahoo Mail", "https://mail.yahoo.com/", "#6001D2", "YH", group = "big-webmail", loginUrl = "https://login.yahoo.com/", domains = listOf("yahoo.com")),
        Service("icloud", "iCloud Mail", "https://www.icloud.com/mail", "#3693F3", "iC", group = "big-webmail", loginUrl = "https://appleid.apple.com/"),
        Service("proton", "Proton Mail", "https://mail.proton.me/", "#6D4AFF", "PR", group = "privacy", loginUrl = "https://account.proton.me/"),
        Service("tuta", "Tuta", "https://app.tuta.com/", "#840000", "TU", group = "privacy"),
        Service("fastmail", "Fastmail", "https://app.fastmail.com/", "#0067C5", "FM", group = "privacy"),
        Service("zoho", "Zoho Mail", "https://mail.zoho.com/", "#E42527", "ZO", group = "business", loginUrl = "https://accounts.zoho.com/"),
        Service("gmx", "GMX Mail", "https://www.gmx.com/", "#1C449B", "GX", group = "big-webmail"),
        Service("mail-com", "Mail.com", "https://www.mail.com/", "#004B8D", "MC", group = "big-webmail"),
        Service("yandex", "Yandex Mail", "https://mail.yandex.com/", "#FC3F1D", "YX", group = "big-webmail", loginUrl = "https://passport.yandex.com/"),
        Service("aol", "AOL Mail", "https://mail.aol.com/", "#3B5998", "AO", group = "big-webmail", loginUrl = "https://login.aol.com/")
    )

    private fun fallbackForwarding(): List<Service> = listOf(
        Service("cloudflare-routing", "Cloudflare Email Routing", "https://dash.cloudflare.com/", "#F38020", "CF", true, group = "forwarding"),
        Service("simplelogin", "SimpleLogin", "https://app.simplelogin.io/", "#B02A37", "SL", true, group = "forwarding"),
        Service("addy", "Addy.io", "https://app.addy.io/", "#222222", "AD", true, group = "forwarding"),
        Service("duckduckgo", "DuckDuckGo Email Protection", "https://duckduckgo.com/email", "#DE5833", "DDG", true, group = "forwarding"),
        Service("firefox-relay", "Firefox Relay", "https://relay.firefox.com/", "#FF7139", "FFR", true, group = "forwarding"),
        Service("icloud-hide", "iCloud Hide My Email", "https://www.icloud.com/settings/", "#3693F3", "HME", true, group = "forwarding")
    )

    private fun fallbackBotted(): List<Service> = listOf(
        Service("agentmail", "AgentMail (AI agents)", "https://agentmail.to/", "#2563EB", "AM", group = "ai-agents-botted"),
        Service("atomicmail", "Atomic Mail Agentic (AI agents)", "https://atomicmail.ai/", "#16A34A", "AT", group = "ai-agents-botted", loginUrl = "https://dashboard.atomicmail.ai/"),
        Service("resend", "Resend (agent sending API)", "https://resend.com/", "#111827", "RS", group = "ai-agents-botted"),
        Service("mailgun", "Mailgun (agent sending API)", "https://www.mailgun.com/", "#C3002F", "MG", group = "ai-agents-botted", loginUrl = "https://login.mailgun.com/"),
        Service("mailinator", "Mailinator (public disposable)", "https://www.mailinator.com/", "#F26522", "MN", group = "disposable"),
        Service("temp-mail", "Temp-Mail (public disposable)", "https://temp-mail.org/", "#0EA5E9", "TM", group = "disposable"),
        Service("guerrilla", "Guerrilla Mail (public disposable)", "https://www.guerrillamail.com/", "#65A30D", "GM", group = "disposable"),
        Service("yopmail", "YOPmail (public disposable)", "https://yopmail.com/", "#7C3AED", "YP", group = "disposable")
    )
}

/**
 * SharedPreferences JSON persistence: accounts, labels, mode, panes.
 *
 * Safety: every save first copies the previous non-empty state to a
 * backup key. A corrupt main state is preserved under a corrupt key,
 * the backup is tried, and defaults are never written over a non-empty
 * saved state just because parsing failed.
 */
object Store {
    private const val PREFS = "museai_mail"
    private const val KEY = "state_json_v1"
    private const val KEY_BACKUP = "state_json_v1_backup"
    private const val KEY_CORRUPT = "state_json_v1_corrupt"

    fun load(context: Context): AppState {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY, null)
        if (raw.isNullOrBlank()) return defaults()
        parse(raw)?.let { return it }
        // Main state is corrupt: preserve it verbatim, try the backup.
        prefs.edit().putString(KEY_CORRUPT, raw).apply()
        val backup = prefs.getString(KEY_BACKUP, null)
        if (!backup.isNullOrBlank()) {
            parse(backup)?.let { return it }
        }
        // Defaults in memory only. save() refuses to overwrite the
        // non-empty corrupt state with untouched defaults.
        return defaults()
    }

    private fun parse(raw: String): AppState? {
        return try {
            val root = JSONObject(raw)
            val state = AppState()
            val arr = root.optJSONArray("accounts") ?: JSONArray()
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val serviceId = o.optString("serviceId")
                if (serviceId.isBlank()) continue
                state.accounts += Account(
                    uuid = o.optString("uuid").ifBlank { UUID.randomUUID().toString() },
                    serviceId = serviceId,
                    label = o.optString("label", "GM1").ifBlank { "GM1" },
                    customName = o.optString("customName").ifBlank { null },
                    customUrl = o.optString("customUrl").ifBlank { null },
                    darkPref = o.optString("darkPref", "auto")
                        .lowercase().takeIf { it in DARK_PREFS } ?: "auto"
                )
            }
            if (state.accounts.isEmpty()) return null
            state.mode = runCatching {
                ViewMode.valueOf(root.optString("mode", ViewMode.SINGLE.name))
            }.getOrDefault(ViewMode.SINGLE)
            state.selectedUuid = root.optString("selectedUuid").ifBlank { null }
            state.darkMode = root.optBoolean("darkMode", true)
            state.theme = root.optString("theme", "blue").takeIf { it in THEMES } ?: "blue"
            state.surfUrl = root.optString("surfUrl", "https://www.fedpromptly.com/")
                .takeIf { it.startsWith("https://") } ?: "https://www.fedpromptly.com/"
            state.mailList = if (root.optString("mailList") == "botted") "botted" else "human"
            val panes = root.optJSONArray("paneUuids") ?: JSONArray()
            for (i in 0 until panes.length()) {
                panes.optString(i).takeIf { it.isNotBlank() }?.let { state.paneUuids += it }
            }
            state
        } catch (e: Exception) {
            null
        }
    }

    fun save(context: Context, state: AppState) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val existing = prefs.getString(KEY, null)
        if (!existing.isNullOrBlank() && parse(existing) == null && isUntouchedDefaults(state)) {
            // Never overwrite a non-empty (corrupt) saved state with
            // untouched defaults. It stays preserved for recovery.
            return
        }
        val arr = JSONArray()
        state.accounts.forEach { a ->
            arr.put(
                JSONObject()
                    .put("uuid", a.uuid)
                    .put("serviceId", a.serviceId)
                    .put("label", a.label)
                    .put("customName", a.customName ?: "")
                    .put("customUrl", a.customUrl ?: "")
                    .put("darkPref", a.darkPref)
            )
        }
        val panes = JSONArray()
        state.paneUuids.forEach { panes.put(it) }
        val root = JSONObject()
            .put("accounts", arr)
            .put("mode", state.mode.name)
            .put("selectedUuid", state.selectedUuid ?: "")
            .put("paneUuids", panes)
            .put("darkMode", state.darkMode)
            .put("theme", state.theme)
            .put("surfUrl", state.surfUrl)
            .put("mailList", state.mailList)
        val editor = prefs.edit()
        if (!existing.isNullOrBlank() && existing != root.toString()) {
            editor.putString(KEY_BACKUP, existing)
        }
        editor.putString(KEY, root.toString()).apply()
    }

    private fun isUntouchedDefaults(state: AppState): Boolean =
        state.accounts.map { it.label } == listOf("HUN", "TAT", "OL1") &&
            state.accounts.map { it.serviceId } == listOf("gmail", "gmail", "outlook")

    private fun defaults(): AppState {
        val hun = Account(serviceId = "gmail", label = "HUN")
        val tat = Account(serviceId = "gmail", label = "TAT")
        val ol1 = Account(serviceId = "outlook", label = "OL1")
        return AppState(
            accounts = mutableListOf(hun, tat, ol1),
            mode = ViewMode.SINGLE,
            selectedUuid = hun.uuid,
            paneUuids = mutableListOf(hun.uuid, tat.uuid, ol1.uuid)
        )
    }
}
