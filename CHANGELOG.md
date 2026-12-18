# Changelog

All notable changes to MuseAi-Mail are documented here.
Format: Keep a Changelog. Versioning: Semantic Versioning.

## [Unreleased]

## [0.2.1] - 2026-12-17

Fix batch from the five-worker audit of v0.2.0. Docs and catalog updated to match; real-hardware Gmail HUN/TAT sign-in is still the open verdict and is not claimed fixed here.

### Fixed
- Desktop Surf Fed tab: the surf account id `__surf_fed__` failed the account-id check and threw before loading, leaving a blank pane. Renamed to a valid id, with a regression test.
- Android delete account now wipes that account's profile/session; a deleted login does not stay on the device.
- Android session isolation fails closed: if a per-account profile cannot attach, the pane does not silently fall back to a shared cookie jar. HUN and TAT never share a session quietly.
- Android mail panes get a navigation allowlist like desktop: provider/auth hosts in-pane, other links leave the pane instead of replacing the inbox inside the trusted frame. Desktop policy tightened the same way, redirects guarded, live URL shown.
- BOTTED MAIL separation is total: botted accounts no longer leak into the human list on Android, and the desktop picker, split, and stack obey the same human/botted split as the rail.
- Per-account dark mode opt-out, so already-dark providers are not inverted back to glaring light; dark stays on by default for every instance.
- Android Back button targets the visible pane (Surf Fed included), rotation no longer destroys live panes, mode bar no longer truncates on phones.

### Added
- In-app update check against GitHub Releases on desktop and Android, with the Android signing-key warning shown before download.
- Keyboard shortcuts on desktop for account/view switching, dark toggle, and botted/human swap.
- Catalog: Google Workspace and Microsoft 365 business entries (71 services total). Resend and Mailgun notes now say plainly: sending API, no inbox. Every entry carries `lastVerified` (catalog-review date) and `loginRisk`.
- Docs truth pass: README, Pages index, INSTALL, ARCHITECTURE, SECURITY, and BUILD-TRACKER now say v0.2.1 / 71 services, dark mode, Surf Fed, BOTTED MAIL, and gradient themes. One quiet support link in the README, no prices, no begging.
- Direction recorded: MuseAi-Mail is planned as a tab inside Muse Number Three Plus Three, so mail, social, Muses, and Surf Fed browsing live in one app.

## [0.2.0] - 2026-12-17

- Dark mode for every mail instance, on by default, blue-tinted, toggle in the top bar. White webmail screens no longer burn your eyes.
- Generated gradient logo icons for all 69 mail services plus Surf Fed, blue-based, envelope plus initials.
- Gradient dynamic themes: blue default, violet, teal, sunset. Animated gradient top bar and rail on desktop, gradient bars on Android.
- BOTTED MAIL button swaps the human mail list for the AI agents mail list (AgentMail, Atomic Mail Agentic, Resend, Mailgun, disposable public mail), labelled BOTTED MAIL, AI AGENTS ONLY, NOT HUMAN MAIL. Swap back for the original human list.
- Surf Fed tab: browse the web inside the app, address/search bar, back/forward/reload/home to FedPromptly, own isolated session.

## [0.1.0] - 2026-12-17

### Added
- Desktop and Android webview mail app: every mail service in its own isolated webview.
- 65 built-in mail services plus add-by-URL, picked from a researched list of 583 gross rows.
- Sub-accounts under each service icon: GM1, + below to add GM2/GM3, pencil icon in the upper right corner to rename (HUN/TAT).
- Single, Split 2, Split 3, and Stack views. Honest limit: 2-3 live webviews max.
- Forwarding-only services (Cloudflare Email Routing, SimpleLogin, Addy.io, DuckDuckGo aliases, Firefox Relay, iCloud Hide My Email) labelled forwarding only, no fake inbox tiles.
- GitHub Pages site (index.html) with a working mock frame: view toggle, + add, pencil rename.
- README images first: hero split 2, sub-account diagram, views comparison, desktop + Android, services rail, anti-bloat.
