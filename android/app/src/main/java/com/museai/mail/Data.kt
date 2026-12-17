package com.museai.mail

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/** A mail service from the catalog (top 13 + forwarding), or a custom URL. */
data class Service(
    val id: String,
    val name: String,
    val webmailUrl: String,
    val colorHex: String,
    val initials: String,
    val forwardingOnly: Boolean = false
)

/**
 * One sub-account tile, e.g. Gmail GM1 renamed to HUN.
 * [uuid] is also its isolated WebView profile name, so HUN and TAT can
 * stay signed in to Gmail at the same time.
 */
data class Account(
    val uuid: String = UUID.randomUUID().toString(),
    val serviceId: String,
    var label: String,
    val customName: String? = null,
    val customUrl: String? = null
) {
    fun service(): Service = Catalog.byId(serviceId) ?: Service(
        id = serviceId,
        name = customName ?: "Custom mail",
        webmailUrl = customUrl ?: "about:blank",
        colorHex = "#5B6478",
        initials = (customName ?: "CU").take(2).uppercase()
    )
}

enum class ViewMode { SINGLE, SPLIT2, SPLIT3, STACK, SURF }
val THEMES = listOf("blue", "violet", "teal", "sunset")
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
    // Top 13 from the mock / services.json. Full catalog lives in
    // repo/services.json (65 services); v0.1.0 hardcodes these plus
    // forwarding entries and custom URL so the APK stays self-contained.
    val services: List<Service> = listOf(
        Service("gmail", "Gmail", "https://mail.google.com/", "#EA4335", "GM"),
        Service("outlook", "Outlook / Hotmail", "https://outlook.live.com/mail/", "#0078D4", "OL"),
        Service("yahoo", "Yahoo Mail", "https://mail.yahoo.com/", "#6001D2", "YH"),
        Service("icloud", "iCloud Mail", "https://www.icloud.com/mail", "#3693F3", "iC"),
        Service("proton", "Proton Mail", "https://mail.proton.me/", "#6D4AFF", "PR"),
        Service("tuta", "Tuta", "https://app.tuta.com/", "#840000", "TU"),
        Service("fastmail", "Fastmail", "https://app.fastmail.com/", "#0067C5", "FM"),
        Service("zoho", "Zoho Mail", "https://mail.zoho.com/", "#E42527", "ZO"),
        Service("gmx", "GMX Mail", "https://www.gmx.com/", "#1C449B", "GX"),
        Service("mail-com", "Mail.com", "https://www.mail.com/", "#004B8D", "MC"),
        Service("yandex", "Yandex Mail", "https://mail.yandex.com/", "#FC3F1D", "YX"),
        Service("mailinator", "Mailinator", "https://www.mailinator.com/", "#F26522", "MN"),
        Service("aol", "AOL Mail", "https://mail.aol.com/", "#3B5998", "AO")
    )

    // Forwarding-only: no mailbox, never a fake inbox tile. Tapping one
    // explains that and can open its management page.
    val forwarding: List<Service> = listOf(
        Service("cloudflare-routing", "Cloudflare Email Routing", "https://dash.cloudflare.com/", "#F38020", "CF", true),
        Service("simplelogin", "SimpleLogin", "https://app.simplelogin.io/", "#B02A37", "SL", true),
        Service("addy", "Addy.io", "https://app.addy.io/", "#222222", "AD", true),
        Service("duckduckgo", "DuckDuckGo Email Protection", "https://duckduckgo.com/email", "#DE5833", "DDG", true),
        Service("firefox-relay", "Firefox Relay", "https://relay.firefox.com/", "#FF7139", "FFR", true),
        Service("icloud-hide", "iCloud Hide My Email", "https://www.icloud.com/settings/", "#3693F3", "HME", true)
    )

    // BOTTED MAIL: AI agent inboxes/APIs + disposable public mail.
    // Never mixed into the original human mail list.
    val botted: List<Service> = listOf(
        Service("agentmail", "AgentMail (AI agents)", "https://agentmail.to/", "#2563EB", "AM"),
        Service("atomicmail", "Atomic Mail Agentic (AI agents)", "https://atomicmail.ai/", "#16A34A", "AT"),
        Service("resend", "Resend (agent sending API)", "https://resend.com/", "#111827", "RS"),
        Service("mailgun", "Mailgun (agent sending API)", "https://www.mailgun.com/", "#C3002F", "MG"),
        Service("mailinator", "Mailinator (public disposable)", "https://www.mailinator.com/", "#F26522", "MN"),
        Service("temp-mail", "Temp-Mail (public disposable)", "https://temp-mail.org/", "#0EA5E9", "TM"),
        Service("guerrilla", "Guerrilla Mail (public disposable)", "https://www.guerrillamail.com/", "#65A30D", "GM"),
        Service("yopmail", "YOPmail (public disposable)", "https://yopmail.com/", "#7C3AED", "YP")
    )
    val surf = Service("surf-fed", "Surf Fed", "https://www.fedpromptly.com/", "#2563EB", "SF")
    fun byId(id: String): Service? =
        if (id == "surf-fed") surf else services.firstOrNull { it.id == id } ?: botted.firstOrNull { it.id == id } ?: forwarding.firstOrNull { it.id == id }
}

/** SharedPreferences JSON persistence: accounts, labels, mode, panes. */
object Store {
    private const val PREFS = "museai_mail"
    private const val KEY = "state_json_v1"

    fun load(context: Context): AppState {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY, null)
        if (raw.isNullOrBlank()) return defaults()
        return try {
            val root = JSONObject(raw)
            val state = AppState()
            val arr = root.optJSONArray("accounts") ?: JSONArray()
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                state.accounts += Account(
                    uuid = o.optString("uuid", UUID.randomUUID().toString()),
                    serviceId = o.optString("serviceId", "gmail"),
                    label = o.optString("label", "GM1"),
                    customName = o.optString("customName").ifBlank { null },
                    customUrl = o.optString("customUrl").ifBlank { null }
                )
            }
            if (state.accounts.isEmpty()) return defaults()
            state.mode = runCatching {
                ViewMode.valueOf(root.optString("mode", ViewMode.SINGLE.name))
            }.getOrDefault(ViewMode.SINGLE)
            state.selectedUuid = root.optString("selectedUuid").ifBlank { null }
            state.darkMode = root.optBoolean("darkMode", true)
            state.theme = root.optString("theme", "blue").takeIf { it in THEMES } ?: "blue"
            state.surfUrl = root.optString("surfUrl", "https://www.fedpromptly.com/")
            state.mailList = if (root.optString("mailList") == "botted") "botted" else "human"
            val panes = root.optJSONArray("paneUuids") ?: JSONArray()
            for (i in 0 until panes.length()) state.paneUuids += panes.optString(i)
            state
        } catch (e: Exception) {
            defaults()
        }
    }

    fun save(context: Context, state: AppState) {
        val arr = JSONArray()
        state.accounts.forEach { a ->
            arr.put(
                JSONObject()
                    .put("uuid", a.uuid)
                    .put("serviceId", a.serviceId)
                    .put("label", a.label)
                    .put("customName", a.customName ?: "")
                    .put("customUrl", a.customUrl ?: "")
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
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY, root.toString()).apply()
    }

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
