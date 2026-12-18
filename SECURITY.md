# Security Policy

## Supported versions

| Version | Supported |
|---|---|
| 0.2.x | Yes |
| 0.1.x | No, update to 0.2.x |

## Reporting a vulnerability

Use **GitHub private vulnerability reporting** on this repository (Security tab, Report a vulnerability).

Do **not** open a public issue, discussion, or pull request for a security report.

## Scope notes

- Sessions are isolated per sub-account: HUN and TAT must never share cookies, storage, or sign-in state. A break in that isolation is a security bug, report it privately. On Android, if a per-account profile cannot attach, the app must fail closed, never silently share one cookie jar.
- Deleting a sub-account must wipe its local session on both platforms. A deleted account whose signed-in profile survives on disk is a security bug.
- Sign-in happens on the provider's own page inside the webview. MuseAi-Mail does not collect, see, or store your mail password. Anything that leaks credentials, session tokens, or inbox content out of a webview is in scope.
- Mail panes are navigation-allowlisted to provider and auth hosts. A mail link that can replace the inbox with an off-provider page inside the trusted app frame, on desktop or Android, is in scope. The pane header shows the live URL so where you are is never a guess.
- Surf Fed is general web browsing in its own isolated session. It must never share cookies or storage with a mail sub-account, and browsing state must be clearable. A Surf Fed page reaching mail session data is in scope.
- BOTTED MAIL is a separate list for AI-agent mail, labelled not human mail. Botted accounts appearing in the human list, picker, split, or stack is a bug. Public disposable inboxes are readable by anyone who knows the address; Resend and Mailgun are sending APIs with no inbox, and their dashboards can expose API keys, so never screenshot those panes.
- Downloads must be visible, land where the app says they land, and never execute by themselves. Silent download, path traversal in a filename, or an executable attachment running on arrival is in scope.
- Builds are currently unsigned on Windows (SmartScreen warning expected) and debug-signed/sideloaded on Android. That is stated plainly in INSTALL.md and every release; verify the SHA-256 from the release notes before installing. A signing-key change on Android forces uninstall and full re-login and must be announced before download. Update/download integrity issues are in scope.
- Webview escape and remote code execution from a mail or Surf Fed page are in scope.
- Provider-side issues (Google blocking embedded sign-in, a provider changing its webmail) are not vulnerabilities in MuseAi-Mail; open a normal issue for those.
