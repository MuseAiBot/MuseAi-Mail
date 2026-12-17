# MuseAi-Mail — Build Tracker

Version target: **v0.1.0**, desktop + Android.
Trigger: Git-FED, 2026-12-17 15:00 EST — "pull the trigger, make it for
desktop and android but make sure use github workflow beforehand."
Method: GitHub Workflow 1 (29 steps), this time for Android too. Repo on
MuseAiBot; Git-FED's GitHub untouched. README images first, issues last.

Status column is filled by the main agent as each step is proven, with the
evidence link or read-back next to it. A step is not done because someone
said so; it is done when the proof in the Evidence column exists. A 200 or
204 on an enable call is not proof by itself.

Legend: `TODO` not started · `DOING` in progress · `DONE` proven ·
`FAIL` attempted and failed, reason recorded · `N/A` not applicable, reason
recorded. Never delete a FAIL row; fix it and update it.

## Workflow 1 — 29 steps, v0.1.0

| Step | What | Status | Evidence (link / read-back / hash) |
|---:|---|---|---|
| 1 | Images first: real JPG/PNG in `docs/images/`, minimum 01-04, verified open, no badges/banners, no private mail | TODO | _main agent fills_ |
| 2 | README with images first, hero under title, no badge row, mock captioned mock until real screenshots replace it | TODO | _main agent fills_ |
| 3 | Repo created on MuseAiBot as `MuseAi-Mail`, public, default branch set | TODO | _main agent fills_ |
| 4 | Description set verbatim: clean webview mail app, desktop + Android, GM1/GM2 renamed HUN/TAT, split 2/3, no ads/bloat/begging | TODO | _main agent fills_ |
| 5 | Exactly 10 topics: email-client, webmail, webview, multi-account, desktop-app, android-app, productivity, gmail, proton-mail, muse-ai | TODO | _main agent fills_ |
| 6 | Social preview image set from hero, 1280x640 PNG | TODO | _main agent fills_ |
| 7 | `index.html` eye-catching Pages page: rail is the page, split demo works, dark, no generic hero-cards-footer | TODO | _main agent fills_ |
| 8 | GitHub Pages enabled and live-verified: HTTP 200, images load, toggle and rename work, mobile checked | TODO | _main agent fills_ |
| 9 | Website field set to the verified Pages URL, no workers.dev/pages.dev public link | TODO | _main agent fills_ |
| 10 | LICENSE: MIT, year 2026, holder as in sibling MuseAiBot repos | TODO | _main agent fills_ |
| 11 | CHANGELOG.md, Keep a Changelog format, v0.1.0 entry with real release date | TODO | _main agent fills_ |
| 12 | CONTRIBUTING.md with tested build commands and add-a-service rules | TODO | _main agent fills_ |
| 13 | SECURITY.md, private reporting route, session-isolation scope | TODO | _main agent fills_ |
| 14 | CITATION.cff, version and date match the release | TODO | _main agent fills_ |
| 15 | Code of conduct and issue/PR templates, only linking files that exist | TODO | _main agent fills_ |
| 16 | Sponsorship box checked before any FUNDING.yml; FUNDING.yml only with rails Git-FED actually owns | TODO | _main agent fills_ |
| 17 | Private vulnerability reporting enabled (PUT) | TODO | _main agent fills_ |
| 18 | Private vulnerability reporting read back and required `enabled: true`; a false read-back is a FAIL, fix and re-read | TODO | _main agent fills_ |
| 19 | Dependabot / dependency graph and secret scanning enabled where available, read back | TODO | _main agent fills_ |
| 20 | Code scanning default setup PATCHed to `state: configured`, real scannable code in repo (not only inline HTML script), read back configured plus a CodeQL analysis with empty error | TODO | _main agent fills_ |
| 21 | Desktop build green in CI: Windows Setup, Windows Portable, Linux AppImage | TODO | _main agent fills_ |
| 22 | Android build green in CI: APK produced, signing key status recorded | TODO | _main agent fills_ |
| 23 | QA checklist run on real hardware: docs/QA-CHECKLIST.md, HUN/TAT restart test both platforms | TODO | _main agent fills_ |
| 24 | Release v0.1.0 drafted with exact filenames, sizes, SHA-256 hashes from build output, unsigned/sideload warnings plain | TODO | _main agent fills_ |
| 25 | Docs complete in repo: docs/EMAIL-SERVICES.md, ARCHITECTURE.md, ADDING-A-SERVICE.md, INSTALL.md, QA-CHECKLIST.md | TODO | _main agent fills_ |
| 26 | Final content sweep: no placeholder text, no invented hashes/dates/commands, no mock captioned as real, no private mail in images | TODO | _main agent fills_ |
| 27 | **Verify gate: FAIL the whole pass if step 17/18 read-back, step 20 read-back, Pages live check, or README images are wrong. Fix before labels. Never report PASS without those read-backs.** | TODO | _main agent fills_ |
| 28 | Labels created (bug, enhancement, service-request, desktop, android, webview, split-view, forwarding-only, documentation, good first issue, help wanted, wontfix) | TODO | _main agent fills_ |
| 29 | Issues created last, in plan order, then release published and announcement discussion posted | TODO | _main agent fills_ |

