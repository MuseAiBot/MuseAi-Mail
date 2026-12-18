# MuseAi-Mail — QA Checklist

Smoke tests for every release, run on real hardware, results recorded in
[../BUILD-TRACKER.md](../BUILD-TRACKER.md) with build hashes. A test that
was not run is marked not run, never passed. A provider that blocks sign-in
is named in the release notes, not discovered by users.

Test accounts: two Gmail accounts labelled HUN and TAT, plus one non-Gmail
account (Outlook or Proton). Never test with a screenshot of a real private
inbox in a public place; mock or signed-out states for anything published.

## Gate rules

- Any failure in sections 1 to 3 blocks the release.
- HUN and TAT both signed in after a full restart is the core promise.
  If that fails on either platform, nothing else matters; fix it first.
- Record per test: platform, OS version, build filename, SHA-256, pass or
  fail, and the exact error text if a provider refused sign-in.

## 1. Desktop smoke test (Windows, then Linux AppImage)

- [ ] Fresh install: Setup installs, app opens to a clean dark rail, no
      ads, no subscription popup, no social/search clutter.
- [ ] Portable build runs without installing; AppImage runs after
      `chmod +x` on Linux.
- [ ] SmartScreen: unsigned warning appears as documented in INSTALL.md,
      hash in release notes matches `Get-FileHash` output.
- [ ] Gmail: click Gmail, GM1 opens, sign in as HUN inside the pane.
- [ ] Tap + below GM1: GM2 appears. Sign in as the second account.
- [ ] Pencil, upper right of GM1 tile: rename to HUN. Pencil on GM2:
      rename to TAT. Labels update in rail and pane headers.
- [ ] Switch HUN to TAT and back: each pane shows its own signed-in inbox,
      neither asks to sign in again, neither shows the other's mail.
- [ ] **Restart test: quit the app completely, reopen. HUN and TAT are
      both still signed in, labels intact, no re-login.**
- [ ] Split 2: HUN top, TAT bottom, both live and usable, divider drags,
      each pane scrolls its own webmail.
- [ ] Split 3: HUN, TAT, and a third account in three panes, still
      responsive. A fourth live webview is never created.
- [ ] Stack: bands for every account, scroll top to bottom, off-screen
      bands paused or header-only, app stays responsive, memory sane.
- [ ] Single: back to one pane full size, account picker loads any
      sub-account into the pane.
- [ ] + makes GM3 under Gmail; rename GM3; it appears in rail, split
      picker, and stack.
- [ ] Download an attachment from a pane: file lands in Downloads with the
      right name, nothing executes by itself.
- [ ] External link in an email: opens in the system browser, mail pane
      stays on the inbox. Provider-internal links stay in the pane.
- [ ] Forwarding tile: Cloudflare Email Routing (and SimpleLogin, Duck)
      render dashed and labelled forwarding only, open a management or
      explainer page, never a fake inbox, cannot enter split/stack.
- [ ] Disposable tile: Mailinator opens, public-inbox warning visible.
- [ ] Custom service: add by URL with a bare domain, HTTPS enforced,
      http:// refused, sub-account flow works, edit and delete work.
- [ ] Search/filter the rail: typing narrows services, clearing restores.
- [ ] Delete wipe: delete the GM3 sub-account, confirm prompt shown, GM3
      session gone, HUN and TAT untouched and still signed in after
      restart. Re-adding Gmail makes a fresh signed-out sub-account.
- [ ] Provider sign-in sweep: Outlook, Yahoo, iCloud, Proton, Tuta,
      Fastmail each reach their real sign-in page; record any refusal
      verbatim. Gmail result recorded separately, it is the known risk.
- [ ] Window resize and narrow width: rail collapses cleanly, no
      horizontal overflow, pencil targets still tappable.
- [ ] Update over previous version: sub-accounts, labels, and sessions
      carry over.

## 2. Android smoke test (real phone, not only emulator)

- [ ] APK sideload: hash matches release notes, install prompt as
      documented, app opens to the clean rail.
- [ ] Gmail HUN sign-in inside the WebView. Record the exact result; if
      Google blocks embedded sign-in, capture the refusal text for the
      release notes. This is the known highest-risk test in the app.
- [ ] + adds the second Gmail sub-account; sign in as TAT. HUN stays
      signed in. If the second login kicks the first out, profile
      isolation has failed: release blocker.
- [ ] Pencil rename GM tiles to HUN and TAT on touch targets; labels
      update everywhere.
