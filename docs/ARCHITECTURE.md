# MuseAi-Mail — Architecture

MuseAi-Mail is a simple webview app, no different in kind than Muse Number
Three Plus Three. The Microsoft Store mail apps are also webview wrappers;
theirs suck because of ads over the inbox, a bloated sidebar, slowness, and
subscription begging. This is the same proven frame done clean.

Each mail service opens its own webmail in an isolated webview. There is no
IMAP, POP3, SMTP, OAuth, Gmail API, or Microsoft Graph client as the core.
You sign in on the provider's own page, like a browser. That is why services
with no IMAP at all (Tuta, HEY) and services whose IMAP is desktop-bridge-only
(Proton) still work here.

## The core UI

- Left rail: mail services only. No social or search clutter.
- Click a service and its sub-accounts open under it. Gmail opens GM1, below
  that a + sign. Clicking + makes GM2, then GM3, and so on.
- Pencil icon in the upper right corner of a sub-account icon renames it.
  Rename GM1 to HUN and GM2 to TAT, or whatever matches your emails.
- Every sub-account is an isolated session, signed in separately. HUN and TAT
  are two different Gmail logins living side by side, never sharing cookies.

## Views, and the honest cap: 3 live webviews

| View | What it is | Live webviews |
|---|---|---:|
| Single | One account fills the pane | 1 |
| Split 2 | Two panes stacked, e.g. HUN top / TAT bottom | 2 |
| Split 3 | Three panes stacked, e.g. HUN / TAT / OL1 | 3 |
| Stack | Every account as a wide band, scroll through all of them | Capped, see below |

**Hard cap: at most 3 live webviews at once.** A real Gmail, Outlook, or
Yahoo webview is a whole heavy website. It wants full height, it scrolls
inside your scroll, and its layout breaks squeezed into a short band.
Running 14 of them live eats RAM and slows the whole app down, especially on
Android — exactly the bloat this app exists to avoid.

So Split 2 and Split 3 are the working views. Stack is for glancing: bands
outside the visible area are paused, unloaded, or shown as a static header
with an Open button, never 14 live websites at once. If a future version
raises the cap, it must prove the memory cost on real hardware first.

## Desktop: Electron, one partition per sub-account

- Electron shell. The app chrome (rail, sub-account tiles, view toggle,
  rename, service picker) is local app UI, never remote content.
- Each sub-account gets its own persistent Electron session partition, named
  from the service id plus the sub-account id, e.g. `persist:gmail--hun`.
  Partitions isolate cookies, local storage, IndexedDB, cache, and service
  workers. Two Gmail sub-accounts cannot see each other's session.
- A sub-account id never changes when it is renamed. HUN is a label; the
  partition follows the stable id underneath, so renaming never logs you out.
- Deleting a sub-account deletes its partition storage with it. That is the
  wipe: cookies and site data for that account only, other accounts
  untouched. See the QA checklist for the delete-wipe test.
- Webviews run with Node integration off, context isolation on, and no
  preload bridge into provider pages. Provider pages get a browser, not an
  app API. The app shell never reads a password field, never injects script
  into a signed-in inbox to scrape mail, and never stores your password.
- Navigation rules: a pane may navigate inside its provider's domains and
  that provider's sign-in domains. Links that leave the provider open in
  the system browser instead of hijacking the mail pane. Downloads go
  through the normal download flow to the user's Downloads folder, with the
  filename shown, never silently executed.
- Permission prompts (notifications, camera, microphone, location) are denied
  by default or asked per sub-account, never granted silently to every pane.

## Android: WebView with separate profiles per sub-account

- Native Android shell with the same rail, tiles, pencil rename, and views.
- Each sub-account uses its own WebView profile/storage directory where the
  Android WebView multi-profile support is available, so cookies and site
  data are isolated per sub-account the same way Electron partitions isolate
  them on desktop. Where multi-profile is unavailable on an old WebView
  version, the app must say so plainly instead of silently sharing one
  cookie jar between HUN and TAT — shared cookies would make the second
  Gmail login kick the first one out.
- Same 3-live-webview cap, enforced harder: Android kills background
  processes, so off-screen panes are paused and their state is the
  provider's own session cookie, not app-held mail data.
- Back button goes back inside the webmail first, then to the app. File
  chooser, downloads, and external links follow the same rules as desktop:
  attachments download visibly, external links open in the browser.
- App data (sub-account list, labels, custom services, view choice) is small
  local config. The heavy state is each provider's session inside its
  profile. Uninstalling the app removes all of it.

## Service catalog

`services.json` at the repo root is the built-in catalog: 71 entries
(61 mailbox/disposable + 6 forwarding-only + 4 AI-agent/botted) with `id, name, group,
webmailUrl, loginUrl, color, initials, forwardingOnly, notes,
lastVerified, loginRisk` and optional `domains, status, custom`.
`lastVerified` is the catalog-review date, not proof a provider allows
webview sign-in; `loginRisk` says the known risk plainly (Google webview
block, public inbox, API with no inbox, forwarding with no mailbox).
`desktop/src/catalog.json` is a byte-identical copy. Android assets
currently carry icons only; shipping the same catalog JSON in the APK is
the parity fix, so both platforms offer the same 71. The full researched list behind it is
[EMAIL-SERVICES.md](EMAIL-SERVICES.md): 583 gross rows across big webmail,
privacy, disposable, self-hosted/clients, forwarding, business, ISP, and
regional mail. Gross rows, not unique services; overlap is intentional.

