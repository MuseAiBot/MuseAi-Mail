# Security Policy

## Supported versions

| Version | Supported |
|---|---|
| 0.1.x | Yes |

## Reporting a vulnerability

Use **GitHub private vulnerability reporting** on this repository (Security tab → Report a vulnerability).

Do **not** open a public issue, discussion, or pull request for a security report.

## Scope notes

- Sessions are isolated per sub-account: HUN and TAT must never share cookies, storage, or sign-in state. A break in that isolation is a security bug — report it privately.
- Sign-in happens on the provider's own page inside the webview. MuseAi-Mail does not collect, see, or store your mail password. Anything that leaks credentials, session tokens, or inbox content out of a webview is in scope.
- Webview escape, remote code execution from a mail page, and update/download integrity issues are in scope.
- Provider-side issues (Google blocking embedded sign-in, a provider changing its webmail) are not vulnerabilities in MuseAi-Mail; open a normal issue for those.
