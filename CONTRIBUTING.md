# Contributing to MuseAi-Mail

MuseAi-Mail is a simple webview frame: each mail service opens its own webmail in an isolated webview, sub-accounts GM1/GM2 with + to add and a pencil in the upper right to rename them HUN/TAT. No ads, no bloat, no subscription begging.

## Ground rules

- **No IMAP/OAuth protocol core proposals without opening an issue first.** The design is webview on purpose: sign-in happens on the provider's own page, which is why services with no IMAP still work.
- UI rules: dark by default, clean mail-only rail, pencil upper right on every sub-account tile, no ads, no social/search clutter, no subscription prompts.
- Honest limits stay honest: 2-3 live webviews max in split view, forwarding-only services never get a fake inbox, mock images are never captioned as real screenshots.

## Setup

Clone the repo and use the build files in the tree: `package.json` scripts for desktop, the Android Gradle project for the APK. Test the exact commands you document in a pull request.

## Adding a mail service

Open an issue or pull request with:

- Service name and webmail URL (the page a user signs in on).
- Group: big webmail, privacy, disposable, business, ISP, regional, or forwarding.
- Forwarding-only: yes or no. If yes, it is a management link, never an inbox tile.
- Evidence the service exists and is active (official page). Dead, migrated, and unverified services must be flagged as such.

## Pull requests

- One change per pull request.
- Screenshot for any UI change, desktop and Android where it applies.
- Test notes: what you ran, on what platform, what you verified.
- No badges, banners, or placeholder images. Real PNG/JPG only, in `docs/images/`.
