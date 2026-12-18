# Adding a mail service to MuseAi-Mail

There are two ways a service gets into the rail:

1. **Custom add-by-URL**, inside the app, for your own copy. This covers
   every service in the researched list and anything else with a webmail
   page. No update, no permission, no waiting.
2. **Catalog contribution**, a pull request adding the service to the
   built-in `services.json` so it ships for everyone.

The built-in catalog has 71 entries (61 mailbox/disposable + 6
forwarding-only + 4 AI-agent/botted), picked from [EMAIL-SERVICES.md](EMAIL-SERVICES.md), the
583-gross-row research list. All services are allowed; the presets are just
the starting rail, not a whitelist.

## 1. Custom add-by-URL (in the app)

1. Tap **+ Add service** in the rail.
2. Enter a name and the webmail URL. HTTPS is enforced; a bare domain like
   `mail.example.com` is auto-prefixed with `https://`. Plain `http://`
   URLs are refused, because a mail login over plain HTTP is not safe.
3. The app derives the rest, all editable before you save:
   - `id`: `custom-<slug>` from the name. Stable forever after; sub-accounts
     reference it, so it is never reused for a different service.
   - `initials`: from the name, 1 to 4 characters, shown on the letter badge.
   - `color`: picked from the palette by hashing the name.
   - `group`: `custom`.
   - `forwardingOnly`: a toggle. Turn it on if the service has no mailbox
     (a forwarding or alias service). It then renders as a dashed
     management tile, never a fake inbox, and cannot be a split/stack pane.
4. Save. The service appears in your rail with the same sub-account flow as
   a built-in: first sub-account opens under it, + below adds the next one,
   pencil in the upper right renames each one. Each sub-account gets its
   own isolated webview session.
5. Edit or delete a custom service any time. Deleting a service asks first
   before deleting its sub-accounts and their signed-in sessions, because
   that wipe cannot be undone.

Custom services are stored in your local app config, not in the shipped
`services.json`, and they are not sent anywhere. An optional domain field
(for example `example.com`) can be saved for matching and autofill hints
only; the app never guesses a login URL from a domain.

Good custom candidates: your ISP webmail, a regional provider, a
self-hosted Roundcube/SnappyMail/Nextcloud Mail URL, a work or school
webmail, a disposable inbox you use for signups. For disposable inboxes,
remember they are public: anyone who knows the address can read them.

## 2. Catalog contribution (pull request)

To add a service to the built-in catalog for everyone, open a pull request
that adds one entry to `services.json` at the repo root. One service per
pull request, with evidence it exists.

### Required fields

Every entry must have all of these. The schema is `services.schema.json`;
entries that fail it do not merge.

| Field | Rule | Example |
|---|---|---|
| `id` | Unique, kebab-case, `^[a-z0-9-]+$`, never reused after removal | `"inbox-lv"` |
| `name` | Display name as the provider writes it | `"Inbox.lv"` |
| `group` | One of `big-webmail`, `privacy`, `regional`, `disposable`, `business`, `isp`, `forwarding`, `ai-agents-botted`, `custom` | `"regional"` |
| `webmailUrl` | HTTPS URL of the webmail itself, the page that opens in the pane | `"https://www.inbox.lv/"` |
| `loginUrl` | HTTPS URL of the provider's sign-in page | `"https://www.inbox.lv/"` |
| `color` | `#RRGGBB` hex, close to the provider's brand color, readable on dark | `"#1B7F4D"` |
| `initials` | 1 to 4 characters for the letter badge | `"IL"` |
| `forwardingOnly` | `true` only if there is no mailbox; see rules below | `false` |
| `notes` | One honest line: login method, limits, successor if migrated | `"Baltics webmail; enable IMAP in options if needed"` |
| `lastVerified` | Catalog-review date `YYYY-MM-DD`. Review date only, never a claim that webview sign-in was proven | `"2026-12-17"` |
| `loginRisk` | Known sign-in risk, plainly: `unverified`, `high-google-webview-block-possible`, `medium-provider-may-challenge-webview`, `public-inbox`, `api-no-inbox`, `none-no-mailbox` | `"unverified"` |

