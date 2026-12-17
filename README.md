# MuseAi-Mail

![MuseAi-Mail split 2 view with Gmail HUN on top and Gmail TAT below, dark service rail on the left](docs/images/01-hero-split2.png)

Clean webview mail app for desktop and Android. Every mail service in its own isolated webview, sub-accounts GM1/GM2 renamed HUN/TAT, split 2/3 view. No ads, no bloat, no subscription begging.

Status: v0.1.0, desktop + Android. Images in this README are mock frames of the approved design, not screenshots of real inboxes.

## Why

The Microsoft Store mail apps are webview wrappers with ads over the inbox, a bloated sidebar full of social and search clutter, slowness, and subscription begging. Forwarding everything through one provider will not last forever either, and there has never been a "login with Cloudflare" mailbox.

MuseAi-Mail is the same proven frame done clean, like Muse Number Three Plus Three: each mail service opens its own webmail in an isolated webview, mail only, nothing else in the sidebar.

![Bloated mail app sidebar crossed out next to the clean MuseAi-Mail rail](docs/images/06-anti-bloat.png)

## Sub-accounts: GM1, GM2, HUN, TAT

![Diagram showing GM1, tapping plus to create GM2, and the pencil icon renaming them to HUN and TAT](docs/images/02-subaccounts-gm1-gm2.png)

- Click a service, for example Gmail, and **GM1** opens under it.
- Tap the **+** below it and **GM2** appears. Keep going: GM3, GM4, as many as you have.
- The **pencil icon in the upper right corner** of the sub-account icon renames it to match your emails, like **HUN** and **TAT**.
- Every sub-account is an **isolated webview session**, signed in separately. HUN and TAT never share cookies or storage.

## Views: Single, Split 2, Split 3, Stack

![Single view, split 3 view, and stack view compared side by side](docs/images/03-split3-stack-single.png)

- **Single** — one webview, full screen.
- **Split 2** — two accounts at once, for example HUN on top and TAT below.
- **Split 3** — three accounts at once.
- **Stack** — every account as a wide band stacked down the page, scrollable, for glancing.

Honest limit: **2–3 live webviews max** in split view. A real Gmail, Outlook, or Yahoo webview is a whole heavy website with its own scroll. More than 2–3 live at once gets heavy and slow, especially on Android. Split is for working, stack is for glancing, single is full screen.

## Desktop and Android

![MuseAi-Mail on a desktop window and an Android phone with the same HUN and TAT accounts](docs/images/04-desktop-android.png)

Downloads are on [GitHub Releases](https://github.com/MuseAiBot/MuseAi-Mail/releases):

- Windows installer: `MuseAi-Mail-Setup-0.1.0.exe`
- Windows portable build (no install)
- Linux: AppImage
- Android: APK

SHA-256 hashes for every file are published **in the release notes** — copy the hash from the release and verify your download against it. Hashes are not typed into this README, so they can never go stale here. If a build is unsigned, Windows SmartScreen or Android sideload warnings may appear; that is stated plainly in the release notes when it applies.

## All mail services

![Service rail with thirteen mail services and dashed forwarding only entries at the bottom](docs/images/05-services-rail.png)

**65 mail services are built in**, and you can **add any other service by URL** — if it has a webmail page, it can live in the rail.

The built-in list was picked from a researched list of **583 gross rows** across big webmail (85), privacy/encrypted (22), disposable/temp (38), self-hosted servers and clients (76), domain/forwarding (44), business/workspace (61), and ISP/regional mail (237). Gross rows means services counted in every group they belong to, not 583 unique services.

In the rail at launch: Gmail, Outlook, Yahoo, iCloud, Proton, Tuta, Fastmail, Zoho, GMX, Mail.com, Yandex, Mailinator, AOL, and more in the service picker.

### Forwarding-only means no mailbox

Cloudflare Email Routing, SimpleLogin, Addy.io, DuckDuckGo Email Protection, Firefox Relay, and iCloud Hide My Email are **forwarding/alias services**. They have no inbox to open — mail lands in a destination mailbox. MuseAi-Mail labels them **forwarding only** and links to their management pages. It never fakes an inbox tile for them, and there is no login-with-Cloudflare mailbox.

## How it works

Simple webview app, no different in kind from the Microsoft Store wrappers — just done clean:

- Each mail service opens **its own webmail** in an **isolated webview**.
- Sub-accounts (GM1/GM2, renamed HUN/TAT) each get their own isolated session.
- **No IMAP/OAuth protocol client build as the core.** You sign in on the service's own page, like a browser.
- That is why services with no IMAP at all, like Tuta and HEY, still work here when IMAP clients cannot touch them. Proton, Gmail, Outlook, Yahoo, iCloud, and the rest sign in on their own pages too.

### Gmail login, honestly

Google sometimes blocks sign-in inside embedded webviews ("this browser or app may not be secure"), on Android WebView especially, and desktop builds can hit the same check depending on user agent. MuseAi-Mail does not bypass Google's sign-in rules and never asks for your password itself. If Google refuses the embedded sign-in for an account, that account may need sign-in through the system browser flow where the build supports it, or it may not work in the app until Google allows it. This is a Google policy limit, not a MuseAi-Mail setting, and it is better stated here than discovered after install.

## Privacy and safety

- No ads, no tracking added by MuseAi-Mail, no subscription begging, no social/search clutter.
- Sessions are isolated per sub-account. Signing out or wiping one sub-account does not touch the others.
- MuseAi-Mail never sees your password. Sign-in happens on the provider's own page inside that sub-account's webview.
- What the app stores locally is your rail layout, sub-account labels, and each webview's own session data on your device.
- Not affiliated with Google, Microsoft, Yahoo, Apple, Proton, or any mail provider named. Names are for identification only.

## Build from source

Clone the repo, then use the build files in the tree — `package.json` scripts for desktop and the Android Gradle project for the APK. Check those files for the exact commands for the version you cloned rather than trusting commands copied into a README:

```bash
git clone https://github.com/MuseAiBot/MuseAi-Mail.git
cd MuseAi-Mail
# Desktop: install dependencies and run/build via the scripts in package.json
npm install
npm start
# Android: open the android/ project in Android Studio, or build with its Gradle wrapper
```

## Roadmap

- Service picker search across the researched list, forwarding-only always labelled
- Unread badges per sub-account, with per-provider limits stated honestly
- Session wipe per sub-account
- Split-view polish on Android, themes beyond dark neon (dark stays default)
- Real desktop + Android screenshots replacing the mock images above

## Contributing / Security / License

- [CONTRIBUTING.md](CONTRIBUTING.md) — how to add a mail service and the UI rules.
- [SECURITY.md](SECURITY.md) — report vulnerabilities through GitHub private vulnerability reporting, never a public issue.
- [LICENSE](LICENSE) — MIT.

## Changelog

See [CHANGELOG.md](CHANGELOG.md). Latest: v0.1.0, 2026-12-17.
