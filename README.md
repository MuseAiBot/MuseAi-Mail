# MuseAi-Mail

![MuseAi-Mail split 2 view with Gmail HUN on top and Gmail TAT below, dark service rail on the left](docs/images/01-hero-split2.png)

Clean webview mail app for desktop and Android. Every mail service in its own isolated webview, sub-accounts GM1/GM2 renamed HUN/TAT, split 2/3 view. No ads, no bloat, no subscription begging.

Status: v0.2.1, desktop + Android. 71 built-in services, dark mode on every instance, gradient themes, Surf Fed browse tab, and a BOTTED MAIL list kept separate from human mail. Images in this README are mock frames of the approved design, not screenshots of real inboxes.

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

## Views: Single, Split 2, Split 3, Stack, Surf Fed

![Single view, split 3 view, and stack view compared side by side](docs/images/03-split3-stack-single.png)

- **Single** — one webview, full screen.
- **Split 2** — two accounts at once, for example HUN on top and TAT below.
- **Split 3** — three accounts at once.
- **Stack** — every account as a wide band stacked down the page, scrollable, for glancing.
- **Surf Fed** — browse the web inside the app: address/search bar, back/forward/reload, home to FedPromptly, in its own isolated session.
- **Dark mode on every instance**, blue-tinted, on by default, with a per-account opt-out for providers that already have real dark mode. Gradient dynamic themes: blue default, violet, teal, sunset.
- **Keyboard shortcuts** for switching accounts and views, and an in-app **update check** against GitHub Releases so a fix does not need a manual hunt for the download.

Honest limit: **2–3 live webviews max** in split view. A real Gmail, Outlook, or Yahoo webview is a whole heavy website with its own scroll. More than 2–3 live at once gets heavy and slow, especially on Android. Split is for working, stack is for glancing, single is full screen.

## Desktop and Android

![MuseAi-Mail on a desktop window and an Android phone with the same HUN and TAT accounts](docs/images/04-desktop-android.png)

Downloads are on [GitHub Releases](https://github.com/MuseAiBot/MuseAi-Mail/releases):

- Windows installer: `MuseAi-Mail-Setup-0.2.1.exe`
- Windows portable build: `MuseAi-Mail-Portable-0.2.1.exe` (no install)
- Linux: `MuseAi-Mail-0.2.1.AppImage`
- Android: `MuseAi-Mail-0.2.1-debug.apk` (sideload, debug-signed for now)

SHA-256 hashes for every file are published **in the release notes** — copy the hash from the release and verify your download against it. Hashes are not typed into this README, so they can never go stale here. If a build is unsigned, Windows SmartScreen or Android sideload warnings may appear; that is stated plainly in the release notes when it applies.

## All mail services

![Service rail with thirteen mail services and dashed forwarding only entries at the bottom](docs/images/05-services-rail.png)

**71 mail services are built in** (61 mailbox/disposable, 6 forwarding-only, 4 AI-agent/botted), and you can **add any other service by URL** — if it has a webmail page, it can live in the rail.

The built-in list was picked from a researched list of **583 gross rows** across big webmail (85), privacy/encrypted (22), disposable/temp (38), self-hosted servers and clients (76), domain/forwarding (44), business/workspace (61), and ISP/regional mail (237). Gross rows means services counted in every group they belong to, not 583 unique services.

In the rail: Gmail, Google Workspace, Outlook, Microsoft 365, Yahoo, iCloud, Proton, Tuta, Fastmail, Zoho, GMX, Mail.com, Yandex, Mailinator, AOL, and more in the service picker. Each catalog entry carries a `lastVerified` catalog-review date and a `loginRisk` note; a review date is not a promise that a provider allows webview sign-in, Gmail above all.

### Forwarding-only means no mailbox

Cloudflare Email Routing, SimpleLogin, Addy.io, DuckDuckGo Email Protection, Firefox Relay, and iCloud Hide My Email are **forwarding/alias services**. They have no inbox to open — mail lands in a destination mailbox. MuseAi-Mail labels them **forwarding only** and links to their management pages. It never fakes an inbox tile for them, and there is no login-with-Cloudflare mailbox.

### BOTTED MAIL is not human mail

One button swaps the human mail list for the AI agents list, labelled **BOTTED MAIL, AI AGENTS ONLY, NOT HUMAN MAIL**, and swaps back to the original human list. Agent inboxes (AgentMail, Atomic Mail Agentic) sit there with public disposable mail. Resend and Mailgun are labelled honestly as **sending APIs with no inbox**: dashboards and API keys, not mailboxes. Botted accounts never mix into the human list, picker, split, or stack. Public disposable inboxes can be read by anyone who knows the address; never use one for private codes.

## One app for mail, social, Muses, and the web

MuseAi-Mail is planned as a tab inside **Muse Number Three Plus Three**, so mail, social, your Muses, and Surf Fed web browsing live in one app instead of four windows. The standalone desktop and Android builds stay the same clean frame either way.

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

- MuseAi-Mail as a tab inside Muse Number Three Plus Three: mail, social, Muses, and Surf Fed in one app
- Service picker search across the researched list, forwarding-only always labelled
- Real notifications and unread that stays fresh, with per-provider limits stated honestly
- Real desktop + Android screenshots replacing the mock images above
- Stable Android release signing and Windows code signing, so installs stop warning

## Support

MuseAi-Mail is free and clean: no ads, no subscription begging, no popups asking for money. If it earns a place in your day and you want to support the work, the quiet routes are the [FedPromptly shop](https://www.fedpromptly.com/shop) and [GitHub Sponsors](https://github.com/sponsors/MuseAiBot). That is the whole pitch; the app will not nag you about it.

## Contributing / Security / License

- [CONTRIBUTING.md](CONTRIBUTING.md) — how to add a mail service and the UI rules.
- [SECURITY.md](SECURITY.md) — report vulnerabilities through GitHub private vulnerability reporting, never a public issue.
- [LICENSE](LICENSE) — MIT.

## Changelog

See [CHANGELOG.md](CHANGELOG.md). Latest: v0.2.1, 2026-12-17.
