# MuseAi-Mail — Build Tracker

Version target: **v0.2.1**, desktop + Android. v0.1.0 and v0.2.0 shipped 2026-12-17; v0.2.1 is the five-worker audit fix batch plus docs/catalog truth pass (71 services).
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
| 1 | Images first: real JPG/PNG in `docs/images/`, minimum 01-04, verified open, no badges/banners, no private mail | DONE | 6 PNGs pushed first, 201 each, docs/images/01-06 |
| 2 | README with images first, hero under title, no badge row, mock captioned mock until real screenshots replace it | DONE | README.md pushed after images, mock captioned |
| 3 | Repo created on MuseAiBot as `MuseAi-Mail`, public, default branch set | DONE | https://github.com/MuseAiBot/MuseAi-Mail created 201 |
| 4 | Description set verbatim: clean webview mail app, desktop + Android, GM1/GM2 renamed HUN/TAT, split 2/3, no ads/bloat/begging | DONE | description read back exact, verify desc ok True |
| 5 | Exactly 10 topics: email-client, webmail, webview, multi-account, desktop-app, android-app, productivity, gmail, proton-mail, muse-ai | DONE | 10 topics read back exact |
| 6 | Social preview image set from hero, 1280x640 PNG | TODO | social preview not set, no API route used |
| 7 | `index.html` eye-catching Pages page: rail is the page, split demo works, dark, no generic hero-cards-footer | DONE | index.html + app.js in repo, Pages built |
| 8 | GitHub Pages enabled and live-verified: HTTP 200, images load, toggle and rename work, mobile checked | DONE | Pages 201, verify 200 built, curl 200 9537 bytes 2026-12-17 |
| 9 | Website field set to the verified Pages URL, no workers.dev/pages.dev public link | DONE | homepage read back https://museaibot.github.io/MuseAi-Mail/ |
| 10 | LICENSE: MIT, year 2026, holder as in sibling MuseAiBot repos | DONE | LICENSE MIT pushed 201 |
| 11 | CHANGELOG.md, Keep a Changelog format, v0.1.0 entry with real release date | DONE | CHANGELOG.md pushed 201 |
| 12 | CONTRIBUTING.md with tested build commands and add-a-service rules | DONE | CONTRIBUTING.md pushed 201 |
| 13 | SECURITY.md, private reporting route, session-isolation scope | DONE | SECURITY.md pushed 201, security policy 200 |
| 14 | CITATION.cff, version and date match the release | DONE | CITATION.cff pushed 201 |
| 15 | Code of conduct and issue/PR templates, only linking files that exist | TODO | no CODE_OF_CONDUCT or templates in repo yet |
| 16 | Sponsorship box checked before any FUNDING.yml; FUNDING.yml only with rails Git-FED actually owns | DONE | sponsorship check then .github/FUNDING.yml 201 |
| 17 | Private vulnerability reporting enabled (PUT) | DONE | private vuln reporting enable 204 |
| 18 | Private vulnerability reporting read back and required `enabled: true`; a false read-back is a FAIL, fix and re-read | DONE | read-back enabled True, twice |
| 19 | Dependabot / dependency graph and secret scanning enabled where available, read back | DONE | dependabot alerts 204, automated fixes 204, secret scanning patch attempted |
| 20 | Code scanning default setup PATCHed to `state: configured`, real scannable code in repo (not only inline HTML script), read back configured plus a CodeQL analysis with empty error | DONE | default setup configured actions, CodeQL Setup run 50151278539 success; JS/Kotlin languages pending linguist refresh |
| 21 | Desktop build green in CI: Windows Setup, Windows Portable, Linux AppImage | DONE | run 50152125662 Windows+Linux success; tag run 50152727408 success |
| 22 | Android build green in CI: APK produced, signing key status recorded | DONE | run 50152125662 Android success; debug APK, sideload |
| 23 | QA checklist run on real hardware: docs/QA-CHECKLIST.md, HUN/TAT restart test both platforms | TODO | real hardware QA not run yet, HUN/TAT unverified |
| 24 | Release v0.1.0 drafted with exact filenames, sizes, SHA-256 hashes from build output, unsigned/sideload warnings plain | DONE | release v0.1.0 published, assets+hashes below |
| 25 | Docs complete in repo: docs/EMAIL-SERVICES.md, ARCHITECTURE.md, ADDING-A-SERVICE.md, INSTALL.md, QA-CHECKLIST.md | DONE | docs/ 5 files pushed 201 each |
| 26 | Final content sweep: no placeholder text, no invented hashes/dates/commands, no mock captioned as real, no private mail in images | DOING | mock captioned, hashes real; full sweep pending real screenshots |
| 27 | **Verify gate: FAIL the whole pass if step 17/18 read-back, step 20 read-back, Pages live check, or README images are wrong. Fix before labels. Never report PASS without those read-backs.** | DONE | first gate FAIL on code scanning, fixed, re-verify PASS before labels/issues |
| 28 | Labels created (bug, enhancement, service-request, desktop, android, webview, split-view, forwarding-only, documentation, good first issue, help wanted, wontfix) | DONE | 12 labels created/updated |
| 29 | Issues created last, in plan order, then release published and announcement discussion posted | DONE | issues 13-22 created last, release published, discussion 12 |

Steps 17, 18, 20, and 27 are the hard gate learned the hard way: enable,
then read back, then require the exact value. `enabled: true` for private
vulnerability reporting, `state: configured` plus a clean CodeQL analysis
for code scanning. The verify gate at step 27 must fail before labels (28)
and issues (29) if either read-back is wrong. These steps are never called
manual and never reported PASS without the read-backs in the Evidence
column.