Steps 17, 18, 20, and 27 are the hard gate learned the hard way: enable,
then read back, then require the exact value. `enabled: true` for private
vulnerability reporting, `state: configured` plus a clean CodeQL analysis
for code scanning. The verify gate at step 27 must fail before labels (28)
and issues (29) if either read-back is wrong. These steps are never called
manual and never reported PASS without the read-backs in the Evidence
column.

## Build artifacts and hashes

Filled from build output at release time. Never typed from memory, never
copied from a previous version. Empty until the build exists.

| Artifact | Filename | Size (bytes) | SHA-256 | Signed? | CI run |
|---|---|---:|---|---|---|
| Windows Setup | _fill_ | _fill_ | _fill_ | Unsigned expected v0.1.0, confirm | _fill_ |
| Windows Portable | _fill_ | _fill_ | _fill_ | Unsigned expected v0.1.0, confirm | _fill_ |
| Linux AppImage | _fill_ | _fill_ | _fill_ | Hash-verified, confirm | _fill_ |
| Android APK | _fill_ | _fill_ | _fill_ | Key: _debug / release, fingerprint fill_ | _fill_ |

Android signing note: record the signing key fingerprint here every
release. If it ever changes from the previous release, INSTALL.md's warning
applies: update in place is refused, uninstall wipes every session, users
sign in everywhere again. That change must be announced in the release
notes before anyone downloads, not discovered during install.

Windows signing note: record unsigned vs signed here every release. While
unsigned, SmartScreen warnings are expected and INSTALL.md explains the
hash check. Do not claim signed until a certificate actually signs the
build and a clean machine shows the publisher name.

## Verification gates

All gates must pass before step 29. Record the evidence, not just the word
pass.

- [ ] Gate A, Workflow 1 read-backs: private vulnerability reporting
      `enabled: true`, code scanning `state: configured` with clean
      analysis, Pages HTTP 200, README images rendering.
- [ ] Gate B, core promise desktop: HUN and TAT both signed in after full
      restart, split 2 and split 3 live, rename and + GM3 work, delete
      wipe leaves other accounts untouched.
- [ ] Gate C, core promise Android: same HUN/TAT restart test on a real
      phone, including after reboot; profile isolation proven, second
      login does not kick the first out.
- [ ] Gate D, provider honesty: sign-in sweep recorded per provider,
      Gmail result named separately, every refusal quoted in release
      notes. No provider claimed working that was not tested.
- [ ] Gate E, catalog: services.json validates against the schema, count
      matches, every webmailUrl opened clean, forwarding-only never a
      pane, disposable labelled public.
- [ ] Gate F, release integrity: hashes in release notes match the
      uploaded files, verified by downloading the published artifacts and
      hashing those, not the local build copies.
- [ ] Gate G, docs truth: INSTALL.md warnings match the actual signing
      state, screenshots real or captioned mock, no placeholder brackets
      anywhere in published text.

## QA run record

One block per QA run. Copy the block, fill every line, keep failures.

```markdown
### QA run — YYYY-MM-DD
- Build: v0.1.0, filenames and hashes from table above
- Desktop hardware / OS:
- Android hardware / OS / WebView version:
- Checklist: docs/QA-CHECKLIST.md sections run:
- HUN/TAT restart desktop: PASS / FAIL / NOT RUN
- HUN/TAT restart Android: PASS / FAIL / NOT RUN
- Gmail sign-in desktop: result, exact error if refused
- Gmail sign-in Android: result, exact error if refused
- Failures and not-run tests, named one by one:
- Verdict: ship / do not ship, and why
```

## Known limits carried into v0.1.0

- 3 live webviews maximum. Split 2 and Split 3 are the working views;
  Stack is for glancing, off-screen bands are not live.
- Gmail and other providers can block embedded-webview sign-in, Android
  most of all. Tested per release, named in release notes, never hidden.
- Windows builds unsigned until a certificate exists; SmartScreen warning
  expected, SHA-256 is the verification.
- Android sideload only; signing-key change forces uninstall and full
  re-login, announced before download if it ever happens.
- Forwarding-only services have no mailbox and never render as inboxes.