- [ ] **Restart test: force-stop the app, reopen. HUN and TAT both still
      signed in. Reboot the phone, reopen, check again.**
- [ ] Split 2 on the phone: HUN and TAT stacked, each usable, scrolling
      inside a pane does not scroll the whole app by accident.
- [ ] Split 3: three panes, still responsive; background panes pause;
      switching apps and back does not lose sessions.
- [ ] Stack: scroll all bands, no jank that makes it unusable, off-screen
      bands not live.
- [ ] + makes GM3; rename it; delete it; HUN and TAT untouched.
- [ ] Download an attachment: lands in Downloads, openable, nothing
      auto-executes. Upload/attach a file from the phone into a compose
      window works through the file chooser.
- [ ] External link opens in the browser; back button returns to the app;
      back inside webmail goes back in webmail first, then exits the pane.
- [ ] Forwarding tile dashed and labelled, no fake inbox, not in split.
- [ ] Custom service add-by-URL works; http:// refused.
- [ ] Rotate the phone in single and split views: panes survive, no
      session loss, no layout overflow.
- [ ] Update APK over previous version with the same signing key:
      installs as update, HUN and TAT still signed in.
- [ ] Signing-key-change drill, on a spare device or emulator only:
      confirm Android refuses the update, and that INSTALL.md's warning
      matches reality: uninstall wipes sessions, re-login required.
- [ ] Low-memory behavior: open split 3, switch to a heavy app, return.
      Sessions recover from cookies; no crash loop.

## 3. Cross-platform and catalog checks

- [ ] `services.json` validates against `services.schema.json`; count
      field matches the actual number of entries (71 at v0.2.1), and desktop/src/catalog.json is byte-identical to services.json.
- [ ] Every built-in `webmailUrl` opened clean on desktop and Android;
      redirect target recorded, especially legacy/migrating entries:
      NetZero, Terra, Virgin Media (Junara), Xfinity (Yahoo phases), Cox
      (Yahoo), Sky, AT&T.
- [ ] No forwarding-only entry can be added as a split/stack pane on
      either platform.
- [ ] Disposable entries show the PUBLIC warning on both platforms.
- [ ] Dead services from EMAIL-SERVICES.md are not in the rail presented
      as available.
- [ ] Labels with spaces, emoji, and long names rename, display, and
      survive restart without breaking the rail layout.
- [ ] Deleting a service with sub-accounts asks before wiping sessions,
      on both platforms.
- [ ] No ads, no tracking prompt, no subscription begging anywhere in the
      shell. Provider pages doing provider things is recorded, not hidden.

## 3b. v0.2.1 fix-batch checks

- [ ] Desktop Surf Fed opens and loads FedPromptly; address/search,
      back/forward/reload/home work; no blank pane.
- [ ] Android delete sub-account, re-add same service: starts signed
      out. Deleted session does not resurrect.
- [ ] Android profile failure fails closed with a visible error, never a
      silent shared cookie jar between HUN and TAT.
- [ ] Phishing-style external link inside mail does not replace the
      inbox pane on Android or desktop; pane header shows live URL.
- [ ] BOTTED MAIL: botted accounts absent from human list, picker,
      split, and stack on both platforms; human accounts absent from
      botted mode; banner reads not human mail.
- [ ] Per-account dark opt-out: already-dark provider stays dark, other
      accounts stay dark-mode covered, choice survives restart.
- [ ] Update check on an older build shows the new version; Android
      shows the signing-key warning before download.
- [ ] Desktop keyboard shortcuts switch accounts/views, toggle dark,
      swap botted/human; shortcut list visible in app.
- [ ] Android Back in Surf Fed goes back in Surf, not hidden mail;
      rotation keeps panes and compose drafts.
- [ ] Google Workspace and Microsoft 365 entries open their work sign-in
      pages; Resend/Mailgun labelled sending API, no inbox.

## 4. Release recording

- [ ] BUILD-TRACKER.md updated: version, date, filenames, sizes, SHA-256
      hashes copied from build output, signing key status for Android,
      unsigned status for Windows.
- [ ] QA results pasted into BUILD-TRACKER.md with hardware and OS
      versions. Failures and not-run tests listed, not omitted.
- [ ] Release notes name every provider that blocked sign-in in testing,
      and every known limit: 3-live-webview cap, stack is for glancing,
      Gmail webview risk.
- [ ] README screenshots are real captures of this build, or captioned
      mock. Never a mock captioned as real.