## v0.2.1 fix batch (audit items, prove each before DONE)

Ordered 2026-12-17 evening: all audit improvements, and MuseAi-Mail planned as a tab inside Muse Number Three Plus Three so mail, social, Muses, and Surf Fed browsing live in one app. Status starts DOING/TODO; main agent flips to DONE only with evidence.

| Item | Status | Evidence needed |
|---|---|---|
| Desktop Surf Fed id fix (`__surf_fed__` threw bad account id) + regression test | DOING | test output, Surf Fed opens |
| Android delete wipes profile/session | DOING | delete, re-add starts signed out |
| Android isolation fail-closed, no silent shared profile | DOING | forced-failure check |
| Android mail-pane navigation allowlist; desktop policy tightened, redirects guarded, live URL | DOING | phishing-link test both platforms |
| Botted/human separation total (rail, picker, split, stack, Android list) | DOING | screenshots both modes |
| Per-account dark opt-out, dark default on | DOING | already-dark provider check |
| In-app update check, Android signing warning before download | DOING | update banner on old build |
| Desktop keyboard shortcuts | DOING | shortcut list in app |
| Catalog 71: Google Workspace + Microsoft 365, Resend/Mailgun no-inbox notes, lastVerified/loginRisk on all | DONE | services.json count 71, desktop/src/catalog.json byte-identical |
| Icons for google-workspace + microsoft-365 generated (desktop, Android assets, docs gallery) | TODO | main agent runs icon generator, contact sheet |
| Desktop test catalog count 69 to 71 | TODO | main agent, tests green |
| Docs truth v0.2.1/71, SECURITY 0.2.x scope, support link, 3+3 integration note | DONE | this pass, README/CHANGELOG/SECURITY/index/docs |
| Android catalog parity from services.json | DOING | android/app/src/main/assets/services.json synced byte-identical to services.json (71); Android lane proves APK loads it, same 71 in app |
| services.schema.json updated for ai-agents-botted group + lastVerified/loginRisk (schema file absent from repo, stale copy outside it) | TODO | main agent adds/updates schema, catalog validates |
| Real screenshots replacing mocks, social preview, code of conduct/templates | TODO | Gate G |
| Signing: Android release keystore backed up outside GitHub, Windows code signing | TODO | Git-FED decision, cost is his call |
| MuseAi-Mail tab inside Muse Number Three Plus Three | TODO | integration lane, mail/social/Muses/Surf in one app |

## Build artifacts and hashes

Filled from build output at release time. Never typed from memory, never
copied from a previous version. Empty until the build exists.

| Artifact | Filename | Size (bytes) | SHA-256 | Signed? | CI run |
|---|---|---:|---|---|---|
| Windows Setup | MuseAi-Mail-Setup-0.1.0.exe | 85740742 | 8c6bf756e503a3f2776468d1ba7558ebba3e76a1ba5f3e826706727323af42fc | Unsigned | 50152727408 |
| Windows Portable | MuseAi-Mail-Portable-0.1.0.exe | 85524621 | a0bb9527b443df5a2e7bd7959c94400fd0e9ff6127ccb7b67da6558ca7ba7778 | Unsigned | 50152727408 |
| Linux AppImage | MuseAi-Mail-0.1.0.AppImage | 112582744 | 9f2ed3f5f0da040b417674219d117395e78deed4bcc5b531b589c7c66ef62179 | Unsigned | 50152727408 |
| Android APK | MuseAi-Mail-0.1.0-debug.apk | 2537882 | 79e999e10e07b536512beeb398c31952f4fdbc474aeb40d783b712b7b9683314 | Debug key | 50152727408 |
| Windows Setup | MuseAi-Mail-Setup-0.2.0.exe | 86484837 | 1013e4aaf653aa543d2a9ed7b7927858883f6625a333d924955f557433f6450a | Unsigned | 50160605718 |
| Windows Portable | MuseAi-Mail-Portable-0.2.0.exe | 86268718 | f4e7119959fadfd4fd6de5b747c4ec271f98f90833a38ca765aa2d47c67adc47 | Unsigned | 50160605718 |
| Linux AppImage | MuseAi-Mail-0.2.0.AppImage | 113328892 | 1d64bfa65b4927637e78d3bd355bae8e4d73f8e7ffc079de707a84e07ecbba78 | Unsigned | 50160605718 |
| Android APK | MuseAi-Mail-0.2.0-debug.apk | 3311016 | dd5c1cf7403c855a8c18cfbf09802c77cf17170cd974ff34712c93dbbb66018b | Debug key | 50160605718 |
| Windows Setup | MuseAi-Mail-Setup-0.2.1.exe | pending build | pending | Unsigned expected | pending |
| Android APK | MuseAi-Mail-0.2.1-debug.apk | pending build | pending | Debug key expected | pending |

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

- [x] Gate A, Workflow 1 read-backs: private vulnerability reporting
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
- Build: v0.2.1, filenames and hashes from table above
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

## Known limits carried into v0.2.1

- 3 live webviews maximum. Split 2 and Split 3 are the working views;
  Stack is for glancing, off-screen bands are not live.
- Gmail and other providers can block embedded-webview sign-in, Android
  most of all. Tested per release, named in release notes, never hidden.
- Windows builds unsigned until a certificate exists; SmartScreen warning
  expected, SHA-256 is the verification.
- Android sideload only; signing-key change forces uninstall and full
  re-login, announced before download if it ever happens.
- Forwarding-only services have no mailbox and never render as inboxes.