### Optional fields

| Field | Rule |
|---|---|
| `domains` | Email domains the service hosts, e.g. `["gmail.com", "googlemail.com"]`. Hints only. |
| `status` | One of `active`, `migrated`, `defunct`, `unverified`, `custom`. Default assumption is active; say so if it is not. |
| `custom` | `false` for built-ins. Custom user services set this in local config, never in the shipped file. |

No extra fields beyond the ones above. The schema file must list every
field and group the catalog uses, including `ai-agents-botted`,
`lastVerified`, and `loginRisk`; if schema and catalog disagree, that is
a bug to fix in the same change, so the catalog stays one shape on
desktop and Android. `desktop/src/catalog.json` must stay byte-identical
to `services.json`.

### Rules that get a pull request rejected

- **HTTP instead of HTTPS.** Both URLs must start with `https://`.
- **Forwarding dressed as a mailbox.** If the service forwards or masks
  addresses but has no inbox (Cloudflare Email Routing, SimpleLogin,
  Addy.io, DuckDuckGo Email Protection, Firefox Relay, iCloud Hide My
  Email), `forwardingOnly` must be `true` and `group` must be
  `forwarding`. It will render dashed and labelled, never as an inbox tile.
  There is no login-with-Cloudflare mailbox; do not invent one.
- **Dead service listed as alive.** Defunct services (Excite Mail, Skiff,
  CTemplar, and the dead ISP mails in EMAIL-SERVICES.md) do not go in the
  catalog as available. Migrated services may go in only with the successor
  named in `notes`, the way Cox points at Yahoo.
- **Disposable without the warning.** Disposable entries must say PUBLIC in
  `notes`: anyone who knows the address can read the inbox.
- **Guessed URLs.** `webmailUrl` and `loginUrl` must be opened in a clean
  browser or webview before the pull request, and the redirect target
  recorded in the pull request description. Legacy and migrating providers
  especially: the URL that worked in 2019 is not evidence.
- **Duplicate id or duplicate service under a second name.** Check the
  existing 71 ids first. Grouped brands that share one login (Hotmail under
  Outlook, Verizon under AOL) belong in `notes` and `domains`, not as a
  second entry, unless they truly have separate webmail or a separate work
  login, the way Google Workspace and Microsoft 365 sit beside personal
  Gmail and Outlook.
- **Real credentials or private mail in screenshots.** Mock inboxes and
  labels like HUN/TAT/GM1 only.

### Pull request checklist

- [ ] One new entry in `services.json`, `count` updated to match.
- [ ] `id` unique kebab-case, checked against existing entries.
- [ ] Both URLs HTTPS, opened clean, redirect target noted in the PR.
- [ ] Group correct; forwarding-only honestly flagged.
- [ ] Notes line covers login method and any migration/public warning.
- [ ] Evidence the service exists: provider page or the matching row in
      [EMAIL-SERVICES.md](EMAIL-SERVICES.md).
- [ ] Screenshot of the service in the rail and its webmail open in a pane,
      mock or signed-out state only, no private mail.

### Example entry

```json
{
  "id": "inbox-lv",
  "name": "Inbox.lv",
  "group": "regional",
  "webmailUrl": "https://www.inbox.lv/",
  "loginUrl": "https://www.inbox.lv/",
  "color": "#1B7F4D",
  "initials": "IL",
  "forwardingOnly": false,
  "notes": "Baltics webmail; Premium for custom domain",
  "domains": ["inbox.lv"],
  "status": "active",
  "custom": false,
  "lastVerified": "2026-12-17",
  "loginRisk": "unverified"
}
```

Not sure which group a service belongs in? Open an issue with the name and
webmail address first. Service requests are welcome; that is how the rail
grows past the first 71.
