# Installing MuseAi-Mail

Desktop and Android downloads live on the GitHub Releases page for this
repo. Exact filenames, sizes, and SHA-256 hashes are copied into each
release's notes from the actual build output. If a filename or hash in this
file ever disagrees with the release notes, the release notes win, and this
file is the bug.

**Verify before you run anything.** Every release lists a SHA-256 hash per
file. Check yours matches before installing:

- Windows PowerShell: `Get-FileHash .\MuseAi-Mail-Setup-x.y.z.exe -Algorithm SHA256`
- Linux: `sha256sum MuseAi-Mail-x.y.z.AppImage`
- Android: `sha256sum MuseAi-Mail-x.y.z.apk` on a computer, or a hash-checker
  app on the phone, compared against the release notes.

A hash that does not match means the file is corrupted or not the file we
published. Do not install it. Download it again from the Releases page.

## Windows

Two builds, same app:

- **Setup** (`MuseAi-Mail-Setup-x.y.z.exe`): normal installer, Start menu
  entry, uninstaller. Recommended for most people.
- **Portable** (`MuseAi-Mail-Portable-x.y.z.exe`): one file, no install,
  runs from a folder or USB stick. Your sub-accounts and signed-in sessions
  are stored with the portable copy, so deleting the folder deletes the
  logins. Keep that in mind before putting it on a shared stick.

### SmartScreen warning, plainly

Current Windows builds (v0.2.1) are **unsigned**. There is no code-signing
certificate behind them yet, so Windows SmartScreen will likely show
"Windows protected your PC" with an unknown publisher when you first run
the installer or the portable file.

That warning means Windows cannot verify who published the file. It does
not by itself mean the file is malicious, and it is exactly why the
SHA-256 check above matters: the hash is how you verify the file is the
one from the release, since the signature cannot.

If you verified the hash against the release notes and you got the file
from this repo's Releases page: click **More info**, then **Run anyway**.
If the hash does not match, or the file came from anywhere else, do not run
it, no matter what any page told you.

Antivirus software may also flag an unsigned Electron app on first run for
the same reason. Same rule: hash first, source second, then decide.

### Updating on Windows

Download the new Setup and run it over the old install, or replace the
portable file with the new one. Sub-accounts, labels like HUN and TAT, and
signed-in sessions carry over, because they live in the app data folder,
not inside the program file. Back up that folder before a major update if
losing a login would hurt; the exact path is shown in the app settings.

## Linux

- **AppImage** (`MuseAi-Mail-x.y.z.AppImage`): one file, no install.
  Make it executable and run it:

  ```bash
  chmod +x MuseAi-Mail-x.y.z.AppImage
  ./MuseAi-Mail-x.y.z.AppImage
  ```

- Verify the SHA-256 first, as above. AppImages are not signed by a
  distribution, so the hash is the verification.
- If it refuses to start on an older system, it may need FUSE for AppImage
  support, or run with `--appimage-extract-and-run`. The release notes name
  the minimum glibc the build was made against; do not guess.
- Updating: download the new AppImage, verify, replace the old file. App
  data and sessions live in your home config directory and carry over.

## Android

MuseAi-Mail for Android is distributed as an **APK from GitHub Releases**,
sideloaded. It is not in the Google Play Store yet, so Android will
ask for permission to install from your browser or file manager the first
time. That prompt is normal for sideloading. Only grant it for the install,
and only for an APK whose SHA-256 matches the release notes.

### Signing, and the update warning that matters

Read this before installing, because it decides whether your logins
survive an update:

- Android only allows an update to install over an existing app if the new
  APK is signed with the **same signing key** as the installed one.
- Early builds may be signed with a **debug key** or a first release key
  that later changes. The release notes for every APK must state which key
  signed it. If the notes do not say, ask before installing.
- If a future release changes the signing key, Android will refuse to
  update in place. The only way forward then is uninstall the old app and
  install the new one — and **uninstalling wipes the app's data, including
  every sub-account session**. HUN, TAT, and every other signed-in webview
  login are gone, and you sign in to each provider again from scratch.
  Your mail itself is safe at the provider; only the local sessions die.
- So: before updating, check the release notes for "same signing key" or
  "signing key changed." If the key changed, plan the re-login time, and
  make sure you know each account's password and two-factor method before
  you uninstall. Never uninstall first and discover a forgotten password
  after.
- The same warning in reverse: never install an APK signed by a key you do
  not recognize over your existing copy. A matching package name with a
  different key is a different publisher as far as Android is concerned,
  and the hash check is how you catch it.

### Installing the APK

1. Download the APK from the Releases page on the phone, or copy it over.
2. Verify the SHA-256 against the release notes.
3. Tap the APK, allow installs from that source when Android asks, install.
4. Open MuseAi-Mail, add your first service, sign in on the provider's own
   page inside the pane. Add the second sub-account with +, rename with
   the pencil in the upper right.

### Updating on Android

Download the new APK, verify the hash, tap it, and choose update. If
Android says the app was not installed or signatures do not match, stop:
that is the signing-key case above. Do not uninstall until you have read
that section and you are ready to sign in everywhere again.

Current release filenames: `MuseAi-Mail-Setup-0.2.1.exe`, `MuseAi-Mail-Portable-0.2.1.exe`, `MuseAi-Mail-0.2.1.AppImage`, `MuseAi-Mail-0.2.1-debug.apk`. The app also checks GitHub Releases for a newer version and tells you in-app; on Android it shows the signing-key warning before you download an update.

## First run, both platforms

1. Pick a service in the rail, for example Gmail. GM1 opens under it.
2. Sign in inside the pane, on Google's own page. MuseAi-Mail never sees
   or stores your password.
3. Tap + below GM1 to make GM2. Sign in with the second account. It is a
   separate isolated session; the first login stays signed in.
4. Pencil icon, upper right corner of each tile, renames them: HUN, TAT,
   whatever matches your emails.
5. Try Split 2 with both accounts showing. That is the app.

One honest warning, repeated from [ARCHITECTURE.md](ARCHITECTURE.md):
Google and other providers can block sign-in from embedded webviews, and
Gmail on Android WebView is the riskiest case. If a provider refuses the
login, the app shows their refusal page as-is. No setting in MuseAi-Mail
can overrule the provider, and the app will never fake a login form to try.