Custom add-by-URL covers everything not in the 71 presets, so all services
are allowed without shipping 583 presets. See
[ADDING-A-SERVICE.md](ADDING-A-SERVICE.md).

Forwarding-only services (Cloudflare Email Routing, SimpleLogin, Addy.io,
DuckDuckGo Email Protection, Firefox Relay, iCloud Hide My Email) have no
mailbox. They render as dashed management tiles labelled forwarding only,
they cannot be a split or stack pane, and they never pretend to be an
inbox. There is no login-with-Cloudflare mailbox. Mail sent to a forwarding
address lands in a real destination inbox, and that inbox is what you open.

Disposable services are labelled public in their notes: anyone who knows or
guesses the address can read a public disposable inbox. Never use one for
password resets or anything private.

## Security model, plainly

- Sign-in happens on the provider's own page over HTTPS. MuseAi-Mail does
  not collect, see, or store your password, and it has no server of its own
  to send anything to. There is no MuseAi-Mail account.
- Isolation is the security boundary: one sub-account's session cannot read
  another sub-account's cookies or storage, on desktop by partition, on
  Android by profile.
- The risk that remains is the normal browser risk. A signed-in webview is
  a signed-in session. Anyone with your unlocked computer or phone and this
  app open can read that mail, same as a signed-in browser tab. Lock your
  device. Deleting a sub-account wipes its local session; it does not
  delete the mailbox at the provider.
- No ads, no tracking added by MuseAi-Mail, no subscription begging, no
  analytics SDK phoning home from the shell. Provider pages may do whatever
  the provider does in a browser; that is between you and the provider.
- Not affiliated with Google, Microsoft, Yahoo, Apple, Proton, or any mail
  provider named. Names and letter badges are for identification only.

## The Gmail login risk, honest

Google sometimes blocks sign-in from embedded webviews and from apps it
does not recognize, with errors like "this browser or app may not be
secure." Google's policy has tightened over time for embedded browsers, and
it can change without asking us. The same class of risk exists, smaller, at
Microsoft, Yahoo, and Apple: a provider can decide a webview is not a
browser it trusts, demand extra verification, or refuse the login.

What that means in practice:

- Gmail in a desktop Electron webview generally signs in like Chromium,
  because it is Chromium, but Google may still challenge it: extra
  verification, a captcha, a "verify it's you" prompt, or a flat refusal on
  some accounts, especially Workspace accounts with strict admin policy.
- Gmail in an Android WebView is the riskiest case. Google has blocked
  sign-in in embedded Android webviews before. If Google refuses, no setting
  in MuseAi-Mail can overrule Google.
- MuseAi-Mail will never ask for your Google password in its own UI, never
  use a fake login form, and never try to trick Google's checks. If a
  provider blocks the webview, the honest fallbacks are: sign in through
  the provider's own app or browser, use a different account type that
  allows it, or open that mailbox in your regular browser. The app should
  show the provider's refusal page as-is and label it, not hide it.
- This risk is the price of the webview design, and the design is still
  right: it is the only way one clean frame covers Gmail, Proton, Tuta,
  HEY, ISP mail, and regional webmail without building 71 protocol clients.
  But nobody should download this app believing Google has promised to
  allow it forever. It has not.

QA must test real sign-in per provider on real hardware and record the
result per release. See [QA-CHECKLIST.md](QA-CHECKLIST.md). A provider that
blocks sign-in gets named in the release notes, not discovered by users.

## Dark, themes, Surf Fed, BOTTED MAIL (v0.2.x)

- Dark mode covers every instance by default, blue-tinted invert, with a
  per-account opt-out so already-dark providers are not inverted to light.
- Gradient dynamic themes: blue default, violet, teal, sunset.
- Surf Fed is a browse tab in its own isolated session, address/search,
  back/forward/reload, home to FedPromptly. It never shares a mail
  session, and its browsing state is clearable.
- BOTTED MAIL swaps the human list for the AI agents list, labelled not
  human mail, in rail, picker, split, and stack alike. Resend and
  Mailgun are sending APIs with no inbox and are labelled that way.
- Desktop keyboard shortcuts switch accounts/views; both platforms check
  GitHub Releases for updates in-app.
- Planned: MuseAi-Mail as a tab inside Muse Number Three Plus Three, so
  mail, social, Muses, and Surf Fed browsing live in one app. Same
  isolated-session rules apply inside the tab.

## What is deliberately not built

- No IMAP/POP3/SMTP/JMAP/ActiveSync client, no Gmail API or Microsoft Graph
  integration as the core. Protocols were researched and recorded in
  EMAIL-SERVICES.md for login-method knowledge only.
- No unified inbox, no mail storage, no search across accounts. The
  provider's webmail does that inside its own pane.
- No password manager, no credential sync between desktop and Android.
  Each device signs in separately, like browsers do.
