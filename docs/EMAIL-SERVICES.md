# MuseAi-Mail — All Email Services List

Date: 2026-12-17
Purpose: MuseAi-Mail is a simple webview app, no different than Muse Number Three Plus Three or any other project we have. The Microsoft Store mail apps are also just webview wrappers, nothing special, their versions just suck: ads over the inbox, bloated sidebar, slow, subscription begging. Ours is the same proven frame done clean: each mail service opens its own webmail in an isolated webview, sub-account icons GM1/GM2 with + below to add, rename to HUN/TAT style, pencil icon upper right corner of the icon. No IMAP/OAuth protocol client build as the core. Desktop and Android, GitHub Workflow 1 when building starts, but this time make it for Android too. DO NOT BUILD YET. Repo creation needs Git-FED's explicit ask first. No repo, no build, no accounts, no signups until Git-FED says go.

Why: all Microsoft Store applications for emails are terrible; forwarding through Proton won't last forever, he could lose his Cloudflare; he has never seen login with Cloudflare in his life. Forwarding-only services have no mailbox and no IMAP login — there is no "Login with Cloudflare" mailbox; mail lands in a destination inbox. Dead, defunct, migrated, disrupted and unverified services are flagged in the tables and must not be listed as available without that warning.

This list was researched by 5 workers, each verifying services exist via web search / official or comparison sources, with source URLs in the tables. Prices/limits are Dec 2026 snapshots; verify before purchase. IMAP/API columns are research reference for login method — the app core is webview, not an IMAP/OAuth client.

## Counts per group

| Group | Rows |
|---|---:|
| 1. Big webmail + regional webmail giants | 85 |
| 2a. Privacy / encrypted mail | 22 |
| 2b. Disposable / temp mail | 38 |
| 2. Privacy + disposable subtotal | 60 |
| 3a. Self-hostable / open source servers and clients | 76 |
| 3b. Protocols / APIs | 20 |
| 3. Self-hosted/clients + protocols subtotal | 96 |
| 4a. Domain / forwarding / alias / developer-inbound | 44 |
| 4b. Business / workspace mail | 61 |
| 4. Forwarding + business subtotal | 105 |
| 5a. ISP/carrier US, Canada, Europe | 48 |
| 5b. ISP/carrier Asia, Middle East, Africa, Latin America, Oceania | 58 |
| 5c. Regional webmail by country (60 countries) | 85 |
| 5d. Niche/other 18 + education/government 3 + transactional/API 25 | 46 |
| 5. ISP/regional/niche/transactional subtotal | 237 |
| **Gross total rows across groups (85+60+96+105+237)** | **583** |

**Overlap warning: 583 is gross rows, not unique services.** Services appear in multiple groups on purpose — e.g. Proton in big webmail, privacy, and business; Tuta, Fastmail, Zoho, Mailfence, Posteo, HEY in several groups; ISP mail (BT, Ziggo, KPN, Telstra, Xtra, Orange, Libero, Terra) in both ISP and regional-by-country sections, because MuseAi-Mail needs them both as ISP accounts and as country defaults; forwarding cross-references (SimpleLogin, Addy.io, DuckDuckGo, Firefox Relay, iCloud Hide My Email) in privacy, disposable, and forwarding sections. Dedupe by name before building a service picker; keep the group tags.

---

# 1. Big Webmail + Regional Webmail Giants — 85 rows

78 verified active / historically verified, 2 verified dead, 5 marked UNVERIFIED / legacy. Key pattern: most support IMAP/POP3/SMTP with normal or app password. Exceptions: OAuth2-only (Outlook.com/Hotmail, Gmail preferred), app-password / authorization-code only (Yahoo, AOL, iCloud, Yandex, Mail.ru, QQ, NetEase, Sina, Naver/Daum/Kakao), paid-only IMAP (Proton via Bridge, Mail.com, Lycos, Rediffmail Pro, SAPO Premium, Terra/UOL/BOL paid, Zoho/Fastmail/Mailfence free tiers), no IMAP at all (Tuta, HEY).

| # | Name | Type | Free/Paid | IMAP/POP3/API | Custom Domain | Login Method Notes | Source |
|---|---|---|---|---|---|---|---|
| 1 | Gmail | Big webmail (US/global) | Both — free; Workspace paid for domain | Yes IMAP/POP3/SMTP + Gmail API | Paid only (Google Workspace) | OAuth2 preferred; app password with 2-Step Verification; plain password no longer accepted | https://eztoolset.com/imap-pop3-and-smtp-settings-for-all-major-email-service-providers/ |
| 2 | Outlook.com / Hotmail / Live / MSN | Big webmail (Microsoft) | Both — free; Microsoft 365 paid | Yes IMAP/POP3/SMTP + Microsoft Graph/EAS | Paid only (Microsoft 365) | OAuth2 / Modern Auth required; passwords/app passwords stopped 2024; enable POP/IMAP in settings | https://eztoolset.com/imap-pop3-and-smtp-settings-for-all-major-email-service-providers/ |
| 3 | Yahoo Mail | Big webmail (US/global) | Both — free; Yahoo Mail Plus paid | Yes IMAP/POP3/SMTP | No | App password for third-party clients; full address as username | https://eztoolset.com/imap-pop3-and-smtp-settings-for-all-major-email-service-providers/ |
| 4 | Yahoo! Mail Japan | Regional webmail (Japan) | Free | Yes IMAP/POP3 (unconfirmed detail) | No | Yahoo Japan account password / app password; separate from global Yahoo | https://giggal.ai/free-email-providers |
| 5 | iCloud Mail | Big webmail (Apple) | Both — free 5GB; iCloud+ paid | IMAP Yes; POP3 No; SMTP Yes | Paid only (iCloud+) | Apple ID + app-specific password required for IMAP/SMTP | https://eztoolset.com/imap-pop3-and-smtp-settings-for-all-major-email-service-providers/ |
| 6 | AOL Mail | Big webmail (US) | Both — free; premium plans | Yes IMAP/POP3/SMTP | No | App password usually required; also hosts migrated Verizon.net mailboxes | https://eztoolset.com/imap-pop3-and-smtp-settings-for-all-major-email-service-providers/ |
| 7 | Proton Mail | Privacy/encrypted webmail (Switzerland) | Both — free; paid plans | Paid-only, via Proton Mail Bridge local IMAP/SMTP; no public IMAP/POP3 | Paid only | Proton account password + 2FA on web; Bridge-generated password for clients; free = own apps/web only | https://eztoolset.com/imap-pop3-and-smtp-settings-for-all-major-email-service-providers/ |
| 8 | Tuta (formerly Tutanota) | Privacy/encrypted webmail (Germany) | Both — free 1GB; paid from ~€3/mo | **No IMAP/POP3/SMTP**; own apps only, no bridge planned | Paid only | Tuta account password + 2FA in own web/desktop/mobile apps only | https://promapranker.com/blog/alternatives-to-proton-mail |
| 9 | Fastmail | Paid independent webmail (Australia) | Paid only (trial); Basic has no IMAP/custom domain | Yes IMAP/POP3/SMTP + JMAP on Standard+ | Yes, Standard+ (not Basic) | App password for clients; account password for web | https://peep.moe/providers.html |
| 10 | Zoho Mail | Webmail / business (India/global) | Both — personal free; Forever Free org; paid Lite/Premium | Paid-only IMAP/POP3/ActiveSync; free org = web/app only | Yes — even free org (1 domain, 5 users), paid for IMAP | Zoho password; app-specific password if 2FA on; enable IMAP first | https://canarymail.io/blog/best-free-business-email |
| 11 | GMX Mail | Big webmail (Germany/global) | Both — free with ads; ProMail/TopMail paid | Yes IMAP/POP3/SMTP | Paid / limited — check plan | Enable POP3/IMAP access in web settings first; app password if 2FA on | https://en.wikipedia.org/wiki/Comparison_of_webmail_providers |
| 12 | Mail.com | Big webmail / vanity domains (United Internet) | Both — free with ads; Premium paid | Paid-only IMAP/POP3 on newer/free accounts; SMTP paid | No — 200+ shared vanity domains instead | Password; enable POP3/IMAP in settings; Premium required for clients | https://ferrowl.com/guides/ |
| 13 | WEB.DE | Regional webmail (Germany) | Both — FreeMail free; Club paid | Yes IMAP/POP3/SMTP | No / paid limited | Enable POP3/IMAP access first; app password if 2FA on; may auto-disable after inactivity | https://imap-notifier.com/help/ |
| 14 | Yandex Mail | Big regional webmail (Russia) | Both — free; paid options / Yandex 360 for domain | Yes IMAP/SMTP; POP3 deprecated | Paid (Yandex 360) | App password or OAuth token required; enable IMAP + app passwords in settings; phone may be required | https://mobi.yandex.com/support/yandex-360/customers/mail/en/mail-clients/others.html |
| 15 | Mail.ru | Big regional webmail (Russia) | Both — free with ads; paid options | Yes IMAP/POP3/SMTP | Paid (VK WorkMail / domain) | External app password required — web password never works in clients | https://patriotmail.ai/imap-config |
| 16 | Rambler Mail | Regional webmail (Russia) | Free | Yes IMAP/POP3/SMTP | No | Enable mail-client access in Settings > Programs; app password if 2FA on | https://symnok.blogspot.com/2023/01/imap-pop-and-smtp-settings-of-email.html |
| 17 | QQ Mail / Foxmail | Big regional webmail (China, Tencent) | Free; paid QQ VIP features | Yes IMAP/POP3/SMTP/Exchange/CardDAV | No for personal; Tencent Exmail is separate business product | Authorization code after SMS/QR check, never login password; enable service in settings | https://imap-notifier.com/help/ |
| 18 | 163 Mail (NetEase) | Big regional webmail (China) | Free; paid VIP | Yes IMAP/POP3/SMTP | No | Authorization password/code after SMS/QR; enable IMAP/SMTP in settings | https://imap-notifier.com/help/ |
| 19 | 126 Mail (NetEase) | Regional webmail (China) | Free | Yes IMAP/POP3/SMTP | No | Same NetEase authorization password system as 163 | https://mcpemails.com/connect |
| 20 | Yeah.net (NetEase) | Regional webmail (China) | Free | Yes IMAP/POP3/SMTP | No | Same NetEase authorization password system | https://publications.lexmark.com/publications/lexmark_hardware/MB2236/UG/html/en/configuring-smtp-server-for-e-mail-topic.html |
| 21 | Sina Mail | Regional webmail (China) | Free; paid VIP | Yes IMAP/POP3/SMTP | No | Authorization code; enable client POP/IMAP/SMTP in settings | https://stjobno.com/docs/guides/mail/mailboxes |
| 22 | Sohu Mail | Regional webmail (China) | Free | Yes IMAP/POP3/SMTP (per provider lists) | No | Enable IMAP in web settings; authorization code/password per Sohu settings | https://imap-notifier.com/help/ |
| 23 | Naver Mail | Big regional webmail (South Korea) | Free | Yes IMAP/POP3/SMTP | No for personal | Enable IMAP/SMTP in settings; app password with 2-step verification; username is ID before @; 2-step may need Korean phone | https://imap-notifier.com/help/ |
| 24 | Daum Mail / Hanmail | Regional webmail (South Korea, Kakao) | Free | Yes IMAP/POP3/SMTP | No | Enable IMAP/POP3 in settings; Kakao account app password with 2-step verification | https://imap-notifier.com/help/ |
| 25 | Kakao Mail | Regional webmail (South Korea) | Free | Yes IMAP/SMTP | No | Kakao account login; app password with 2-step verification | https://mcpemails.com/docs/providers/data |
| 26 | Rediffmail | Regional webmail (India) | Both — free; Rediffmail Pro paid | Free: POP3 only; Pro: IMAP/POP3/SMTP | Pro / business only | Full address + password; IMAP host is rediffmailpro.com for Pro | https://univik.com/email-settings/rediffmail.html |
| 27 | Inbox.lv / Inbox.lt / Inbox.eu / Mail.ee | Regional webmail (Baltics) | Both — free; Premium paid | Yes IMAP/POP3/SMTP, off by default | Premium / check plan | Enable external POP3/IMAP/SMTP in options; use separate special password shown on activation; free SMTP rate-limited | https://help.inbox.lv/tag/imap |
| 28 | Inbox.com | Legacy webmail — **UNVERIFIED active** | Unknown | Unknown | Unknown | Do not confuse with Inbox.lv; no current official IMAP/login verification found — treat as legacy/unverified | https://giggal.ai/free-email-providers |
| 29 | Mailo | Regional/privacy webmail (France, ex-NetCourrier) | Both — free; premium/family paid | Yes IMAP/POP3/SMTP | Yes, paid/premium | Mailo account password; app password if 2FA enabled (verify per plan) | https://www.mailpick.info/ |
| 30 | Posteo | Privacy webmail (Germany) | Paid only (~€1/mo, no free) | Yes IMAP/POP3/SMTP, CalDAV/CardDAV | **No** | Account password; anonymous signup/payment allowed; optional crypto mailbox password | https://bouncecheck.email/blog/best-private-email-service |
| 31 | Mailfence | Privacy/OpenPGP webmail (Belgium) | Both — free 500MB mail; paid Entry/Pro/Ultra | Paid-only IMAP/POP3/SMTP/ActiveSync (Entry+); free/Base = no IMAP | Paid only (Entry+) | Account password; OpenPGP key passphrase separate for encrypted mail | https://www.fosslinux.com/44615/the-best-secure-private-email-services-for-privacy.htm |
| 32 | StartMail | Privacy webmail (Netherlands) | Paid only (trial) | Yes IMAP/SMTP; POP3 per some lists | Yes, paid domain plan | Account password; PGP/password encryption per message; unlimited disposable aliases | https://bouncecheck.email/blog/best-private-email-service |
| 33 | Hushmail | Privacy/secure-forms webmail (Canada) | Paid only (trial) | Yes IMAP/POP3/SMTP | Yes | Passphrase login; secure web forms are a separate feature | https://bouncecheck.email/blog/best-private-email-service |
| 34 | Runbox | Privacy webmail (Norway) | Paid only (trial) | Yes IMAP/POP3/SMTP | Yes | Account password; optional PGP via client/plugin, not built-in E2EE | https://bouncecheck.email/blog/best-private-email-service |
| 35 | Kolab Now | Privacy/groupware webmail (Switzerland) | Paid only (30-day trial) | Yes IMAP/POP3/SMTP, ActiveSync/DAV | Yes | Account password; note: enabling 2FA may disable IMAP/DAV/ActiveSync per provider docs | https://en.wikipedia.org/wiki/Comparison_of_webmail_providers |
| 36 | mailbox.org | Privacy/office webmail (Germany) | Paid only (trial; Light/Standard/Premium) | Yes IMAP/POP3/SMTP | Yes | Account password; PGP built-in optional | https://privacyratings.com/alternatives/mail-com/ |
| 37 | CounterMail | Privacy/OpenPGP webmail (Sweden) | Paid only; **new registrations closed** per rating source | Yes IMAP; POP3 No | Yes | Account password + OpenPGP; diskless servers | https://privacyratings.com/alternatives/mail-com/ |
| 38 | Disroot | Community/activist webmail (Netherlands) | Free, donation-funded | Yes IMAP/POP3/SMTP | Yes per rating source (verify eligibility) | Disroot account password; approval-based signup | https://privacyratings.com/alternatives/mail-com/ |
| 39 | Riseup | Activist webmail (US collective) | Free, donation-funded, invite-only | Yes IMAP/POP3/SMTP | No | Riseup account password; invite required for account | https://privacyratings.com/alternatives/mail-com/ |
| 40 | Autistici / Inventati | Activist webmail (Italy) — **shutting down per 2026 source** | Free, donation-funded | Yes IMAP/POP3/SMTP (mail.autistici.org) | Yes for collectives/domains hosted there | Full address + password; source reports domain disabled Aug 2026 and wind-down — verify before supporting | https://www.gblock.app/articles/autistici-inventati-shutdown-16000-activist-emails-2026 |
| 41 | Libero Mail | Regional webmail (Italy) | Both — free; Libero Mail Plus paid | Yes IMAP/POP3/SMTP | Paid / business only | Normal password, or app password (Password per App) if Password Sicura on | https://imap-notifier.com/help/ |
| 42 | Virgilio Mail | Regional webmail (Italy, Italiaonline group) | Free | Yes IMAP/POP3/SMTP | No | Normal password, or app password if Password Sicura on; same group as Libero | https://ferrowl.com/guides/ |
| 43 | Tiscali Mail (Italy) | Regional/ISP webmail (Italy) | Free with account / paid options | Yes IMAP/POP3/SMTP (imap.tiscali.it) | No | Normal Tiscali password | https://mcpemails.com/connect |
| 44 | Orange Mail | Regional/ISP webmail (France) | Free with Orange account / included | Yes IMAP/POP3/SMTP | No | Dedicated mail-app password required; enable POP/IMAP access in Mail Orange; web password no longer works in apps | https://patriotmail.ai/imap-config |
| 45 | La Poste Mail (laposte.net) | Regional webmail (France) | Free | Yes IMAP/POP3/SMTP, SSL only | No | Normal laposte.net password | https://ferrowl.com/guides/ |
| 46 | Free.fr Mail | Regional/ISP webmail (France, Iliad) | Free with Free account | Yes IMAP/POP3/SMTP (Zimbra webmail) | No | Free email account password | https://ferrowl.com/guides/ |
| 47 | SFR Mail | Regional/ISP webmail (France) | Included with SFR account | Yes IMAP/POP3/SMTP | No | Normal SFR password | https://imap-notifier.com/help/ |
| 48 | T-Online / Telekom Mail | Regional/ISP webmail (Germany) | Both — free basic; premium paid | Yes IMAP/POP3/SMTP | Paid / Magenta plans | Separate password for email programs (Passwort für E-Mail-Programme), not Telekom login password | https://imap-notifier.com/help/ |
| 49 | freenet Mail | Regional webmail (Germany) | Both — free; premium paid | Yes IMAP/POP3/SMTP | No / paid limited | Enable POP3/IMAP/SMTP in settings first; normal password; locks 10 min after 3 wrong passwords | https://imap-notifier.com/help/ |
| 50 | Seznam Email | Regional webmail (Czechia) | Free; paid premium options | Yes IMAP/POP3/SMTP | Paid / Seznam domain services | Normal password, or app password if 2FA on | https://imap-notifier.com/help/ |
| 51 | Centrum.cz | Regional webmail (Czechia) | Free | Yes IMAP/POP3/SMTP | No | Normal password, or app password if 2FA on; different company from Centrum.sk | https://bluemail.me/help/add-account-quick-fixes/ |
| 52 | Atlas.cz / Volný.cz | Regional webmail (Czechia) | Free | Yes IMAP/POP3/SMTP (per provider lists) | No | Normal password, or app password if 2FA on | https://imap-notifier.com/help/ |
| 53 | WP Poczta | Regional webmail (Poland) | Both — free; paid premium | Yes IMAP/POP3/SMTP, off by default | Paid / business only | Enable IMAP/POP in Opcje > IMAP/POP; full address + password | https://bluemail.me/help/polish-email-providers/ |
| 54 | o2 Poczta / Tlen.pl | Regional webmail (Poland, WP Group) | Free | Yes IMAP/POP3/SMTP, off by default; different servers from WP | No | Enable IMAP/POP in Opcje; full address + password | https://bluemail.me/help/polish-email-providers/ |
| 55 | Interia Poczta | Regional webmail (Poland) | Both — free; paid premium | Yes IMAP/POP3/SMTP, off by default | Paid / hosting only | Enable mail-program access; no app password — enabling 2-step login blocks mail programs per Interia guide | https://bluemail.me/help/polish-email-providers/ |
| 56 | Onet Poczta | Regional webmail (Poland) | Both — free; paid premium | IMAP Yes; **POP3 withdrawn 5 May 2026**; SMTP Yes | Paid / business only | Enable IMAP slider in Settings > Account; full address + password | https://bluemail.me/help/polish-email-providers/ |
| 57 | Gazeta.pl Poczta | Regional webmail (Poland) | Free | Yes IMAP/POP3/SMTP (per provider lists) | No | Normal password; enable client access if required | https://patriotmail.ai/imap-config |
| 58 | Ukr.net Mail | Regional webmail (Ukraine) | Both — free; paid premium | Yes IMAP/POP3/SMTP | Paid / business only | Normal password; app password if 2FA on (verify) | https://www.mailpick.info/ |
| 59 | I.ua / Meta.ua Mail | Regional webmail (Ukraine) | Free | Yes IMAP/POP3/SMTP (per provider lists) | No | Normal password | https://giggal.ai/free-email-providers |
| 60 | ABV.bg | Regional webmail (Bulgaria) | Both — free; paid premium | Yes IMAP/POP3/SMTP | Paid / business only | Normal password | https://www.mailpick.info/ |
| 61 | Mail.bg / Dir.bg | Regional webmail (Bulgaria, Net Info group) | Free | Yes IMAP/POP3/SMTP (per provider lists) | No | Normal password; same group domains as ABV.bg per provider list | https://giggal.ai/free-email-providers |
| 62 | Freemail.hu | Regional webmail (Hungary) | Free | Yes IMAP/POP3/SMTP | No | Allow email programs in Settings > Mail first; logins from outside Hungary may be restricted | https://imap-notifier.com/help/ |
| 63 | Citromail.hu | Regional webmail (Hungary) | Free | Yes IMAP/POP3/SMTP (per provider lists) | No | Normal password; same group as Freemail.hu | https://giggal.ai/free-email-providers |
| 64 | Azet.sk | Regional webmail (Slovakia) | Free | Yes IMAP/POP3/SMTP | No | Full email address as username in apps (not short account name) + password; SMTP 465 only, 587 has no auth | https://bluemail.me/help/slovak-email-providers/ |
| 65 | Centrum.sk | Regional webmail (Slovakia) | Free; 5GB upgrade free via SMS verification | Yes IMAP/POP3/SMTP; sending only on larger mailbox | No | Full address + password; foreign/VPN login may trigger emergency mode requiring new password | https://bluemail.me/help/slovak-email-providers/ |
| 66 | Atlas.sk | Regional webmail (Slovakia) | Free | Yes IMAP/POP3 (imap.atlas.sk); SMTP via centrum.sk | No | Full address + password; same service as Centrum.sk/Pobox.sk | https://bluemail.me/help/slovak-email-providers/ |
| 67 | Pobox.sk | Regional webmail (Slovakia) | Free | Yes IMAP/POP3 (imap.pobox.sk); SMTP via centrum.sk | No | Full address + password; same service as Centrum.sk | https://bluemail.me/help/slovak-email-providers/ |
| 68 | SAPO Mail / MEO Mail | Regional webmail (Portugal) | Both — free webmail; SAPO Mail Premium paid | Paid-only IMAP/POP3/SMTP; free = webmail only | No | SAPO password, only with Premium subscription for clients | https://ferrowl.com/guides/ |
| 69 | Terra Mail (terra.com.br) | Regional webmail (Brazil) | Paid only now — free mailboxes deactivated 2024; non-BR domains closed 2017 | Yes IMAP/POP3/SMTP on paid plan | No | Full address + Terra password; only terra.com.br still live | https://bluemail.me/setup/terra-com-br-email-account-settings/ |
| 70 | UOL Mail | Regional webmail (Brazil) | Paid subscription only | Yes IMAP/POP3/SMTP while subscription active | No for personal; UOL Host separate | Full address + UOL password; enable IMAP in webmail; SMTP host is smtps.uol.com.br | https://univik.com/email-settings/uol.html |
| 71 | BOL Mail (bol.com.br) | Regional webmail (Brazil, UOL group) | Both — free basic webmail-only; paid plans | Yes IMAP/POP3/SMTP, enable in webmail; paid for full client use | No | Full address + BOL password; enable protocol in Configurações > Servidores | https://smtpedia.com/bol-com-br-email-settings-pop3-imap-and-smtp/ |
| 72 | iG Mail (ig.com.br) | Regional webmail (Brazil) | Free / paid options | Yes IMAP/POP3/SMTP (imap.ig.com.br) | No | Normal password | https://patriotmail.ai/imap-config |
| 73 | Globo Mail (globo.com) | Regional webmail (Brazil) | Free with Globo account | Yes IMAP/POP3/SMTP (per provider lists) | No | Globo account password | https://www.speakfam.com/supported-email-providers/ |
| 74 | Lycos Mail | Legacy US webmail | Both — free; MailPlus premium paid | Paid-only IMAP/POP3/SMTP (MailPlus) | No | Full address + password, MailPlus subscription required for clients | https://www.emailsorters.com/blog/lycos-mail-setup/ |
| 75 | Excite Mail | Legacy US webmail — **DEAD** | Was free | No — shut down 31 Aug 2021 | No | No login; migrated users went to paid BlueTie | https://www.filefix.org/what-is/excitemail.html |
| 76 | Juno Mail | Legacy US ISP/webmail (United Online) | Both — free limited; Platinum/Turbo paid | POP3/SMTP Yes; IMAP host does not resolve per Dec 2026 DNS check — treat IMAP as unverified | No | Full address + password; third-party client access historically paid-tier only | https://smtpedia.com/juno-email-settings-pop3-imap-and-smtp/ |
| 77 | NetZero Mail | Legacy US ISP/webmail (United Online) | Both — free limited; paid plans | POP3 only; no IMAP; SMTP Yes | No | Username/password; third-party POP generally tied to paid plan (unverified) | https://peep.moe/providers.html |
| 78 | EarthLink Mail | Legacy US ISP webmail | Included with EarthLink account / paid | Yes IMAP/POP3/SMTP | Hosting plans only | Full address + normal EarthLink password; no app password/OAuth | https://help.earthlink.net/portal/en/kb/articles/email-server-settings |
| 79 | Mail2World | US webmail / white-label | Both — free; Premium paid | Free: none; Paid: IMAP/POP3/SMTP | Paid / white-label | Account password; premium required for clients | https://En-Academic.com/dic.nsf/enwiki/2052538 |
| 80 | HEY | Paid independent webmail (37signals, US) | Paid only ($99/yr, trial) | **No IMAP/POP3/SMTP** | Yes, paid | HEY account password in own apps/web only; forwarding out is workaround | https://peep.moe/providers.html |
| 81 | India.com Mail | Regional webmail (India) — **UNVERIFIED active** | Was free | Historically POP3/IMAP per old list; current status unverified | No | Legacy listing only; verify live before supporting | https://www.webdevelopersnotes.com/unlimited-storage-email-account |
| 82 | Times Mail / Times Internet | Regional webmail (India) — **UNVERIFIED** | Unknown | Unknown | Unknown | No current official mail service verification found in this pass | https://www.webdevelopersnotes.com/unlimited-storage-email-account |
| 83 | Sify Mail | Legacy ISP mail (India) — **DEAD/legacy** | Was free/ISP | No — most @sify.com inactive, no valid MX per 2026 source | No | No current consumer login verified | http://mailtester.com/blog/sify-vsnl-legacy-email-addresses-bouncing-india/ |
| 84 | InMail | Webmail — **UNVERIFIED** | Unknown | Unknown | Unknown | Ambiguous name; no distinct verified consumer service found — do not invent | https://giggal.ai/free-email-providers |
| 85 | 139 Mail (China Mobile) / 189 Mail (China Telecom) | Carrier webmail (China) | Free with carrier account | Yes IMAP/POP3/SMTP (per provider lists) | No | Carrier account password / authorization code; phone-number based accounts | https://bytesagain.com/skill/emailbox |

Notes: Do not list as active without warning: Excite Mail (dead 2021), Sify (dead/legacy), Autistici/Inventati (reported wind-down 2026), CounterMail (registrations closed), Terra non-Brazil domains (closed 2017). UNVERIFIED: Inbox.com, India.com Mail, Times Mail, InMail. Grouped brands: Libero/Virgilio, ABV.bg/Mail.bg/Dir.bg, Freemail.hu/Citromail.hu, Centrum.sk/Atlas.sk/Pobox.sk, WP/o2 (same group, different servers), UOL/BOL (same group, different servers), GMX/Mail.com/WEB.DE (United Internet). Login methods in this slice: OAuth2 (Google, Microsoft), app passwords, authorization codes (China/Korea), dedicated mail-program passwords (Telekom, Orange), enable-IMAP-in-webmail toggles, Proton Bridge local IMAP, webview/own-app-only for Tuta and HEY.

---

# 2. Privacy/Encrypted Mail + Disposable/Temp Mail — 60 rows

Privacy/encrypted: 22 rows — 17 apparently active, 2 defunct (Skiff, CTemplar), 1 disrupted/reported shutting down (Autistici/Inventati), 2 identity/status-unverified (Secure-Mail, Safe-mail), Lavabit counted active-but-current-signup-unverified. Forwarding cross-references: 5 (SimpleLogin, Addy.io/AnonAddy, DuckDuckGo Email Protection, Firefox Relay, iCloud Hide My Email), not counted as mailboxes. Disposable/temp: 38 rows. Most disposable are web-only, receive-only, no IMAP — they need web/API tile, not a normal mailbox tile.

## 2A. Privacy / Encrypted Mail — 22

| Name | Type | Free/Paid | IMAP/POP3/API | Custom domain | Login method notes | Source |
|---|---|---|---|---|---|---|
| Proton Mail | E2E encrypted mailbox, Switzerland | Free 1GB; Mail Plus $3.99/mo annual | IMAP/SMTP **Paid via Proton Bridge desktop app only**; no native IMAP, no POP3; proprietary API | Yes, paid | Username + password + optional 2FA; Bridge uses separate local password. Mobile = Proton apps only | https://www.serplark.com/blog/best-secure-email-service/ |
| Proton for Business | E2E encrypted business mailbox | Paid, Mail Essentials $6.99/user/mo annual | Same Bridge-only IMAP/SMTP on paid plans | Yes, multiple domains | Admin-provisioned users; username/password/2FA; Bridge per desktop | http://goodlisticle.com/blog/secure-encrypted-business-email-providers |
| Tuta (formerly Tutanota) | E2E encrypted mailbox incl. subject/calendar/contacts, Germany | Free 1GB; Revolutionary €3/mo annual | **No IMAP/POP3/SMTP**; proprietary API, own apps only | Yes, paid (3 on Revolutionary) | Email + password + 2FA/recovery code; no third-party client login possible | https://www.cysoro.com/blog/best-secure-email-provider-for-privacy/ |
| StartMail | OpenPGP privacy mailbox + unlimited aliases, Netherlands | Paid $4.99/mo annual; 7-day trial, no free | IMAP/SMTP Yes; POP3 reported in comparisons | Yes, paid/domain plan | Username/password + 2FA; app passwords for IMAP | https://statwharf.com/best/secure-email-providers/ |
| Mailfence | OpenPGP mailbox/office suite, Belgium | Free; Base €2.50/mo annual | IMAP/POP3/SMTP **Entry plan and up**; free = webmail only | Yes, Entry and up | Email/password + 2FA; separate client password/app password for IMAP | http://goodlisticle.com/blog/secure-encrypted-business-email-providers |
| Posteo | Private mailbox, encrypted storage option, Germany | Paid €1/mo, no free | IMAP/POP3/SMTP Yes | **No** | Anonymous signup possible, no personal details; username/password + 2FA | https://www.serplark.com/blog/best-secure-email-service/ |
| Fastmail | Privacy-respecting standard mailbox (not E2E by default), Australia/US/EU servers | Paid; Individual $5/mo annual, 30-day trial, no free | IMAP/POP3/SMTP Yes (not Basic); **JMAP API Yes** with API token | Yes, except Basic; up to ~101 domains Individual | Web login password + 2FA; **app password required for IMAP/POP/SMTP**, API token for JMAP | https://courant.app/en/blog/custom-domain-email-icloud-workspace-fastmail/ |
| Hushmail | OpenPGP secure mailbox, healthcare/legal focus, Canada | Paid from ~$59.99/yr; business $11.99/mo reported Feb 2026 | POP3/SMTP Yes in comparisons; IMAP **Unverified**; web + iOS app | Yes, Small Business/business plans | Email/password; secure-message question/answer for outside recipients | https://github.com/lissy93/email-comparison/pull/43 |
| CounterMail | OpenPGP mailbox, diskless servers, Sweden | Paid ~$4/mo reported Feb 2026; no free | IMAP Yes; SMTP Yes | Yes, paid + setup fee reported | Username/password + optional USB key/TOTP 2FA; anonymous signup reported | https://notes.aliciasykes.com/35375/comparison-of-private-secure-emai-providers |
| Riseup | Activist collective mailbox, encrypted at rest, US | Free, donation-funded, invite-only | IMAP/POP3/SMTP Yes, incl. Tor onion services | No | Invite code to join; username/password; no phone/personal info required | https://www.riseup.net/en/email/clients/claws |
| Disroot | Volunteer non-profit platform mailbox, Netherlands | Free 1GB; paid extra storage | IMAP/POP3/SMTP Yes, free accounts included | Yes, lifetime perk for donation/supporters | Username/password, normal password for IMAP; Roundcube webmail; optional Mailvelope PGP | https://disroot.org/services/email |
| Autistici/Inventati | Activist collective mailbox, Italy — **DISRUPTED 2026** | Free, donation-funded, human-approved request | IMAP/POP3/SMTP Yes historically; servers moved mail.autistici.org → mail.inventati.org Aug 2026 | Unverified / collective domains reported | Written statement of shared principles, human approval, no ID/phone; username/password + OTP/hardware token. Reports Aug–Sep 2026: autistici.org domain unreachable, then shutdown announced — **verify live before listing as available** | https://keepitfree.ai/technical-updates/frequently-asked-questions-august-2026/ |
| Kolab Now | Open-source groupware mailbox, Switzerland | Paid CHF 5/mo email, CHF 9.90 groupware; no free | IMAP/POP3/SMTP Yes | Yes, Group/groupware plan | Username/password; PGP via desktop client | https://ethical.net/resource-category/email-services/ |
| Runbox | Private mailbox, employee-owned, Norway | Paid from $19.95/yr reported 2026; no free | IMAP/POP3/SMTP Yes | Yes, paid plans | Username/password + 2FA; PGP via browser plugin/client | https://jatheon.com/blog/secure-email-providers/ |
| Mailbox.org | Private mailbox + office, Germany | Paid from €1/mo Light; 30-day trial, no free | IMAP/POP3/SMTP Yes; ActiveSync on higher plans reported | Yes, Standard plan and up | Username/password + 2FA; app passwords for clients; PGP in webmail | https://notes.aliciasykes.com/35375/comparison-of-private-secure-emai-providers |
| Secure-Mail | **UNVERIFIED identity** — multiple unrelated services use this name | Unknown | Unknown | Unknown | Do not integrate until exact domain/operator is named | https://cryptoemailss.com/en/onion-mail/ |
| Skiff Mail | **DEFUNCT** E2E mailbox suite | Was free/paid | Was proprietary, no IMAP | Was yes, paid | **Shut down 9 Aug 2024** after Notion acquisition Feb 2024; forwarding ended 9 Feb 2025. No login possible | https://articles.mintflow.dev/articles/best-private-email-providers-2026/ |
| Lavabit | Encrypted mailbox, US; shut 2013, relaunched 2017 with DIME/Magma | Paid subscription historically | Current IMAP/POP3/API **Unverified** | Unknown | Relaunch initially former users only; current open-signup status not verified — verify live before listing | https://thehackernews.com/2017/01/encrypted-email-lavabit.html |
| Safe-mail (safe-mail.net) | Legacy secure mailbox — **status unverified** | Unknown | Unknown | Unknown | Listed in provider comparisons with no current pricing/protocol confirmation; verify live before listing | https://digdeeper.love/articles/pdfs/email.pdf |
| Neo / Neomailbox (neo.email) | Secure mailbox, Switzerland, since 2003 | Paid from $49.95/yr 1GB | IMAP/POP3/SMTP + webmail Yes | Subdomain @you.neo.email Yes; own custom domain Unverified | Username/password; unlimited addresses at own subdomain | http://www.neomailbox.com/services/secure-email/ |
| CTemplar | **DEFUNCT** “armored email” | Was free/paid | Was proprietary, no mail-client support reported | Was paid | **Shut down May 2022**; owner said security could no longer be guaranteed. No login possible | https://cyberinsider.com/ctemplar-email-shutting-down-alternatives/ |
| OnionMail / Onion Mail | Tor-native anonymous PGP mailbox, US LLC | Free + premium tiers | IMAP/SMTP **Premium**; POP3 reported via Tor | No evidence found / Unknown | Username/password only, no phone; clearnet + native .onion login; crypto payment for premium | https://onionmail.org/secure-email |

Forwarding cross-references (not mailboxes): SimpleLogin (now Proton), Addy.io formerly AnonAddy, DuckDuckGo Email Protection (@duck.com aliases), Firefox Relay, iCloud Hide My Email. All forward to a real mailbox; login is via parent account (Proton/Addy/Mozilla/Apple/Duck app), custom domain Yes for SimpleLogin/Addy paid, No for Duck/Firefox/iCloud aliases.

## 2B. Disposable / Temp Mail — 38

General login rule: **no account, no password** unless noted. Public inboxes can be read by anyone who knows/guesses the address. Almost none support IMAP/POP3; API access is the only programmatic route where it exists.

| Name | Type | Free/Paid | IMAP/POP3/API | Custom domain | Login method notes | Source |
|---|---|---|---|---|---|---|
| Mailinator | Public disposable inbox + QA/testing platform | Free public; Business ~$79–99/mo | No IMAP/POP3; **API/webhooks Paid** | Yes, private domains paid | No signup for public inbox — type any name; paid account login for private domains/API | https://www.cysoro.com/blog/best-temporary-email-service/ |
| Temp-Mail.org (Temp Mail) | Timed disposable inbox + apps/extensions | Free; Premium ~$7.99–10/mo | No IMAP/POP3; API Paid via RapidAPI reported | Yes, Premium | No registration; address auto-generated, receive-only free | https://adziq.com/blog/best-temporary-email-services/ |
| Temp-mail.io | Timed disposable inbox | Free; Premium paid | No IMAP/POP3; API Unknown | Unknown | No signup basic; browser/address history; 1 day free, 30 days premium reported | https://www.toptempmail.com/blog/best-temporary-email-services |
| TempMail (tempmail.com / generic “TempMail” brands) | Timed disposable inbox, many clones | Mostly free | No IMAP/POP3; API varies by clone | Usually No | No signup; **name is ambiguous** — pin exact domain before integrating | https://giggal.ai/disposable-email-providers |
| Guerrilla Mail | Disposable inbox that can also send, since 2006 | Free; own domain $9.99/yr | No IMAP/POP3; **API Yes** (partial, no auth/SLA) | Yes, $9.99/yr own-domain option | No signup; random or chosen name; scrambled address option; mail deleted ~1 hour | https://www.freecustom.email/blog/freecustomemail-vs-mailinator-vs-guerrilla-mail-disposable-email-api-comparison-2026 |
| Sharklasers | Guerrilla Mail domain variant (@sharklasers.com, also grr.la, spam4.me, pokemail.net etc.) | Free, same as Guerrilla | Same Guerrilla API | Same as Guerrilla | Same inbox as Guerrilla Mail, alternate domain to bypass blocklists — not a separate service | https://docs.lodol.com/docs/integrations/guerrilla-mail |
| 10MinuteMail | 10-minute disposable inbox | Free | No IMAP/POP3/API | No | No registration; address expires in 10 min, extendable in 10-min steps | https://www.cysoro.com/blog/best-temporary-email-service/ |
| ThrowAwayMail | Timed disposable inbox | Free | No IMAP/POP3; API Unknown | No | No signup; addresses last ~48 hours reported | https://simpleverifier.com/disposable |
| YOPmail | Public disposable inbox, 8-day retention | Free | No IMAP/POP3/API | No | No account; any name @yopmail.com already exists; anyone knowing name can read; reply allowed | https://adziq.com/blog/best-temporary-email-services/ |
| Maildrop | Public disposable inbox, developer-leaning | Free; paid tier reported $5/mo in one ranking | No IMAP/POP3; **GraphQL/API limited Yes** | No (self-host possible) | No signup; make up any name; public inbox; cleared after 24h without new mail reported | https://1hemail.com/compare.html |
| GetNada → Inboxes.com | Disposable inbox, renamed | Free; account-managed private inbox option | No IMAP/POP3; API Yes reported | No | Guest no-signup or registered account; messages kept 7 days; domains rotated with notice | https://dervalo.forum/en/services?cat=temp-mail |
| Mohmal | 45-minute disposable inbox, Arabic/English | Free; paid reported in one ranking | No IMAP/POP3; API Unknown | Unknown | No signup; random or chosen memorable name; 45 min, renewable | https://www.cysoro.com/blog/best-temporary-email-service/ |
| EmailOnDeck | Two-step disposable inbox + apps/extensions | Free; Pro paid, price unpublished | No IMAP/POP3; API Pro reported | Exclusive domains Pro; own domain Unknown | No signup; private inbox lasts most of day; Pro adds sending + 100+ addresses | https://dervalo.forum/en/services?cat=temp-mail |
| FakeMail / Fake Mail Generator / EmailFake | Disposable inbox, name variants/clones | Free | No IMAP/POP3; API Unknown | No | No signup; **ambiguous brand** — pin exact domain (fakemail.net, emailfake.com etc.) before integrating | https://giggal.ai/disposable-email-providers |
| Tempail | Timed disposable inbox | Free | No IMAP/POP3; API Unknown | No | No signup; ~1 hour retention reported | https://simpleverifier.com/disposable |
| InboxKitten | Open-source-style public disposable inbox | Free | No IMAP/POP3; API Unknown/none meaningful | No | No signup; public inbox, anyone knowing address can read | https://www.shieldsignup.com/providers |
| TrashMail | Disposable **forwarding** addresses (now redirects to Aionda Mail reported) | Free up to 25 addresses; Plus €1.99/mo | No IMAP/POP3; API Unknown | Unknown | Account login; creates forwarding address to real inbox, expires by time/message count | https://www.softforja.com/blog/best-disposable-email-services/ |
| Dispostable | Public disposable inbox | Free | No IMAP/POP3; API Unknown | No | No signup; public inbox, ~3 days reported | https://simpleverifier.com/disposable |
| Mailnesia | Public disposable inbox, no password | Free | No IMAP/POP3; API Unknown | No | No signup/password; indefinite but public — anyone knowing address can read | https://simpleverifier.com/disposable |
| Spamgourmet | Limited-use disposable forwarding addresses | Free | No IMAP/POP3; API Unknown | No (own domains for forwarding patterns) | Account login; address auto-created on first use, forwards then expires after set message count | https://www.shieldsignup.com/providers |
| MyTrashMail | Disposable inbox | Free | No IMAP/POP3; API Unknown | No | No signup reported; listed in disposable domain registries | https://simpleverifier.com/disposable |
| MailCatch | Public temporary inbox | Free | No IMAP/POP3; API Unknown | No | No signup; public, session-based retention reported | https://simpleverifier.com/disposable |
| Anonymouse | Anonymous email/remailer (anonymouse.org) | Free | No IMAP/POP3; API Unknown | No | Web form to send anonymously; not a normal receiving inbox — verify current form before listing | https://giggal.ai/disposable-email-providers |
| Burner Mail | Reusable burner forwarding addresses, browser extension | Paid ~$24.99/mo annual reported; no free for new users in Dec 2026 comparison | No IMAP/POP3; API Unknown | Unknown | Account + extension login; per-site burner forwards to real inbox, blockable | https://www.softforja.com/blog/best-disposable-email-services/ |
| SimpleLogin disposable aliases | Alias forwarding (cross-ref, Proton) | Free limited; Premium ~$4/mo reported | No IMAP/POP3; API Yes | Yes, Premium | Proton/SimpleLogin account login; aliases forward to real mailbox, PGP optional | https://promapranker.com/blog/best-disposable-email-services |
| DuckDuckGo Email Protection aliases | Alias forwarding (cross-ref) | Free | No IMAP/POP3/API | No | Duck app/account; @duck.com alias forwards, trackers stripped | https://promapranker.com/blog/best-disposable-email-services |
| MinuteInbox | Timed disposable inbox | Free | No IMAP/POP3; API Unknown | No | No signup; short-lived inbox | https://282mail.com/blog/best-free-temp-mail-services |
| LuxusMail | Disposable inbox (luxusmail.org domain) | Free | No IMAP/POP3; API Unknown | No | No signup reported; listed in disposable registries | https://giggal.ai/disposable-email-providers |
| Mail.tm (+ Mail.gw) | API-first temporary mailbox, receive-only | Free; Premium reported | No IMAP/POP3/SMTP; **REST API Yes, free, no API key** | No | Auto-generated address + password; exchange for JWT bearer token; messages ~7 days | https://publicapis.io/mail.tm-api |
| TempMail.lol | Disposable inbox | Free | No IMAP/POP3; API Unknown | No | No signup; rotating domains, simple interface | https://282mail.com/blog/best-free-temp-mail-services |
| eTempMail | Disposable inbox | Free | No IMAP/POP3; API Unknown | No | No signup; rotating domains reported | https://282mail.com/blog/best-free-temp-mail-services |
| AdGuard Temp Mail | Temporary inbox from AdGuard | Free | No IMAP/POP3; API Unknown | No | No account for quick signup use; mailbox up to 6 months reported in one ranking | https://www.softforja.com/blog/best-disposable-email-services/ |
| Moakt | 1-hour disposable inbox, many languages/domains | Free | No IMAP/POP3; API Unknown | No | No signup; private inbox, adjustable lifetime | https://email-temp.com/temp-mail |
| Tempr.email | Disposable inbox, 30-day retention | Free; free account for password protection | No IMAP/POP3; API Unknown | No | No signup, or free account to password-protect inbox; many domains | https://email-temp.com/temp-mail |
| Temp Mail Plus (mailto.plus) | Disposable inbox with selectable lifetime | Free/paid tiers reported | No IMAP/POP3; API Unknown | Unknown | No signup; 10 min–7 day lifetimes, can send reported | https://dervalo.forum/en/services?cat=temp-mail |
| MintEmail | Temporary private anonymous inbox | Free | No IMAP/POP3; API Unknown | No | No signup reported | https://email-temp.com/temp-mail |
| AnonBox | Disposable inbox (anonbox.net) | Free | No IMAP/POP3; API Unknown | No | No signup; listed in disposable registries | https://letterlint.com/disposable-email-domains?via=guide |
| MailSlurp | Developer disposable/test inboxes | Free tier; paid plans | No IMAP/POP3 as consumer mail; **full REST API Yes** | Yes, paid | API key account login; programmable inbox lifespan, webhooks — QA/testing, not consumer temp mail | https://www.mexseo.info/blog/fake-email-generators/ |

Integration notes: Normal IMAP tile works for StartMail, Mailfence (Entry+), Posteo, Fastmail, CounterMail, Riseup, Disroot, Kolab Now, Runbox, Mailbox.org, Neomailbox, OnionMail (premium). Special/own-app only: Proton (Bridge desktop only), Tuta (no IMAP). Do not list as available: Skiff, CTemplar. Flag disrupted: Autistici/Inventati. Verify before listing: Lavabit, Safe-mail, Secure-Mail. Disposable = web/API tile, label public/anyone-can-read in UI where applicable.

---

# 3. Self-Hostable / Open Source Servers and Clients + Protocols — 96 rows

76 server/client entries (28 full suites, 8 server components/delivery platforms, 7 self-hosted webmail front ends, 12 open-source desktop/mobile/terminal clients, 21 proprietary/productivity/team/provider clients) + 20 protocol/API/auth rows. For clients, Custom domain = N/A means client does not provide domain; it can be used with a custom-domain mailbox if provider supports protocol. For servers, Custom domain = Yes means operator can host mail for domains they control, subject to DNS/TLS/deliverability. Where price/licence/maintenance was not verified, marked verify.

## 3A. Full suites, groupware, and packaged mail servers — 28

| Name | Type | Free / Paid / Licence | IMAP / API | Custom domain | Login-method notes | Source |
|---|---|---|---|---|---|---|
| Mailcow | Server suite, Docker | Free, GPL-3.0; paid support/hosting may exist | Yes, IMAP/POP3/SMTP; admin API | Yes | Mailbox password; LDAP/SSO options depending on configuration; app passwords for clients | https://docs.marwan.ma/tech/foss-mail-collaboration-suites-compared.html |
| Mail-in-a-Box | Server appliance/installer | Free, CC0 | Yes, IMAP/POP3/SMTP | Yes | Mailbox password; admin-created users; Roundcube webmail login | https://docs.marwan.ma/tech/foss-mail-collaboration-suites-compared.html |
| iRedMail | Server installer/suite | Free open-source edition; paid Enterprise/support | Yes, IMAP/POP3/SMTP | Yes | Mailbox password; LDAP/AD in suitable editions/configurations | https://www.smartertools.com/smartermail/comparisons/open-source-mail-servers |
| Zimbra | Groupware server | Paid licensed editions; no official free builds since 9.0 reported | Yes, IMAP/POP3/SMTP; APIs | Yes | Password, LDAP/AD, SAML/SSO in licensed configurations | https://docs.marwan.ma/tech/foss-mail-collaboration-suites-compared.html |
| Kopano | Groupware server | Formerly AGPL community + paid; collaboration suite EOL 31 Mar 2025, successor is Kopano Cloud | Yes, IMAP/POP3 via gateway; ActiveSync via Z-Push | Yes | Password, LDAP/AD; Outlook via ActiveSync/MAPI-related routes | https://en.wikipedia.org/wiki/Kopano_(software) |
| Grommunio | Groupware server | AGPL-3.0 community, free up to 5 users reported; paid editions | Yes, IMAP/POP3/SMTP, EWS, ActiveSync, MAPI/HTTP | Yes | Password, LDAP/AD; Outlook/mobile sync login | https://docs.marwan.ma/tech/foss-mail-collaboration-suites-compared.html |
| Nextcloud Server + Nextcloud Mail | Collaboration server + webmail client app; **not itself a mail server** | Free AGPL-3.0; paid Enterprise | Mail app connects to external IMAP/SMTP; Nextcloud APIs | N/A for mail; Nextcloud can be on custom domain | Nextcloud account, LDAP/SAML/SSO options; separate IMAP credentials or OAuth where configured | https://nextcloud.com/groupware/ |
| SOGo | Groupware/webmail server | Free GPL/LGPL components; commercial support | Yes, IMAP/SMTP, CalDAV/CardDAV, ActiveSync | Yes, with backend mail server | Password, LDAP/AD, SSO options | https://www.panelica.com/blog/roundcube-alternatives-2026 |
| Stalwart Mail Server | All-in-one server | Open-source AGPL/enterprise-licence model reported; paid Enterprise features | Yes, IMAP, POP3, SMTP, JMAP, CalDAV, CardDAV; management API | Yes | Password, OAuth/OIDC and directory options depending on edition/configuration | https://github.com/stalwartlabs/stalwart |
| Maddy | All-in-one/composable server | Free, GPL-3.0 | Yes, IMAP/SMTP; POP3 support verify by version/configuration | Yes | Local password accounts and external auth modules; configuration-dependent | https://github.com/Mindbaz/awesome-opensource-email |
| Mailu | Docker mail suite | Free, MIT reported | Yes, IMAP/POP3/SMTP | Yes | Mailbox/admin password; optional external auth depending on setup | https://opensaurus.org/category/email-servers/ |
| Docker Mailserver | Docker mail suite | Free, MIT | Yes, IMAP/POP3/SMTP | Yes | File/CLI-managed accounts, LDAP options; mailbox password/app password | https://opensaurus.org/category/email-servers/ |
| Modoboa | Mail hosting/admin + webmail platform | Free, ISC; paid extensions/support may exist | Yes, through Postfix/Dovecot IMAP/SMTP | Yes | Modoboa account password; LDAP options | https://docs.marwan.ma/tech/foss-mail-collaboration-suites-compared.html |
| Citadel | Groupware/mail server | Free, GPL reported | Yes, IMAP/POP3/SMTP | Yes | Citadel account password; external auth verify | https://sourceforge.net/software/mail-servers/for-mid-size-business/?sort=name |
| Kolab | Groupware server | Open-source components; paid Kolab Now/enterprise services | Yes, IMAP/SMTP; ActiveSync via Syncroton in suitable deployments | Yes | LDAP-based account login; Roundcube webmail | https://en.wikipedia.org/wiki/List_of_collaborative_software |
| Open-Xchange / OX App Suite | Groupware/webmail platform | Community/limited free edition reported; mainly paid/provider licensing | Yes, connects to IMAP/SMTP backend; OX APIs | Yes | Account password, LDAP/AD, SSO depending on deployment | https://opensource.com/article/21/11/open-source-alternatives-microsoft-exchange |
| Axigen | Mail/groupware server | Free edition up to 10 users/domains reported; paid | Yes, IMAP/POP3/SMTP, ActiveSync in suitable editions | Yes | Mailbox password, LDAP/AD options | https://www.wplegible.com/blog/best-self-hosted-email-server-software/ |
| Kerio Connect | Mail/groupware server | Paid subscription | Yes, IMAP/POP3/SMTP, ActiveSync | Yes | Password, AD/LDAP; Outlook connector login | https://www.smartertools.com/smartermail/comparisons/smartermail-comparisons |
| MDaemon | Windows mail/groupware server | Paid; trial reported | Yes, IMAP/POP3/SMTP, ActiveSync/mobile sync in suitable editions | Yes | Mailbox password, AD/LDAP options, MFA/app-password features verify by edition | https://www.wplegible.com/blog/best-self-hosted-email-server-software/ |
| hMailServer | Windows mail server | Free, AGPL-3.0; maintenance/fork status verify | Yes, IMAP/POP3/SMTP | Yes | Mailbox password, AD integration options | https://www.smartertools.com/smartermail/comparisons/smartermail-comparisons |
| Mercury Mail Transport System | Windows mail server | Free for private/non-profit; paid commercial licence | Yes, SMTP/POP3/IMAP | Yes | Mercury/Pegasus account credentials; password-controlled submission options | https://www.pmail.com/ |
| MailEnable | Windows mail/groupware server | Free Standard; paid Professional/Enterprise | Yes, IMAP/POP3/SMTP; ActiveSync/CalDAV/CardDAV in suitable editions | Yes | Mailbox password, AD options | https://www.wplegible.com/blog/best-self-hosted-email-server-software/ |
| IceWarp | Mail/collaboration server and cloud | Paid | Yes, IMAP/POP3/SMTP, ActiveSync/Outlook sync options | Yes | Password, LDAP/AD, SSO/MFA depending on plan/deployment | https://www.wplegible.com/blog/best-self-hosted-email-server-software/ |
| SmarterMail | Mail/groupware server | Free for 10 mailboxes reported; paid perpetual licences | Yes, IMAP/POP3/SMTP, MAPI, EWS, EAS, CalDAV, CardDAV | Yes | Mailbox password, AD/LDAP, MFA/app-password options verify | https://www.smartertools.com/smartermail/comparisons/smartermail-comparisons |
| Carbonio / Carbonio CE | Groupware server | CE free AGPLv3; paid Email/Workspace editions | Yes, IMAP/POP3/SMTP; ActiveSync as paid/add-on feature reported | Yes | Password, LDAP/AD; 2FA/SAML reported absent from CE | https://zextras.com/carbonio-community-edition |
| BlueMind | Groupware/mail server | Open-source core with paid subscription/support; current terms verify | Yes, IMAP/SMTP and groupware sync; API verify | Yes | Password, LDAP/AD, SSO options verify | https://imapsync.lamiral.info/S/imapservers.shtml |
| Tine 2.0 / Tine | Groupware server/web client | Open source; hosted/paid services may exist | Yes, IMAP/SMTP backend, CalDAV/CardDAV, ActiveSync options | Yes | Tine account, LDAP/AD options | https://www.davx5.com/tested-with |
| Group-Office | Groupware/CRM server/web client | Community free AGPLv3; paid editions/hosting | Yes, IMAP/SMTP backend, CalDAV/CardDAV, ActiveSync options | Yes | Group-Office account, LDAP options | https://marketplace.microsoft.com/en-nz/product/cloudimg1647283583153.group-office-ubuntu-24-04 |

## 3B. Server components and delivery/API platforms — 8

| Name | Type | Free / Paid / Licence | IMAP / API | Custom domain | Login-method notes | Source |
|---|---|---|---|---|---|---|
| Cyrus IMAP | Mailbox/calendar/contacts server | Free open source | Yes, IMAP/POP3, JMAP, CalDAV, CardDAV | Yes | SASL mechanisms, LDAP/Kerberos/PAM/database backends | https://rest-mail.com/email-explained/landscape/servers-compared |
| Dovecot | Mailbox access server | Free LGPL core; Dovecot Pro paid | Yes, IMAP/POP3, Sieve/ManageSieve; submission service | Yes | Password databases, LDAP, PAM, SQL, Kerberos/GSSAPI, OAuth-related options depending on setup | https://rest-mail.com/email-explained/landscape/servers-compared |
| Postfix | MTA/SMTP server component | Free open source | No mailbox IMAP; SMTP only | Yes, for sending/receiving domains | SMTP AUTH usually delegated to Dovecot/Cyrus SASL | https://rest-mail.com/email-explained/landscape/servers-compared |
| Exim | MTA/SMTP server component | Free, GPL | No mailbox IMAP; SMTP only | Yes, for sending/receiving domains | SMTP AUTH via configured authenticators/SASL | https://rest-mail.com/email-explained/landscape/servers-compared |
| Haraka | Programmable SMTP server | Free, MIT | No mailbox IMAP; SMTP/plugin APIs | Yes, for SMTP domains | Auth plugins; proxy or custom authentication | https://github.com/Mindbaz/awesome-opensource-email |
| WildDuck | IMAP/POP3/API mail server | Free, EUPL-1.2 | Yes, IMAP/POP3 and HTTP API | Yes | API-managed users; mailbox password/token options verify | https://mailkite.dev/guides/servers/getting-started/open-source-mail-servers/ |
| Postal | Sending/receiving delivery platform, not personal mailbox server | Free, MIT | API and SMTP; no normal IMAP mailbox access | Yes, sending/inbound domains | Postal admin/API credentials and SMTP credentials | https://opensaurus.org/category/email-servers/ |
| Apache James | Java mail server platform | Free, Apache-2.0 | Yes, IMAP/POP3/SMTP and JMAP in suitable packaging; admin APIs | Yes | User repository/database/LDAP options depending on packaging | https://james.staged.apache.org/james-project/3.10.0/servers/index.html |

## 3C. Self-hosted webmail front ends — 7

| Name | Type | Free / Paid / Licence | IMAP / API | Custom domain | Login-method notes | Source |
|---|---|---|---|---|---|---|
| Roundcube | Webmail client | Free, GPLv3-or-later with exceptions | Connects to IMAP/SMTP; plugin APIs | N/A | IMAP username/password; OAuth/SSO through plugins/configuration | https://www.cloudspress.com/6-best-free-and-open-source-web-based-email-clients-in-2026/ |
| RainLoop | Webmail client, archived | Formerly free/community and paid editions; archived, last release reported 2022 | Connects to IMAP/SMTP | N/A | IMAP username/password | https://respirecloud.com/blog/roundcube-alternatives/ |
| SnappyMail | Webmail client, RainLoop fork | Free, AGPL-3.0 | Connects to IMAP/SMTP; Sieve support | N/A | IMAP username/password; PGP support reported | https://respirecloud.com/blog/roundcube-alternatives/ |
| Horde / IMP | Groupware framework + webmail | Free open source, GPL components | Connects to IMAP/SMTP | N/A | Horde/IMAP authentication, LDAP/SSO options | https://privacyratings.com/webmail/ |
| AfterLogic WebMail Lite/Pro and MailSuite Pro | Webmail; MailSuite is also a server bundle | Lite free AGPLv3; Pro/MailSuite paid | Lite/Pro connect to IMAP/SMTP; MailSuite provides POP3/IMAP/SMTP | N/A for webmail; Yes for MailSuite | IMAP account login; admin account for MailSuite | https://afterlogic.com/mailsuite/linux-email-server |
| Cypht | Multi-account webmail aggregator | Free, LGPL-2.1 reported | Connects to IMAP/SMTP, JMAP, EWS | N/A | Separate login/OAuth for each connected account, depending on provider | https://www.cloudspress.com/6-best-free-and-open-source-web-based-email-clients-in-2026/ |
| Mailpile | Local webmail client, legacy | Free, AGPL-3.0-or-later; original development halted, successor work reported | Connects to IMAP/SMTP | N/A | Local Mailpile login plus mailbox credentials; OpenPGP-focused | https://en.wikipedia.org/wiki/Mailpile |

## 3D. Open-source desktop, mobile, and terminal clients — 12

| Name | Type | Free / Paid / Licence | IMAP / API | Custom domain | Login-method notes | Source |
|---|---|---|---|---|---|---|
| K-9 Mail / Thunderbird for Android | Android client | Free open source; Thunderbird Android based on K-9 | Yes, IMAP/POP3/SMTP | N/A | Password/app password; OAuth for supported providers | https://opensourceprojects.cc/blog/best-open-source-email-clients |
| FairEmail | Android client | Free open source, GPL-3.0; paid Pro features may exist | Yes, IMAP/POP3/SMTP | N/A | Password/app password; OAuth for supported providers; no EWS/ActiveSync reported | https://pagkugi.com/compare/all |
| Thunderbird Desktop | Desktop client | Free, MPL-2.0 | Yes, IMAP/POP3/SMTP; native Exchange/EWS support added in recent versions reported | N/A | OAuth for Google/Microsoft; password/app password for generic IMAP | https://aiemaily.com/blog/best-open-source-email-client |
| Evolution | Linux GNOME groupware client | Free, GPL/LGPL | Yes, IMAP/POP3/SMTP, EWS | N/A | OAuth, password/app password, Exchange login | https://nerdtechy.com/best-open-source-email-client |
| KMail / Kontact | Linux KDE client/groupware | Free open source | Yes, IMAP/POP3/SMTP, EWS options | N/A | OAuth where supported; password/app password | https://nerdtechy.com/best-open-source-email-client |
| Geary | Linux GNOME client | Free, LGPL-2.1-or-later reported | Yes, IMAP/SMTP; POP3 generally no | N/A | OAuth for Gmail/Outlook-type accounts; IMAP password/app password | https://aiemaily.com/blog/best-open-source-email-client |
| Mailspring | Desktop client | Free open-source core; paid Pro features | Yes, IMAP/SMTP; POP3 generally no | N/A | OAuth for major providers; IMAP password/app password | https://pagkugi.com/compare/all |
| Claws Mail | Lightweight desktop client | Free, GPL | Yes, IMAP/POP3/SMTP | N/A | Password/app password; OAuth support verify by build/provider | https://linuxstans.com/best-email-clients-linux/ |
| Sylpheed | Lightweight desktop client | Free, GPL/LGPL components; old stable release reported | Yes, IMAP/POP3/SMTP | N/A | Password/app password; modern OAuth support verify | https://en.wikipedia.org/wiki/Comparison_of_e-mail_clients |
| Alpine | Terminal client | Free open source | Yes, IMAP/POP3/SMTP | N/A | Password/app password; OAuth/XOAUTH2 configuration-dependent | https://pagkugi.com/compare/all |
| Mutt / NeoMutt | Terminal client | Free, GPL | Yes, IMAP/POP3/SMTP, often with helper tools | N/A | Password/app password; OAuth token helpers/configuration | https://linuxstans.com/best-email-clients-linux/ |
| aerc | Terminal client | Free, MIT reported | Yes, IMAP/SMTP, JMAP, Maildir | N/A | Password/app password; OAuth configuration-dependent | https://linuxstans.com/best-email-clients-linux/ |

## 3E. Proprietary, productivity, team, and provider clients — 21

| Name | Type | Free / Paid | IMAP / API | Custom domain | Login-method notes | Source |
|---|---|---|---|---|---|---|
| BlueMail | Cross-platform client | Free plan; paid plan | Yes, IMAP/POP3, Exchange ActiveSync, provider APIs reported | N/A | OAuth for major providers; IMAP password/app password | https://eztoolset.com/best/email-productivity-apps/ |
| Spike | Cross-platform/team client | Free plan; paid | Yes, provider/IMAP access reported; exact generic IMAP limits verify | N/A | Google/Microsoft/provider OAuth or mailbox login | https://toolgpa.com/categories/email/iphone |
| Spark Mail | Cross-platform client | Free plan; paid | Yes, IMAP and EWS/provider access | N/A | OAuth for major providers; IMAP password/app password | https://eztoolset.com/the-best-email-clients-weve-tested-for-2026/ |
| Canary Mail | Cross-platform client | Free plan; paid | Yes, IMAP/provider access; PGP support | N/A | OAuth for major providers; IMAP password/app password | https://toolgpa.com/categories/email/iphone |
| Newton Mail | Cross-platform client | Free plan/trial and paid plans listed in 2026 directories | Provider/IMAP access reported; current generic-account limits verify | N/A | Provider OAuth or mailbox login | https://toolgpa.com/categories/email/iphone |
| Polymail | Web/desktop/iOS client | Paid/trial | Mainly connected provider accounts; generic IMAP support verify | N/A | Provider OAuth/account login | https://toolgpa.com/categories/email/iphone |
| Superhuman | Productivity client | Paid; separate Superhuman Go product also exists | Gmail and Outlook focused; no general self-hosted IMAP assumption | N/A | Google/Microsoft OAuth | https://toolgpa.com/categories/email/iphone |
| HEY | Email service + client | Paid; trial, no free plan reported | No generic third-party IMAP client access assumption; HEY accounts only | Yes on HEY for Domains | HEY account login | https://toolgpa.com/categories/email/iphone |
| Shortwave | AI email client | Free plan; paid | Gmail-focused API access; generic IMAP verify/do not assume | N/A | Google OAuth | https://toolgpa.com/categories/email/iphone |
| Missive | Team/shared-inbox client | Free limited plan reported; paid per user | Yes, Gmail, Outlook/Exchange, iCloud, generic IMAP/SMTP | N/A | Provider OAuth; IMAP password/app password; team SSO on higher plans | https://www.replyless.ai/blog/best-email-management-software-2026/ |
| Front | Team/shared-inbox platform | Paid per seat; trial | Gmail/Google Workspace and Microsoft 365/Exchange focused; generic IMAP verify | N/A | Provider OAuth; SSO/SCIM on suitable plans | https://www.replyless.ai/blog/best-email-management-software-2026/ |
| eM Client | Desktop groupware client | Free personal tier; paid | Yes, IMAP/POP3/SMTP, Exchange/EWS | N/A | OAuth for major providers; password/app password; PGP/S/MIME | https://smtpedia.com/email-clients-directory/ |
| The Bat! | Windows desktop client | Paid | Yes, IMAP/POP3/SMTP | N/A | Password/app password; OAuth support verify by version/provider | https://smtpedia.com/email-clients-directory/ |
| Becky! Internet Mail | Windows desktop client | Paid/shareware; current terms verify | Yes, IMAP/POP3/SMTP reported | N/A | Password/app password; modern OAuth support verify | https://en.wikipedia.org/wiki/Comparison_of_e-mail_clients |
| Apple Mail | Built-in Apple client | Included with Apple devices/OS | Yes, IMAP/POP3/SMTP, Exchange ActiveSync on iOS/iPadOS; macOS Exchange historically EWS, Graph transition reported | N/A | Apple/Google/Microsoft OAuth where supported; app-specific passwords for iCloud/generic accounts where required | https://getpoint.ai/guides/alternatives-to-outlook/for-email |
| Outlook Desktop / New Outlook | Microsoft desktop/mobile/web client | New Outlook free with ads on some accounts; classic Outlook paid/Microsoft 365 | Yes, Microsoft account/Exchange, Gmail, Yahoo, iCloud, IMAP/POP in new Outlook | N/A | Microsoft/Google/provider OAuth; some third-party mail syncs through Microsoft cloud | https://appmaxx.com/en/2026/09/25/best-email-clients/ |
| Windows Mail | Former built-in Windows client | Discontinued; support ended 31 Dec 2024 | Was IMAP/POP3/Exchange; now cannot send/receive | N/A | Legacy Microsoft/provider login; do not build for it except migration/import | https://getpoint.ai/guides/alternatives-to-outlook/for-email |
| Gmail App | Google mobile client | Free | Gmail API for Google accounts; other accounts via IMAP in mobile app | N/A; custom domain through Google Workspace | Google OAuth; IMAP login for non-Google accounts | https://getpoint.ai/guides/alternatives-to-outlook/for-email |
| Yahoo Mail App | Yahoo mobile/web client | Free; paid Yahoo plans may exist | Yahoo account access; third-party account features verify | N/A; custom domain only through suitable Yahoo business products | Yahoo account login/OAuth | https://toolgpa.com/categories/email/iphone |
| Proton Mail App | Encrypted provider client | Free and paid Proton plans | No direct generic IMAP to Proton; paid Proton Bridge provides local IMAP/SMTP for desktop clients | Yes on suitable paid plans | Proton account login; Bridge uses local client credentials | https://getpoint.ai/guides/alternatives-to-google-workspace-email/both-big-providers |
| Tuta Mail App | Encrypted provider client | Free and paid Tuta plans | No third-party IMAP access; Tuta apps/web only | Yes on suitable paid plans | Tuta account login | https://getpoint.ai/guides/alternatives-to-google-workspace-email/both-big-providers |

## 3F. Protocols and APIs — 20 rows

Reference only for MuseAi-Mail: the app core is webview per service, not an IMAP/OAuth protocol client build. This table records what each service supports behind its webmail.

| Protocol / API | What it does | Ports / Auth | Big-provider / ecosystem support | MuseAi-Mail requirement |
|---|---|---|---|---|
| IMAP4rev1 / IMAP4rev2 | Synchronized mailbox folders, flags, search, server-side storage | 993 implicit TLS; 143 STARTTLS. Password, app password, OAuth SASL | Gmail, Outlook/Microsoft 365, Yahoo, iCloud, Fastmail, most self-hosted servers | Reference |
| POP3 | Downloads mail, traditionally to one device; optional leave-on-server | 995 implicit TLS; 110 STARTTLS. Password/app password/OAuth where supported | Gmail, Outlook, Yahoo, iCloud-related setups, many hosts/self-hosted | Reference, legacy/import |
| SMTP Submission | Client sends mail through its provider | 465 implicit TLS; 587 STARTTLS. SMTP AUTH password/app password/OAuth | Nearly every provider and self-hosted server | Reference |
| SMTP Relay | Server-to-server delivery | 25, opportunistic/required TLS depending on policy | All mail servers | Server-side only |
| JMAP for Mail | Modern JSON-over-HTTPS mailbox sync, sending, push/state changes | 443 HTTPS; Bearer/OAuth or app password | Fastmail, Stalwart, Cyrus, Apache James, aerc/Cypht clients | Reference, modern/self-hosted |
| Exchange ActiveSync, EAS | Mobile mail, calendar, contacts, tasks, device policy sync | 443 HTTPS; OAuth/modern auth or legacy basic auth on some servers | Microsoft 365/Outlook, Exchange, Grommunio, SOGo, SmarterMail, Kerio, IceWarp, MailEnable | Reference; licensing complexity |
| Exchange Web Services, EWS | SOAP API for Exchange mail/calendar/contacts | 443 HTTPS; OAuth required for Microsoft 365 | Exchange Server and older Microsoft 365 clients; Microsoft 365 EWS retirement begins 1 Apr 2027 reported | Legacy reference only |
| Microsoft Graph Mail API | REST API for Outlook/Microsoft 365 mail, folders, sending, calendar, contacts | 443 HTTPS; Microsoft Entra OAuth 2.0 delegated/app permissions | Outlook.com and Microsoft 365/Exchange Online | Reference |
| Gmail API | REST API for Gmail messages, labels, drafts, history, sending | 443 HTTPS; Google OAuth 2.0 scopes | Gmail and Google Workspace only | Reference |
| Yahoo Mail API | No broadly available general-purpose third-party mailbox API should be assumed | Use IMAP/SMTP over TLS; Yahoo OAuth/app-password rules verify at build time | Yahoo Mail | Do not design around unverified Yahoo API |
| CalDAV | Calendar sync | 443 HTTPS; Basic/app password/OAuth depending on provider | iCloud, Fastmail, Nextcloud, SOGo, Stalwart, Cyrus, many groupware servers; Google uses OAuth | Reference if calendars in scope |
| CardDAV | Contacts sync | 443 HTTPS; Basic/app password/OAuth depending on provider | iCloud, Fastmail, Nextcloud, SOGo, Stalwart, Cyrus, many groupware servers | Reference if contacts in scope |
| OAuth 2.0 / OpenID Connect / XOAUTH2 / OAUTHBEARER | Browser/app sign-in without storing mailbox password; token-based IMAP/SMTP/API access | HTTPS authorization flow; SASL XOAUTH2/OAUTHBEARER for IMAP/SMTP | Google, Microsoft, Yahoo, Fastmail and other modern providers | Reference; webview login handles sign-in |
| App Passwords | Scoped, revocable password for clients that cannot use OAuth | Used over IMAP/POP3/SMTP/CalDAV/CardDAV TLS connections | Google and iCloud still support in defined cases; Microsoft 365 basic-auth/app-password path removed for most protocols | Reference fallback |
| OpenPGP / PGP | End-to-end message encryption/signing and key management | No mail port; works inside message content | Thunderbird, FairEmail, KMail, Evolution, Canary, Proton ecosystem, Mailpile | Reference |
| S/MIME | Certificate-based message encryption/signing | No mail port; X.509 certificates inside message content | Apple Mail, Outlook, Thunderbird, Evolution, KMail, eM Client, enterprise groupware | Reference |
| Mozilla Autoconfig | Discovers IMAP/POP3/SMTP settings from domain/provider database | HTTPS/XML, commonly autoconfig.<domain> or well-known paths | Thunderbird ecosystem and providers publishing autoconfig | Reference for easy setup |
| Microsoft Autodiscover | Discovers Exchange/Outlook account settings | HTTPS/XML/JSON; OAuth or legacy auth depending on server | Microsoft 365, Exchange, Grommunio, SmarterMail and other Exchange-compatible servers | Reference |
| Sieve / ManageSieve | Server-side filtering rules; ManageSieve edits scripts remotely | Sieve runs on server; ManageSieve commonly 4190 with STARTTLS | Dovecot/Pigeonhole, Cyrus, Stalwart, Fastmail and many hosts | Reference |
| MTA-STS and DANE | Server-to-server TLS policy/authentication | DNS/HTTPS policy for MTA-STS; DNSSEC/TLSA for DANE | Gmail, Microsoft, Fastmail, Stalwart and security-focused hosts | Not a client login protocol |

Protocol sources: https://lettio.eu/blog/imap-vs-pop3/ ; https://learn.microsoft.com/lv-lv/exchange/clients-and-mobile-in-exchange-online/deprecation-of-basic-authentication-exchange-online ; https://learn.microsoft.com/en-us/exchange/client-developer/exchange-web-services/office-365-rest-apis-for-mail-calendars-and-contacts

---

# 4. Domain/Forwarding/Alias + Business/Workspace Mail — 105 rows

44 forwarding/alias/developer-inbound (14 pure forwarding/registrar, 13 alias/masked-email, 3 routing features of mailbox hosts, 10 developer inbound/sending APIs, 4 not-email/duplicate notes) + 61 business/workspace. **Critical rule: forwarding-only and alias services have no mailbox and no IMAP login.** The app cannot log in to Cloudflare Email Routing, Namecheap forwarding, DuckDuckGo aliases, etc. as an inbox; it must open the destination mailbox where mail lands, and optionally manage aliases/forwards through provider web/API. Developer inbound services deliver by webhook/API, not IMAP.

## 4A1. Pure forwarding / registrar forwarding — forwarding-only = no mailbox/IMAP (14)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method / MuseAi-Mail note |
|---|---|---|---|---|---|
| Cloudflare Email Routing | Domain forwarding, receive-only | Free | No IMAP; Cloudflare API/Workers | Yes, domain must use Cloudflare DNS | Cloudflare account login/API token to manage rules; read mail in destination inbox. No “Login with Cloudflare” mailbox. |
| ImprovMX | Domain forwarding; paid SMTP sending | Free + Paid | No IMAP; API Yes | Yes | ImprovMX account/API key; destination inbox login for reading. |
| ForwardEmail.net / Forward Email | Forwarding; paid mailbox/SMTP on higher plans | Free + Paid | Free: No IMAP; Paid: IMAP/SMTP/API reported | Yes, unlimited domains reported | Account login/API key; free tier is forwarding-only. |
| Namecheap Email Forwarding | Registrar forwarding | Free with domain/DNS | No | Yes, up to 100 forwards reported | Namecheap account login; cannot send as domain from forwarding; use Private Email for mailbox. |
| GoDaddy Email Forwarding | Registrar forwarding, legacy | Legacy credits only for standalone; otherwise paid mailbox feature | No | Yes | GoDaddy account; free bundled forwarding retired with Workspace Email. New users should not plan on free GoDaddy forwarding. |
| Squarespace Domains Email Forwarding, formerly Google Domains | Registrar forwarding | Free with Squarespace domain | No | Yes, up to 100 aliases | Squarespace account; Google Domains no longer exists, domains migrated to Squarespace in 2023. Forwarding uses Mailgun behind scenes. |
| Porkbun Email Forwarding | Registrar forwarding | Free, up to 20/domain | No | Yes | Porkbun account; replies show personal address unless paid hosted email is used. No catch-all reported. |
| Gandi forwarding/aliases | Registrar forwarding + paid mailboxes | Forwarding included; mailboxes Paid | Forwarding: No IMAP; mailbox: IMAP | Yes | Gandi account; forwarding addresses cannot send. Free mailboxes ended 2023-11-30 per comparison. |
| OVHcloud mail redirection / MX Plan forwarding | Registrar/host forwarding + mailboxes | Paid/bundled | Forwarding: No; mailbox: IMAP/POP/SMTP | Yes | OVHcloud account for rules; mailbox password for IMAP. |
| IONOS Email Forward | Forward-only address or mailbox forwarding | Bundled/Paid | Forward-only: No IMAP; mailbox: IMAP | Yes | IONOS account login to create forward; no mailbox for forward-only address. |
| Hover forwarding/mail | Registrar forwarding + Titan mailboxes | Paid; no free email reported | Forwarding: No; mailbox: IMAP/POP | Yes | Hover account; forwarding is paid feature. |
| Epik forwarders / business email | Registrar/host forwarders + mailbox plans | Paid | Forwarders: No; mailbox: IMAP/POP/SMTP | Yes | Epik account/cPanel-style management; unlimited forwarders on email plans reported. |
| Dynadot email forwarding | Registrar forwarding | Free with domain/DNS reported | No | Yes | Dynadot account; separate email product for mailbox. |
| Shopify email forwarding | Store-domain forwarding only | Included with Shopify domain/store | No | Yes | Shopify admin; no mailbox, forwarding breaks/stops when custom MX records are added. |

Sources A1: https://www.cysoro.com/blog/best-email-forwarding-service/ ; https://postelva.com/free-email-forwarding-with-custom-domain/ ; https://www.namecheap.com/support/knowledgebase/subcategory/2214/email-forwarding/ ; https://kb.porkbun.com/article/10-how-to-set-up-email-forwarding ; https://mailbux.com/blog/email-comparisons/free-email-with-domain-purchase ; https://support.squarespace.com/hc/articles/19000909092237 ; https://oxinbox.com/blog/godaddy-email-forwarding ; https://www.ionos.ca/help/email/setting-up-mail-basic/creating-a-forwarding-email-address/ ; https://mail.nevtan.com/blog/how-to-get-email-for-your-shopify-wix-or-squarespace-domain-free

## 4A2. Alias / masked-email services (13)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method / note |
|---|---|---|---|---|---|
| SimpleLogin | Alias forwarding, Proton-owned, open source/self-hostable | Free 10 aliases + Premium | No mailbox IMAP; API/extensions | Paid | SimpleLogin/Proton account; reverse-alias replies. Mail lands in connected mailbox. |
| Addy.io, formerly AnonAddy | Alias forwarding, open source/self-hostable | Free + Lite/Pro Paid | No mailbox IMAP; API | Paid | Addy account/API key; replies on paid plans. |
| DuckDuckGo Email Protection | `@duck.com` alias forwarding, tracker stripping | Free | No | No | DuckDuckGo browser/extension setup; forwarding inbox login for reading/replying. |
| Firefox Relay | Mozilla alias masks, phone masking paid | Free + Premium | No | No | Mozilla account; replies Premium-only/within limits reported. Free mask count reports vary 5 vs 50 — verify live. |
| iCloud Hide My Email | Apple random relay aliases | Paid via iCloud+; limited via Sign in with Apple | No separate IMAP; iCloud Mail IMAP via app-specific password | No for Hide My Email; iCloud+ Custom Email Domain is separate | Apple ID; manage in Apple/iCloud settings, read in iCloud Mail. |
| Proton aliases / Proton Pass hide-my-email | Mailbox aliases + Pass aliases | Free limited + Paid | No direct IMAP; Proton Bridge paid for desktop IMAP/SMTP | Paid | Proton account; Pass aliases forward to mailbox, Mail aliases live in Proton mailbox. |
| Fastmail Masked Email | Masked addresses inside Fastmail mailbox | Paid, trial | Yes, Fastmail IMAP/JMAP/API | Yes on suitable plans | Fastmail account/app password; not a standalone forwarder. |
| Zoho Mail aliases/catch-all | Mailbox aliases, up to 30/mailbox reported | Free mailbox limited + Paid | Free: No IMAP/POP/ActiveSync; Paid: IMAP/API | Yes, even free plan 1 domain | Zoho account/admin console; alias mail lands in Zoho mailbox. |
| Burner Mail | Burner/alias forwarding | Paid for new users; legacy free reported | No IMAP reported | Verify live | Burner Mail account/extension; no free plan for new users since 2026-06-27 per tracker. |
| Blur by Abine | Masked email/phone/card | Retired/rebranded | No | No | Do not build new login for Blur; rebranded to IronVest in 2022. |
| IronVest | Successor to Blur; masked email/phone, password manager | Free + Paid | No mailbox IMAP; app/extension | No | IronVest account; masked cards reported paused, masked email still reported working. Verify current consumer status. |
| CatchNone | Alias reader app, extra verified | Free + Paid | No IMAP; own app | Yes, own domain on free reported | Apple-platform app account; receive-only by design, no reply as alias. |
| AliasFleet | Alias/forwarding, extra verified | Free + Paid | No mailbox IMAP reported | Paid | Account/API/webhooks on higher plans reported; two-way replies claimed. Newer service, verify independently. |

Sources A2: https://catchnone.com/articles/email-alias-services-compared/ ; https://www.cysoro.com/blog/best-email-alias-service/ ; https://getivy.ai/blog/best-masked-email-services-2026 ; https://www.zoho.com/mail/help/adminconsole/rates-and-limits.html ; https://agentdeals.dev/category/email ; https://passwordmanagement.net/reviews/ironvest/ ; https://tempomailusa.com/lp/temp-mail-for-blur-by-abine

## 4A3. Routing/alias features of mailbox hosts (3)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method / note |
|---|---|---|---|---|---|
| MXroute forwarding/aliases | Mailbox host with forwarders/aliases | Paid flat-rate | Yes IMAP/POP/SMTP; admin API reported | Yes, unlimited domains/mailboxes within storage | Mailbox password for IMAP; MXroute panel for routing. Real mailbox, not forwarding-only. |
| Migadu aliases/forwarding | Mailbox host, flat-rate by daily volume | Paid, trial | Yes IMAP/POP/SMTP; API | Yes, unlimited addresses/domains within plan limits | Mailbox password; admin panel/API for aliases, identities, forwarding. |
| Purelymail routing | Mailbox host, flat/pay-as-you-go | Paid, trial credit | Yes IMAP/POP/SMTP; API | Yes, unlimited people/domains within usage pricing | Mailbox password; web admin/API for routing rules. |

Sources A3: https://flatinbox.com/compare/migadu-vs-purelymail ; https://flatinbox.com/cheapest-email-hosting ; https://www.wplegible.com/blog/cheap-custom-domain-email-providers/

## 4A4. Developer inbound / sending APIs — not consumer mailboxes (10)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method / note |
|---|---|---|---|---|---|
| Mailgun Routes | Inbound routing to webhook/address/store + sending API | Free limited + Paid | API/webhook; No IMAP | Yes | API key/webhook signing key; route actions forward/POST/store. |
| SendGrid Inbound Parse | Inbound parse to webhook + sending API | Trial + Paid | API/webhook; No IMAP | Yes, dedicated hostname MX | API key; multipart POST, secure webhook yourself/OAuth/signature options reported. |
| Postmark Inbound | Inbound parse to JSON webhook + transactional sending | Free sending limited; inbound Paid Pro+ reported | API/webhook; No IMAP | Yes or `inbound.postmarkapp.com` address | Server API token; Basic auth/IP allowlist for webhook. |
| Amazon SES receiving | Raw inbound to S3/SNS/Lambda/WorkMail + sending | Pay-as-you-go | AWS API; No IMAP/POP | Yes, region-limited receiving | AWS IAM; you parse raw MIME yourself. |
| Mailjet Parse API | Inbound parse webhook + sending/marketing | Free sending; Parse Paid Premium 50k+ | API/webhook; No IMAP | Yes, or parse subdomain address | Public/private API keys; one parse address per API key reported. |
| Brevo, formerly Sendinblue | Transactional/marketing + inbound parse webhook | Free + Paid; inbound plan-gated reported | API/webhook; No IMAP | Yes, receiving subdomain separate from sending domain | API key header; JSON `items` webhook. |
| Resend | Developer sending API + receiving/inboxes | Free + Paid | API/webhook; No IMAP mailbox login | Yes | API key; received mail counts toward quota reported. |
| Loops | SaaS lifecycle/transactional sending | Free + Paid | API/SMTP sending; No inbound mailbox | Yes for sending | API key/dashboard; not a mailbox or general inbound host. |
| Customer.io | Marketing automation/transactional sending | Paid, no free reported | API; No IMAP/inbound mailbox | Yes for sending | Workspace API keys; transactional note only. |
| MailChannels / Mailchannels Email API | Transactional sending API/SMTP, host outbound filtering | Free limited + Paid | REST API/SMTP sending; No IMAP | Yes for sending | API key/SMTP credentials; not an inbox host. |

Sources A4: https://deadsimple.email/blog/email-to-webhook.html ; https://elma.sh/best/inbound-email-apis ; https://dev.mailjet.com/docs/email-api/parse-api/basic-setup ; https://developers.brevo.com/docs/inbound-parse-webhooks ; https://agentdeals.dev/category/email ; https://www.sequenzy.com/blog/best-api-first-email-platforms

## 4A5. Not email / duplicate notes (4)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method / note |
|---|---|---|---|---|---|
| Cloudflare Registrar | Domain registrar, not separate mail product | Domain pricing | No mailbox; Email Routing API as A1 | Yes via Email Routing | Same Cloudflare account as Email Routing; do not count as separate inbox. |
| Privacy.com | Virtual payment cards | Free + Paid | No email | No | Not email masking; cards only. Exclude from mail login list. |
| Apple iCloud Private Relay | Safari/network privacy relay | iCloud+ Paid | No email | No | Not email; do not confuse with Hide My Email. |
| “Relay” alone | Ambiguous term | — | — | — | Duplicates Firefox Relay unless another named Relay product is specified. Do not create a generic Relay login. |

## 4B. Business / workspace mail — 61

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method / note |
|---|---|---|---|---|---|
| Google Workspace | Suite mailbox, Gmail | Paid, trial | Yes IMAP/POP; Gmail API; OAuth2 | Yes | Google account OAuth2/passkeys/SSO; app passwords restricted by admin/policy. |
| Microsoft 365 / Exchange Online | Suite/Exchange mailbox | Paid, trial | Yes IMAP/POP; EWS/Graph API; ActiveSync | Yes | Microsoft Entra ID OAuth2/MFA/SSO; basic auth largely disabled. |
| Zoho Mail / Zoho Workplace | Business mailbox/suite | Free up to 5 users/1 domain reported + Paid | Free: No IMAP; Paid: IMAP/POP/ActiveSync/API | Yes | Zoho account/admin, MFA/passkeys reported. |
| Proton for Business | Encrypted business mailbox | Paid, trial | Bridge IMAP/SMTP desktop paid; no native mobile IMAP | Yes | Proton account, FIDO2/TOTP 2FA; mobile via Proton apps. |
| Tuta for Business, formerly Tutanota | Encrypted business mailbox | Free personal + Paid business | No IMAP/SMTP client access | Paid | Tuta account/apps only; MuseAi-Mail cannot IMAP-login — webview/app only. |
| Fastmail for Business | Business mailbox | Paid, trial | Yes IMAP/POP/JMAP/API | Yes, plan-dependent | Fastmail account/app passwords/passkeys. Basic plan may exclude own domain — verify tier. |
| Migadu | Flat-rate mailbox host | Paid | Yes IMAP/POP/SMTP/API | Yes | Mailbox password; admin panel. |
| Purelymail | Flat/pay-as-you-go mailbox host | Paid | Yes IMAP/POP/SMTP/API | Yes | Mailbox password; admin/API. |
| MXroute | Storage-priced mailbox host | Paid | Yes IMAP/POP/SMTP | Yes | Mailbox password; DirectAdmin-style panel reported. |
| Namecheap Private Email | Registrar mailbox | Paid, 30-day trial | Yes IMAP/POP/SMTP | Yes | Mailbox password/app passwords; webmail at Private Email. |
| GoDaddy Microsoft 365 / Professional Email | Resold Microsoft 365 and/or GoDaddy professional mailbox; Titan backend seller/region-dependent, verify | Paid | Yes IMAP; Graph if Microsoft 365 | Yes | GoDaddy account provisioning, then Microsoft or mailbox login. Do not assume Titan everywhere. |
| Hostinger Email / Titan via Hostinger | Host mailbox, Titan on some plans | Bundled trial + Paid | Yes IMAP/POP/SMTP | Yes | hPanel provisioning; mailbox password. |
| Titan Mail | Business mailbox sold via partners/registrars | Paid via partner | Yes IMAP/POP/SMTP | Yes | Titan/partner account; pricing set by seller, no single direct price list reported. |
| Lark Mail / Feishu Mail | Workspace suite mailbox | Free Starter up to 20 users reported + Paid | IMAP/SMTP reported, plan/admin dependent; Lark API | Yes, including free Starter reported | Lark account/SSO; verify IMAP enablement per tenant/region. |
| Yandex 360 for Business | Workspace mailbox | Paid; free custom-domain tier ended except nonprofits reported | Yes IMAP/SMTP/POP; API on plan | Yes | Yandex account, OAuth/app password; admin must enable protocols. |
| Alibaba Mail / AliMail | Enterprise mailbox, Alibaba Cloud/DingTalk ecosystem | Paid, editions vary | Yes IMAP/POP/SMTP reported | Yes | Alibaba Cloud/DingTalk admin + mailbox login; China-region/edition rules vary. |
| Tencent Exmail / WeCom Mail | Enterprise mailbox | Free basic/Paid editions reported, verify region | Yes IMAP/POP/SMTP via clients/Foxmail reported | Yes | WeCom/Tencent admin + mailbox login; account setup tied to WeCom in many editions. |
| NetEase Enterprise Mail, 163 qiye | Enterprise mailbox | Free enterprise edition historically + Paid | Yes IMAP/POP/SMTP reported | Yes | NetEase admin/mailbox login; distinct from personal @163.com. |
| mailbox.org | German privacy/business mailbox | Paid | Yes IMAP/POP/SMTP, ActiveSync, CalDAV/CardDAV | Yes | Mailbox password, 2FA; Open-Xchange webmail. |
| Posteo | Personal privacy mailbox, **not business custom-domain host** | Paid | Yes IMAP/POP/SMTP | **No** | Posteo account; posteo.de addresses only. Exclude from custom-domain business list. |
| Rackspace Email | Hosted mailbox, not Hosted Exchange | Paid | Yes IMAP/POP/SMTP | Yes | Mailbox password; Rackspace also resells/manages Microsoft 365 separately. |
| Intermedia Hosted Exchange / Exchange Email | Managed Exchange | Paid, 3-mailbox minimum reported | Yes Exchange/IMAP/ActiveSync; Graph depending plan | Yes | Intermedia/Microsoft credentials, MFA/SSO options. |
| AppRiver / OpenText, formerly Zix | Secure hosted Exchange/email security, encryption, archiving | Paid/quote | Exchange/IMAP depending product | Yes | Partner/admin provisioning; verify current product name/bundle before building login flow. |
| Sherweb | Microsoft cloud distributor/MSP channel, Exchange/Microsoft 365 | Paid/quote via partner | Yes via Microsoft 365/Exchange | Yes | Partner-managed Microsoft tenant login; not a direct consumer mailbox signup. |
| OVHcloud Email Pro / Hosted Exchange / MX Plan | Mailbox/Exchange tiers | Paid | Email Pro IMAP/POP/SMTPS; Exchange ActiveSync/OWA | Yes, external domains included reported | OVH account provisioning; mailbox/Exchange credentials. |
| IONOS Mail Basic/Business / Exchange | Registrar/host mailbox | Paid/bundled | Yes IMAP/POP/SMTP; Exchange tiers ActiveSync | Yes | IONOS account + mailbox password. |
| Gandi Mailboxes | Registrar mailbox | Paid | Yes IMAP/POP/SMTP | Yes | Gandi account + mailbox password; forwarding separate. |
| Hetzner mail, web hosting | Hosting-bundled mailbox | Paid hosting | Yes IMAP/POP/SMTP | Yes | Hetzner konsoleH + mailbox password; scripts must use SMTP 587 reported. |
| DreamHost Email | Hosting mailbox | Paid/bundled | Yes IMAP/POP/SMTP | Yes | DreamHost panel + mailbox password. |
| Bluehost Email / Professional Email | cPanel mailbox or Titan Professional Email | Paid/bundled | Yes IMAP/POP/SMTP; Titan SMTP if Professional | Yes | cPanel/Bluehost account + mailbox password. |
| SiteGround Email | Hosting mailbox, Site Tools | Paid hosting | Yes IMAP/POP/SMTP | Yes | Site Tools + mailbox password; server name from Mail Configuration. |
| A2 Hosting, now Hosting.com | cPanel hosting mailbox | Paid hosting | Yes IMAP/POP/SMTP | Yes | cPanel + mailbox password; rebrand means verify current plan names. |
| HostGator Email | cPanel mailbox, paid cPanel Email plans now | Paid; limited included mailboxes reported | Yes IMAP/POP/SMTP | Yes | Customer Portal/cPanel + mailbox password; forwarders separate. |
| InMotion Hosting Email | cPanel mailbox / Professional Email separate | Paid hosting | Yes IMAP/POP/SMTP | Yes | cPanel/AMP + mailbox password. |
| Liquid Web Email | Managed hosting mailbox / Exchange options, verify current offer | Paid/quote | Yes IMAP/POP/SMTP reported | Yes | Liquid Web account + mailbox credentials; validate current standalone email product. |
| WP Engine | WordPress hosting, **no mailbox product** | Paid hosting | No mailbox IMAP | Domain can point MX elsewhere | Use external mail host; do not list as email login. |
| Runbox | Norwegian mailbox host, business use | Paid | Yes IMAP/POP/SMTP | Yes | Runbox account/mailbox password, 2FA options. |
| Kolab / Kolab Now | Open-source groupware / hosted Kolab Now | Software free; Kolab Now Paid | Yes IMAP/POP/SMTP, ActiveSync reported | Yes | Kolab account; self-host login depends deployment. |
| Zimbra Collaboration | Mail/collaboration server, hosted by providers | Open-source free; Network Edition Paid | Yes IMAP/POP/SMTP, ActiveSync in paid/hosted | Yes | Server account; login endpoint depends host, not one central Zimbra cloud. |
| IceWarp | Mail/collaboration cloud or self-host | Paid | Yes IMAP/POP/SMTP, ActiveSync | Yes | IceWarp account/server credentials. |
| Axigen | Mail server/cloud for hosts/business | Free limited edition + Paid | Yes IMAP/POP/SMTP, ActiveSync | Yes | Server account; endpoint depends deployment. |
| Kerio Connect, GFI | Mail/collaboration server | Paid licence/hosted | Yes IMAP/POP/SMTP, ActiveSync | Yes | Server account; endpoint depends deployment. |
| SmarterMail, SmarterTools | Exchange-alternative server/cloud | Free limited + Paid licence | Yes IMAP/POP/SMTP, ActiveSync/EWS depending edition | Yes | Server account; endpoint depends deployment. |
| MailEnable | Windows mail server | Standard free + Paid editions | Yes IMAP/POP/SMTP; collaboration in paid | Yes | Server account; Windows deployment. |
| MDaemon | Windows mail server | Paid licence | Yes IMAP/POP/SMTP, ActiveSync | Yes | Server account; Windows deployment. |
| Neo Mail, neo.space | Freelancer/business mailbox with website tools | Paid | Yes IMAP/POP/SMTP after enabling third-party access | Yes | Neo account/mailbox password. **Not proven to be a Namecheap product**; treat as separate Neo service. |
| Spacemail, by Spaceship | Registrar-style business mailbox | Paid, 30-day trial reported | Yes IMAP/POP/SMTP | Yes | Spaceship/Spacemail account + mailbox password. Spelling is Spacemail. |
| HostArmada Email | cPanel hosting mailbox | Paid hosting | Yes IMAP/POP/SMTP via cPanel | Yes | cPanel + mailbox password; unlimited accounts within plan/storage reported. |
| ChemiCloud Email | cPanel hosting mailbox | Paid hosting | Yes IMAP/POP/SMTP via cPanel | Yes | cPanel + mailbox password; unlimited accounts reported. |
| ScalaHosting Email | cPanel/SPanel hosting or email hosting | Paid | Yes IMAP/SMTP, POP reported | Yes | cPanel/SPanel + mailbox password; hostname from Connect Device. |
| GreenGeeks Email Hosting | Email + website hosting | Paid | Yes IMAP/POP3/SMTP | Yes | GreenGeeks account/webmail + mailbox password. |
| StartMail Business | Privacy mailbox | Paid, trial | Yes IMAP/SMTP | Yes, unlimited domains on Business reported | StartMail account; PGP tools. |
| Mailfence | Privacy mailbox/groupware | Free limited + Paid | Paid/entry+: IMAP/POP/SMTP, ActiveSync reported | Paid | Mailfence account; OpenPGP in webmail. |
| Hushmail Business/Healthcare | Encrypted mailbox, HIPAA/legal focus | Paid/quote, trial | Yes POP/IMAP reported | Yes | Hushmail account; BAA/secure forms on healthcare plans. |
| Wix Business Email | Google Workspace resell | Paid | Yes via Google Workspace IMAP/API/OAuth | Yes | Wix provisioning, then Google account login. No Wix-native mailbox. |
| Squarespace Google Workspace / Essential Email by Titan | Resold Google Workspace or Titan; forwarding separate | Paid; 1 Workspace free year on some plans reported | Yes via Google or Titan IMAP | Yes | Squarespace provisioning, then Google/Titan login. |
| Shopify | Forwarding only, no mailbox | Included forwarding | No | Yes forwarding | Shopify admin; external mailbox required. Duplicate of A1, counted here as business-platform note. |
| Durable | Website/business builder, **no direct email service** | Paid builder | No mailbox | Connect external provider | Durable help reported: connect Google Workspace/another provider. Exclude as mail host. |
| Infomaniak kSuite / kMail | Swiss workspace mailbox, extra verified | Paid | Yes IMAP/SMTP reported | Yes | Infomaniak account/mailbox credentials. |
| Thexyz | Private/business mailbox, extra verified | Paid | Yes IMAP; ActiveSync/Sync upgrade reported | Yes | Thexyz account/mailbox credentials. |
| PolarisMail / EmailArray | Business mailbox host, extra verified | Paid | Yes IMAP/POP/SMTP reported in provider lists | Yes | PolarisMail account/mailbox credentials; verify current plans directly. |

Sources B: https://blog.pwnsy.com/best-business-email ; https://www.cysoro.com/blog/best-cheap-email-hosting-for-custom-domains/ ; https://flatinbox.com/compare/migadu-vs-purelymail ; https://www.wplegible.com/blog/cheap-custom-domain-email-providers/ ; https://360.yandex.com/business/corporate-mail ; https://www.larksuite.com/blog/google-workspace-alternatives ; https://emailtoolbox.io/guides/china-email-providers-comparison ; https://www.alibabacloud.com/help/en/alibaba-mail/latest/introduction-to-alibaba-mail ; https://www.ovhcloud.com/en-gb/emails/email-pro/ ; https://mcpemails.com/connect ; https://www.wplegible.com/blog/best-self-hosted-email-server-software/ ; https://en.wikipedia.org/wiki/Comparison_of_mail_servers ; https://support.neo.space/hc/en-us/articles/14463215360281-Configure-Neo-Mail-on-Outlook ; https://mailtrap.io/blog/email-hosting-providers/ ; https://www.greengeeks.com/email-hosting ; https://www.wix.com/domains/business-email ; https://lots.business/blog/website-builders-with-business-email ; https://altaitools.com/top/best-exchange-email-hosting/ ; https://www.webhostingdorks.com/2026/11/best-private-email-hosting-small-business.html ; https://winporter.com/web-hosting-with-free-email/ ; https://www.hostgator.com/help/article/how-do-i-create-email-accounts-in-cpanel

Design implications from this slice: forwarding/alias icons should not pretend to be inboxes — show destination inbox + “forwarding only, no mailbox” and link management to provider account/API. Custom-domain check is plan-gated for SimpleLogin, Addy.io, Zoho free IMAP, Fastmail Basic, Mailfence, Lark/Yandex editions, registrar bundles. Resellers are not new protocols: Wix/Squarespace = Google/Titan login; Sherweb/Rackspace Microsoft = Microsoft tenant login; Hostinger/Bluehost/Squarespace Titan = Titan. Server software is endpoint-based: Zimbra, IceWarp, Axigen, Kerio, SmarterMail, MailEnable, MDaemon, Kolab need user-entered server hostnames. Exclude as mailboxes: Privacy.com, Apple Private Relay, WP Engine, Durable, Shopify mailboxes, Posteo custom domains, retired Blur, retired Google Domains, legacy free GoDaddy forwarding.

---

# 5. ISP/Carrier Mail + Regional by Country + Niche/Other + Transactional/API — 237 rows

# Task 5 of 5 — ISP/Carrier Mail + Regional by Country + Niche/Other + Transactional/API

Research only. No build, no repo, no accounts, no signups.

**Counts**
- **A. ISP/carrier US, Canada, Europe: 48 rows** — 44 active (including closed-to-new and migrated addresses that still work), 15 migrated/defunct (12 migrated/migrating overlapping active + 3 defunct), 1 unverified current status (Viasat/WildBlue)
- **B. ISP/carrier Asia, Middle East, Africa, Latin America, Oceania: 58 rows** — 16 active, 13 migrated/defunct, 29 unverified
- **C. Regional webmail by country: 85 services, 60 countries**
- **D. Niche/other: 18; Education/government: 3; Transactional/API: 25; subtotal 46**
- **Total rows across all four sections: 237.** Overlap between ISP sections and the regional section is intentional — e.g. BT, Ziggo, KPN, Telstra, Xtra appear in both, because MuseAi-Mail needs them both as ISP accounts and as country defaults.
- **Unverified** means no official/current consumer mailbox was verified in search results; it is not proof none exists. Custom-domain “No” means no consumer custom-domain offer was found in the cited source. REST API access was not found for any consumer ISP mailbox; access is IMAP/POP3/webmail only.

**Key pattern for MuseAi-Mail:** ISP mail is mostly bundled with a subscription, closed to new signups, and migrating in waves to Yahoo (Comcast, Verizon, AT&T, Cox, Frontier, Sky, Rogers), AOL, Google (Telus), or paid successors (Virgin Media→Junara, TalkTalk→Everymail, Plusnet→Greenby, iiNet/TPG/Internode/Vocus→The Messaging Company, Spark Xtra paid since May 2024). Login is rarely plain password: expect Yahoo/AOL app passwords, AT&T Secure Mail Key, separate mail-program passwords (Deutsche Telekom, Vodafone DE, Swisscom, KPN, Telenet, Ziggo), OAuth where supported, and local-part-only usernames (Optimum, Shaw, Telenor Online). A generic IMAP+POP3+SMTP engine with per-provider presets, app-password guidance, and OAuth will cover almost all of it; transactional services are API/SMTP sending only, no IMAP inbox.

---

## A. ISP/Carrier — US, Canada, Europe (48)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method notes | Source URL |
|---|---|---|---|---|---|---|
| Comcast/Xfinity (@comcast.net) | Cable ISP mail, MIGRATING to Yahoo | Bundled | IMAP Yes, POP3 Yes; API No | No | Moved account-by-account to Yahoo through 2025-2026. Before: imap.comcast.net:993, Third Party Access Security on. After: Yahoo servers, possibly Yahoo app password | https://roostmail.app/imap-settings/comcast |
| Verizon (@verizon.net) | Carrier ISP mail, MIGRATED/closed to new | Was bundled; retired | IMAP Yes, POP3 Yes via AOL/Yahoo; API No | No | Sign in at mail.aol.com or verizon.yahoo.com. Data not migrated by 15 Dec 2017 deleted. App password may be required | https://www.verizon.com/support/residential/email |
| AT&T / SBCGlobal / BellSouth / Prodigy (@att.net, @sbcglobal.net, @bellsouth.net, @pacbell.net, @prodigy.net, @ameritech.net, @swbell.net) | ISP legacy mail, Yahoo-hosted | Bundled (legacy) | IMAP Yes (imap.mail.att.net:993); API No | No | Webmail via currently.com, Yahoo-hosted. Clients need OAuth or AT&T Secure Mail Key | https://blog.postmaster.yahooinc.com/post/787258042077118464/changes-to-att-mail-routing |
| Spectrum / Charter / Road Runner (@spectrum.net, @charter.net, @twc.com, @rr.com, @roadrunner.com, @brighthouse.com, @bresnan.net) | Cable ISP mail, active | Bundled | IMAP Yes; POP3 Unverified; API No | No | Servers vary by domain: mobile.charter.net, mail.brighthouse.com, mail.twc.com. Webmail spectrum.net/email | https://emails.help/spectrum-email/server-settings |
| Cox (@cox.net) | Cable ISP mail, MIGRATED to Yahoo | Was bundled; Cox no longer supports | IMAP Yes, POP3 Yes (Yahoo); API No | No | Transition completed early 2025. @cox.net via Yahoo Mail, Yahoo app password | https://www.cox.com/residential/support/coxnet-email-transitioning-to-yahoo.html |
| Optimum / Altice (@optimum.net, @optonline.net, legacy @suddenlink.net) | Cable ISP mail, active existing / CLOSED TO NEW since 4 May 2021 | Bundled | IMAP Yes, POP3 Yes (mail.optimum.net); API No | No | Username is Optimum ID/local part. Normal password | https://faq.optimum.net/node/7327 |
| Frontier (@frontier.com, @frontiernet.net) | ISP mail, MIGRATED to Yahoo | Was bundled; support to Yahoo 20 Mar 2024 | IMAP Yes, POP3 Yes (Yahoo); API No | No | Yahoo Mail webmail, Yahoo app password | https://inboxes.ai/frontier-email-app |
| CenturyLink / Lumen (@centurylink.net, @centurytel.net, @qwest.net, @embarqmail.com, @myctl.net) | ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | Normal password. Unused a year may be deleted. Brightspeed may retain same servers | https://www.centurylink.com/home/help/internet/email/how-to-set-up-your-email-server-settings-to-go-through-pop-and-smtp.html |
| Windstream / Kinetic (@windstream.net) | ISP mail, active existing / no new | Bundled | IMAP Yes, POP3 Yes; API No | No | webmail.windstream.net, normal password | https://inboxes.ai/windstream-email-app |
| EarthLink (@earthlink.net, @mindspring.com, @peoplepc.com) | ISP/mail service, active | Paid plan required | IMAP Yes, POP3 Yes; API No | No | webmail.earthlink.net, normal password | https://inboxes.ai/earthlink-mail-app |
| HughesNet (@hughes.net) | Satellite ISP mail, existing / new reportedly stopped | Bundled | IMAP Yes, POP3 Yes; API No | No | myhughesnet.com / My Email | https://my.hughesnet.com/support/faq/418/ |
| Viasat / WildBlue | Satellite ISP mail, Unverified | Was bundled; current Unverified | Unverified (imap.wildblue.net reported); API No | No | Legacy subscriber email existed; current offer unverified from official pages | https://eguide.field.viasat.com/configure-email-client-job-aid/?print=print |
| BT Mail (@btinternet.com, @btopenworld.com, @talk21.com) | ISP mail, active | Bundled or paid by tier | IMAP Yes, POP3 Yes; API No | No | Basic may be webmail-only; Standard/Premium support clients | https://www.bt.com/help/email/setting-up-email-on-your-mobile |
| Sky Yahoo Mail (@sky.com) | ISP mail on Yahoo, existing / new reportedly stopped | Bundled (legacy) | IMAP Yes, POP3 Yes; API No | No | sky.com/mysky/email. App-password rule conflicting in sources, Unverified | https://univik.com/email-settings/sky.html |
| Virgin Media (@virginmedia.com, @virgin.net, @ntlworld.com, @blueyonder.co.uk) | Cable ISP mail, MIGRATING to Junara / closed to new since 2022 | Was bundled; Junara paid after free period | IMAP Yes, POP3 Yes; API No | No | App password required. Must sign up with Junara, move, or lose mailbox | https://paulobrien.com/virgin-media-email-junara/ |
| TalkTalk (@talktalk.net) | ISP mail, active eligible | Bundled; former customers reportedly paid Everymail 2025 | IMAP Yes, POP3 Yes; API No | No | apps.talktalk.co.uk. Non-moved former accounts reportedly closed 31 Oct 2025, Unverified | https://help-centre.talktalk.co.uk/Email/Set_up_TalkTalk_email/Email_settings_to_access_TalkTalk_emails |
| Plusnet (username.plus.com, Force9/Free-Online) | ISP mail, MIGRATING/closing as Plusnet platform | Bundled (legacy); successor Unverified | IMAP Yes, POP3 Yes; API No | Yes (legacy hosted-domain) | Reportedly moving to Greenby, Plusnet service closing Jan 2027, Unverified | https://www.evermail.ai/guides/plusnet-email-closing |
| EE / Orange UK (@orange.net, @wanadoo.co.uk, @freeserve.co.uk, @fsmail.net) | Carrier/ISP mail, DEFUNCT | Was free/bundled; closed 31 May 2017 | No | No | Closed, not migrated; users directed to Gmail etc. | https://www.ispreview.co.uk/index.php/2017/02/orange-ee-scrap-free-uk-email-service-mobile-broadband-users.html |
| Vodafone UK | Carrier mail, DEFUNCT/closed | No current service | No | No | No longer provides email, old addresses not delivered | https://mailmigrata.com/helpdesk/provider-settings/vodafone-uk-email-closed |
| Orange France (@orange.fr, legacy @wanadoo.fr) | ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | messagerie.orange.fr, dedicated password for third-party software in some cases | https://assistance.orange.fr/ordinateurs-peripheriques/depanner/probleme-de-mail/probleme-pour-recevoir-un-message/outlook-2016-pc-configurer-un-compte-de-messagerie_227550-751570 |
| SFR (@sfr.fr, @neuf.fr, @cegetel.net, @club-internet.fr) | ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | webmail.sfr.fr | https://www.pifpafpouf.com/reglages-mail/sfr/ |
| Bouygues Telecom / Bbox (@bbox.fr) | ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | Webmail mail.bbox.fr/webmail.bbox.fr, exact domain Unverified | https://www.assistance.bouyguestelecom.fr/s/article/logiciel-messagerie-emails-bbox |
| Deutsche Telekom T-Online (@t-online.de, @magenta.de) | Carrier/ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | email.t-online.de. Separate Passwort für E-Mail-Programme required | https://bluemail.me/help/t-online-arcor-freenet-account/ |
| Vodafone DE (@vodafone.de, @vodafonemail.de, @arcor.de, @kabelmail.de, @unitybox.de) | Carrier/cable mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | mail.vodafone.de, separate E-Mail/IMAP password | https://bluemail.me/help/t-online-arcor-freenet-account/ |
| O2 DE (@o2online.de, @o2mail.de, Alice legacy) | Carrier mail, active legacy | Bundled (legacy) | IMAP Yes, POP3 Yes; API No | No | Separate mail password from Mein o2 | https://billionverify.com/blog/o2-mail-login |
| O2 UK (@o2.co.uk) | Carrier mail, DEFUNCT | Closed 2016 | No | No | Last mailboxes deleted 2016, mail bounces | https://bluemail.me/setup/o2-email-account-settings/ |
| Movistar / Telefónica (@movistar.es, @telefonica.net) | Carrier/ISP legacy mail, active | Bundled/legacy; new Unverified | IMAP Yes, POP3 Yes; API No | No | correo.movistar.es | https://comunidad.movistar.es/t5/Soporte-Correo/Correo-web/td-p/5159983 |
| TIM / Alice (@tim.it, @alice.it, @tin.it) | Carrier/ISP mail, active | Bundled; @alice.it closed to new | IMAP Yes, POP3 Yes; API No | No | mail.tim.it. Alice not linked to TIM line: POP/IMAP may work only on TIM connection | https://www.tim.it/assistenza/assistenza-tecnica/mail/configurazione/protocolli-posta |
| WindTre legacy / Libero (@libero.it, @inwind.it, @iol.it, @blu.it) | Legacy Wind domains on Libero (Italiaonline), not WindTre-operated | Free with paid upgrades reported | IMAP Yes, POP3 Yes; API No | No | 16-char app password if Password Sicura 2-step on | https://bluemail.me/help/italian-email-providers/ |
| KPN (@kpnmail.nl, @planet.nl, @hetnet.nl, @xs4all.nl, @telfort.nl) | ISP mail, active, MIGRATING to KPN Mail en Cloud | Bundled | IMAP Yes, POP3 Yes currently; API No | No | New addresses paused from 10 June 2026 during migration reported; new platform no POP3, separate IMAP password may be needed | https://ictwebsolution.nl/en/news/mail-server-settings-dutch-providers/ |
| Ziggo (@ziggo.nl, @home.nl, @casema.nl, @upcmail.nl, @chello.nl) | Cable ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | mail.ziggo.nl, separate email password in Mijn Ziggo | https://www.ziggo.nl/klantenservice/e-mail/serverinstellingen |
| Telenet (@telenet.be) | Cable ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | webmail.telenet.be, per-mailbox password in MyTelenet | https://www2.telenet.be/residential/nl/klantenservice/internet/e-mail/e-mail-instellen.html |
| Proximus (@proximus.be, @skynet.be, @belgacom.net) | ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | proximus.be/webmail | https://smtpedia.com/proximus-be-email-settings-pop3-imap-smtp/ |
| Swisscom Bluewin (@bluewin.ch, @bluemail.ch) | Carrier/ISP mail, active | Bundled/paid tiers | IMAP Yes, POP3 reported; API No (EAS/CalDAV/CardDAV on tiers) | No | Separate email password from Swisscom login | https://www.swisscom.ch/en/residential/help/e-mail/setup.html |
| Sunrise (@sunrise.ch, UPC/Hispeed legacy) | ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | mip.sunrise.ch; IMAP access may need enabling in webmail | https://smtpedia.com/sunrise-ch-email-settings-imap-pop-smtp/ |
| A1 Austria (@a1.net, @aon.at) | Carrier/ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | mail.a1.net | https://univik.com/email-settings/a1.html |
| Magenta Telekom Austria (@chello.at, @inode.at, @mymagenta.at) | Cable/ISP mail, active/legacy UPC | Bundled | IMAP Yes, POP3 Yes; API No | Unverified | webmail.mymagenta.at | https://billionverify.com/blog/magenta-chello-mail-login |
| Telia Sweden (@telia.com) | Carrier/ISP mail, active | Subscription or paid Webmail add-on reported | IMAP Yes, POP3 Yes; API No | No | webmail.telia.com | https://www.telia.se/en/business/support |
| Elisa (@elisa.fi, @saunalahti.fi) | Carrier/ISP mail, active | Paid separate service reported | IMAP Yes, POP3 Yes; API No | No | webmail.elisa.fi | https://univik.com/email-settings/elisa.html |
| Telenor Online e-post (@online.no, @frisurf.no) | Carrier/ISP mail, active eligible/existing | Bundled (legacy) / paid since 2023 in regional source | IMAP Yes; POP3 Unverified; API No | No | Enable third-party access in Mine Sider; username is local part, max 8 chars; separate e-post password | https://smtpedia.com/telenor-no-email-settings-pop3-imap-smtp/ |
| Shaw / Rogers (@shaw.ca) | Cable ISP mail, existing / no new since 26 Feb 2026 reported | Bundled | IMAP Yes, POP3 Yes; API No | No | webmail.shaw.ca must be Classic mode before IMAP/POP; username local part only | https://www.rogers.com/support/internet/shaw-email-service-details-and-settings |
| Rogers Yahoo Mail (@rogers.com) | Cable ISP mail on Yahoo, existing / CLOSED TO NEW since 3 Apr 2024 | Bundled (legacy) | IMAP Yes, POP3 Yes; API No | No | App password generation ended; need built-in Rogers Yahoo OAuth sign-in; normal password fails over IMAP | https://univik.com/email-settings/rogers.html |
| Bell Canada / Sympatico (@bell.net, @sympatico.ca, @bellaliant.net) | Carrier/ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | Full address username. Client access restricted to 13 listed countries per Bell | https://support.bell.ca/internet/email/how-to-use-bell-mail |
| Telus (@telus.net, @telusplanet.net) | Carrier/ISP mail, MIGRATED to Google | Bundled (legacy) | IMAP Yes (imap.gmail.com), POP3 Yes; API No | No | Moved to Google Workspace ~2020-2022; email.telus.net; Google sign-in / app password | https://univik.com/email-settings/telus.html |
| Videotron (@videotron.ca) | Cable ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | Full address, normal password; IMAP kept 365 days per Videotron | https://www.videotron.com/en/support/internet/email/pop-imap |
| Cogeco (@cogeco.ca, @cgocable.ca) | Cable ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | Full address; host must match region/domain | https://help.cogeco.ca/article/how-do-i-set-up-my-cogeco-email-1548 |
| SaskTel (@sasktel.net) | Provincial carrier/ISP mail, active | Bundled | IMAP Yes, POP3 Yes; API No | No | Full address, normal password | https://univik.com/email-settings/sasktel.html |
| Bell MTS (@mymts.net, alias @mtsmail.ca) | Carrier/ISP mail Manitoba, active | Bundled | IMAP Yes, POP3 Yes; API No | No | mtsmail.ca; sign in with full @mymts.net only; CalDAV/CardDAV documented | https://support.bell.ca/internet/email/mts_internet_activating_and_using_mts_mail_account |

---

## B. ISP/Carrier — Asia, Middle East, Africa, Latin America, Oceania (58)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login method notes | Source URL |
|---|---|---|---|---|---|---|
| Telstra BigPond (AU) | ISP mail @bigpond.com/@telstra.com | Bundled/Unverified new | Yes | No | Full address + password/app password, imap.telstra.com | https://www.telstra.com.au/content/dam/tcom/personal/help/pdf-b/31684TEL-Outlook.com-Live-Installation-Flyer.pdf |
| Optus OptusNet (AU) | ISP mail @optusnet.com.au | Bundled/Unverified new | Yes | No | mail.optusnet.com.au:993 | https://www.optus.com.au/support/answer/using_an_email_application_with_optusnet_email_1434 |
| iiNet (AU) | ISP mail @iinet.net.au | Paid after migration | Yes | No | MIGRATED 2023 to The Messaging Company, opt-in only, app-specific password | https://univik.com/email-settings/iinet.html |
| TPG (AU) | ISP mail @tpg.com.au | Paid after migration | Yes | No | MIGRATED 2023 to The Messaging Company | https://mobilecomputergeeks.com.au/the-messaging-company-iinet-tpg-email/ |
| Spark NZ Xtra Mail | ISP mail @xtra.co.nz | Paid since May 2024 | Yes | No | Opt-ins only, non-opt-ins closed May 2024; Yahoo→SMX 2017 | https://www.spark.co.nz/help/get-more/xtra/cant-access-xtra-mail.html |
| Jio (IN) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | Only employee @jio.com verified | https://aeroleads.com/company/jio-email-format?id= |
| Airtel (IN) | Former broadband mail @airtelmail.in | Formerly bundled, then paid | Unverified | No | DEFUNCT: Google-hosted discontinued Jan/Feb 2013 | https://broadband.forum/threads/microsoft-outlook-updates.64536/page-43 |
| BSNL (IN) | Broadband/DataMail linguistic mail | Historically free/bundled; current Unverified | Unverified | No | Historical DataMail app in 8 Indian languages | https://www.gadgets360.com/internet/news/bsnl-datamail-partner-to-offer-free-email-addresses-in-8-indian-languages-1640646 |
| MTN (ZA/Africa) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | @mtn.co.za corporate/SMS gateway, not verified inbox | https://mailtester.com/blog/real-time-email-validation-african-mobile-number-domains/ |
| Vodacom (ZA) | Carrier mail, Vodamail | Free 3GB bundled; paid 5GB | Unverified | No | Registered Vodacom customer required | https://www.vodacom.co.za/vodacom/terms/email-acceptable-user-policy |
| Safaricom (KE) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | Support addresses only | https://www.safaricom.co.ke/media-center-landing/contact-us-media |
| Etisalat/e& (AE) | ISP mail @etisalat.ae/@emirates.net.ae/@eim.ae | Bundled/Unverified | Yes | No | Legacy active, exmail.emirates.net.ae | https://mailmigrata.com/helpdesk/provider-settings/set-up-your-etisalat-email |
| STC (SA) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | No consumer mailbox verified | https://mailtester.com/blog/best-email-verification-service-middle-east-mailbox-providers/ |
| Ooredoo (QA/group) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | App/support email only | https://play.google.com/store/apps/details?id=qa.ooredoo.android&hl=en |
| Turkcell YaaniMail (TR) | Free webmail @yaani.com | Free | Yes | No | DEFUNCT: closed 31 Oct 2026 per source; IMAP had to be enabled | https://blog.metunic.com.tr/en/2026/09/04/yaanimail-is-closing-how-to-move-your-emails-safely/ |
| Türk Telekom TTmail (TR) | ISP mail | Formerly bundled | No | No | DEFUNCT: shutdown Jun 2022 | https://en.wikipedia.org/wiki/Telco_consumer_email |
| Rostelecom (RU) | ISP; consumer mail Unverified | Unverified | Unverified | Unverified | Corporate @rt.ru only | https://ipinfo.io/AS12389/213.158.0.0/20 |
| MTS RU | Historical MTS Mail/Hotmail | Historically free; current Unverified | Unverified | No | Historical Microsoft/Hotmail partnership | https://news.microsoft.com/ru-ru/novy-e-vozmozhnosti-pochty-hotmail-i-servisov-windows/ |
| Beeline (RU) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | Mail.ru SMS partnership only | https://expert.com.ua/en/61923-mail-ru-%d0%b7%d0%b0%d0%bf%d1%83%d1%81%d0%ba%d0%b0%d0%b5%d1%82-sms-%d1%81%d0%b5%d1%80%d0%b2%d0%b8%d1%81%d1%8b-%d1%81-%d0%ba%d1%80%d1%83%d0%bf%d0%bd%d1%8b%d0%bc%d0%b8-%d0%be%d0%bf%d0%b5%d1%80%d0%b0.html |
| MegaFon (RU) | Historical carrier mail number@megafon.mobi | Free light/paid full historically | Unverified | No | Historical USSD/SMS activation | https://mdlr.ru/en/megafon/pochta.html |
| China Telecom 189 Mail | Carrier mail phone@189.cn | Free/bundled | Yes | No | Enable IMAP/SMTP in webmail, imap.189.cn | https://univik.com/email-settings/189.html |
| China Mobile 139 Mail | Carrier mail phone@139.com | Free/bundled | Yes | No | Enable IMAP, set client password, imap.139.com | https://www.laifa.xin/en/youxiang/110-yidong-139youxiang-china-mobile-personal-email |
| China Unicom Wo Mail | Carrier mail phone@wo.cn / 186 | Free reported; current Unverified | Unverified | No | Activation required reported; conflicting discontinuation note | https://www.guan-guang.com/index.php?option=com_content&view=article&id=136375:china-mobile-139-mail-activated-by-default-on-new-sim-cards&catid=116&lang=en&Itemid=1350 |
| NTT Docomo Mail (JP) | Carrier mail @docomo.ne.jp | Bundled; paid portability after leaving | Yes | No | d ACCOUNT / IMAP-only password, imap.spmode.ne.jp | https://univik.com/email-settings/docomo.html |
| SoftBank Mail (JP) | Carrier mail @softbank.ne.jp/@i.softbank.jp | Bundled; paid portability | Yes | No | @i.softbank.jp IMAP imap.softbank.jp | https://tohitsu.co.jp/tools/mail-settings/ |
| KDDI au Mail (JP) | Carrier mail @au.com/@ezweb.ne.jp | Bundled; paid portability | Yes | No | au ID mail settings show server/password | https://smtpedia.com/ezweb-email-settings-pop3-imap-and-smtp/ |
| Rakuten Mobile Raku Mail (JP) | Carrier mail @rakumail.jp | Bundled; paid portability ¥330/mo | Yes | No | Rakuten Link while subscribed; IMAP mail.rakumail.jp for portability | https://tohitsu.co.jp/tools/mail-settings/ |
| SK Telecom (KR) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | Corporate/role domains only | https://mailtester.com/blog/korean-mobile-carrier-emails-skt-kt-lg-u-plus-deliverability/ |
| KT (KR) | Carrier/ISP; consumer mail Unverified | Unverified | Unverified | Unverified | No consumer mailbox verified | https://mailtester.com/blog/korean-mobile-carrier-emails-skt-kt-lg-u-plus-deliverability/ |
| LG U+ (KR) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | No consumer mailbox verified | https://mailtester.com/blog/korean-mobile-carrier-emails-skt-kt-lg-u-plus-deliverability/ |
| Globe (PH) | Historical push-email UNLIMAIL | Historically paid/bundled; current Unverified | Unverified | No | Aggregated Gmail/Yahoo/IMAP, no Globe mailbox | https://shareprices.com/rns/emoze-and-globe-telecom-partnership-10lmpjf6y20goyn/ |
| Smart (PH) | Historical GoMail push email | Historically paid; current Unverified | Unverified | No | 2010 Synchronica push service | https://www.pressabout.com/smart-communications-live-synchronica-based-96169/ |
| PLDT (PH) | ISP; consumer mail Unverified | Unverified | Unverified | Unverified | MyHome login uses registered email, not PLDT mailbox | https://pldtemaillogin.com/ |
| Singtel SingNet (SG) | ISP mail @singnet.com.sg | Bundled/Unverified new | Yes | No | imap.singnet.com.sg:993 SSL | https://univik.com/email-settings/singnet.html |
| StarHub i.Mail (SG) | Former ISP mail @starhub.net.sg | Formerly bundled | No | No | DEFUNCT: ceased 31 Mar 2014 | https://forums.hardwarezone.com.sg/threads/need-advice-on-starhub-imail-service.4648348/ |
| M1 (SG) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | number@m1.com.sg SMS gateway only | https://when2work.com/help/mgr/h-textmessages/ |
| Maxis (MY) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | Maxis ID is external email | https://www.maxis.com.my/en/faq/manage-account/my-account/personal-details-and-account-information/ |
| CelcomDigi (MY) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | No consumer mailbox verified | https://www.businesstoday.com.my/2026/03/06/celcomdigi-begins-phasing-out-celcom-life-mydigi-apps-ahead-of-april-shutdown/ |
| Telkomsel (ID) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | Support/company addresses only | https://Www.telkomsel.com/en/support/waspada-penipuan |
| Indosat (ID) | ISP/carrier mail claim @indosat.net.id | Unverified | Unverified | No | Third-party claim only | https://emailverifierapi.com/verify-company-emails/indosat/ |
| Viettel Mail System (VN) | Enterprise mail system | Paid license | Unverified | Unverified | Enterprise/government, not consumer bundled | https://solutions.viettel.vn/en/en/vi/cong-nghe-thong-tin/viettel-mail-system.html |
| True (TH) | Former ISP mail @truemail.co.th | Formerly bundled | No | No | DEFUNCT: shutdown Dec 2024 | https://en.wikipedia.org/wiki/Telco_consumer_email |
| AIS (TH) | Carrier; consumer mail Unverified | Unverified | Unverified | Unverified | myAIS login only | https://apps.apple.com/us/app/myais/id399758084 |
| Claro Latam (CO example) | ISP mail @claro.net.co/@cable.net.co | Bundled/Unverified | Unverified | No | Full user@domain login documented by Claro Colombia | https://www.claro.com.co/personas/faqs/?procid=687feabbbc8da41dad256f72&sccat=687feaa5c195944438660831&stepId=687ff8bfc195942db8d3edc8 |
| Vivo (BR) | Carrier/ISP; consumer mail Unverified | Unverified | Unverified | Unverified | No Vivo mailbox verified; Terra separate | https://vivo.com.br/para-empresas/produtos-e-servicos/servicos-essenciais/movel/cliente-oi-empresa-vem-pra-vivo |
| TIM Brazil | E-Mails aggregator | Traffic-paid historically; current Unverified | Yes, for third-party accounts | No | Accesses up to 5 POP3/IMAP accounts; TIM mailbox Unverified | https://www.tim.com.br/ajuda/perguntas-frequentes/facilidades |
| Oi (BR) | ISP mail @oi.com.br listed | Unverified | Unverified | No | Current offer/login Unverified | https://giggal.ai/free-email-providers |
| Telcel iTelcel (MX) | Carrier mail claim | Historically free; current Unverified | Unverified | No | Via Mi Telcel per 2023 source | https://holahorro.mx/companias/telcel/mi-telcel/ |
| Telmex Infinitum/Prodigy Mail (MX) | ISP mail @infinitummail.com/@prodigy.net.mx | Bundled | Yes | Yes, nombre.mitmx.net subdomain | imap.infinitummail.com:993, full address | https://downloads.telmex.com/pdf/ConfiguraciondeCorreoGenerico.pdf |
| Entel (CL/PE) | Historical ISP mail @entelchile.net | Historically bundled; current Unverified | Unverified | No | Historical example only | https://www.icarito.cl/2009/12/70-7139-9-servicios-que-nos-ofrece-internet.shtml/ |
| Movistar Latam (AR example) | Former ISP mail @speedy.com.ar | Formerly bundled | No | No | DEFUNCT in Argentina 1 Jul 2021; Spain separate | https://en.wikipedia.org/wiki/Telco_consumer_email |
| Personal/Telecom Argentina | ISP mail secondary service | Bundled or charged; current Unverified | No, POP3 documented | Unverified | Webmail/POP3 in terms; Fibertel closure affects domains | https://www.personal.com.ar/content/dam/teco-cms-ecosystem/pdfs/tyc/solicitud-de-servicios/Solicitud-de-Servicios-de-Acceso-a-Internet.pdf |
| Fibertel (AR) | ISP mail @fibertel.com.ar | Formerly bundled | Yes historically | No | DEFUNCT: discontinued 1 Oct 2026 per source | https://en.wikipedia.org/wiki/Telco_consumer_email |
| Internode (AU) — added | ISP mail @internode.net.au | Paid after migration | Yes | No | MIGRATED 2023 to The Messaging Company | https://www.internode.on.net/nodesupport/faq/internode_email_messaging_company |
| Vodafone NZ — added | Former ISP mail @vodafone.co.nz/@ihug.co.nz | Formerly bundled | No | No | DEFUNCT: shutdown Nov 2017 | https://en.wikipedia.org/wiki/Telco_consumer_email |
| Terra Mail (BR) — added | Webmail/ISP mail @terra.com.br | Paid; free deactivated 2024 | Yes | No | imap.terra.com.br:993 | https://bluemail.me/setup/terra-com-br-email-account-settings/ |
| Telekom Malaysia — added | Former ISP mail @streamyx.com/@tm.net.my/@unifi.my | Formerly bundled | No | No | DEFUNCT: shutdown Dec 2013 | https://en.wikipedia.org/wiki/Telco_consumer_email |
| Vocus/iPrimus (AU) — added | ISP mail @iprimus.com.au/@dodo.com.au | Paid/Unverified after transfer | Unverified | No | MIGRATED 2026 to The Messaging Company per source | https://en.wikipedia.org/wiki/Telco_consumer_email |

---

## C. Regional Webmail by Country — 60 countries, 85 services

| Country | Name | Type | Free/Paid | IMAP/API | Custom domain | Login notes | Source URL |
|---|---|---|---|---|---|---|---|
| Germany | GMX | Portal webmail | Free, paid tiers | Yes | No | Email+password; enable IMAP | https://giggal.ai/blog/gmx-mail |
| Germany | WEB.DE | Portal webmail | Free, paid tiers | Yes | No | Email+password; enable IMAP | https://billionverify.com/blog/email-adresse-erstellen |
| Germany | freenet Mail | Portal webmail | Free, paid tiers | Yes | No | Turn on client access | https://play.google.com/store/apps/details?id=de.freenet.mail |
| France | Orange Mail | ISP webmail | Bundled | Yes | No | Dedicated password for third-party IMAP/POP/SMTP | https://bluemail.me/help/french-email-providers/ |
| France | Laposte.net | Postal portal webmail | Free | Yes | No | Email+password | https://bluemail.me/help/french-email-providers/ |
| Russia | Mail.ru | Portal webmail | Free | Yes | No | VK ecosystem account | https://itechcontent.com/code/top-email-services-where-to-set-up-an-email-account-if-gmail-leaves-russia/ |
| Russia | Yandex Mail | Portal webmail | Free, paid/corporate | Yes | Yes, Yandex 360 | Yandex account | https://yandex.com/legal/mail_termsofuse/en |
| Russia | Rambler Mail | Portal webmail | Free | No (not verified) | No | Phone verification may be offered | https://itechcontent.com/code/top-email-services-where-to-set-up-an-email-account-if-gmail-leaves-russia/ |
| Ukraine | Ukr.net | Portal webmail | Free | Yes | No | Email+password | https://www.mailpick.info/ |
| Poland | WP Poczta | Portal webmail | Free | Yes | No | Email+password | https://www.mailpick.info/ |
| Poland | Onet Poczta | Portal webmail | Free | Yes | No | Email+password | https://www.mailpick.info/ |
| Poland | Interia Poczta | Portal webmail | Free | Yes | No | Email+password | https://www.mailpick.info/ |
| Czech Republic | Seznam Email | Portal webmail | Free; Profi paid | Yes | Yes, paid Profi | Phone SMS verification; IMAP/SMTP switches separate | https://o-seznam.cz/napoveda/ucet/en/registration/account-new-mailbox/ |
| Slovakia | Azet Pošta | Portal webmail | Free | Yes | No | Email+password | https://www.mailpick.info/ |
| Hungary | Freemail.hu | Portal webmail | Free | Yes | No | Email+password | https://www.mailpick.info/ |
| Bulgaria | ABV.bg | Portal webmail | Free | No, POP3 only | No | Full address+password | https://univik.com/email-settings/abv.html |
| Bulgaria | Mail.bg | Portal/domain mail | Free | Yes | Yes | IMAP/POP3/SMTP after activation | https://mobilestalk.net/software/mail-bg/ |
| Romania | Digi / RDS Mail | ISP webmail | Bundled | Yes | No | ISP credentials | https://mailmigrata.com/helpdesk/provider-settings/set-up-your-digi-romania-email |
| Italy | Libero Mail | Portal webmail | Free | Yes | No | Email+password | https://ferrowl.com/guides/ |
| Italy | Virgilio Mail | Portal webmail | Free | Yes | No | Email+password | https://ferrowl.com/guides/ |
| Portugal | SAPO Mail | Portal/ISP webmail | Free; Premium for client access | Yes, Premium only | No | SAPO account | https://ferrowl.com/guides/ |
| Spain | Movistar / Telefónica Mail | ISP webmail | Bundled | Yes | No | @movistar.es/@telefonica.net | https://en.todoandroid.es/set-up-movistar-mail/ |
| Spain | Terra.es | Portal webmail | DEFUNCT | No | No | Legacy only | https://smtpedia.com/email-providers-list/ |
| Netherlands | Ziggo Mail | ISP webmail | Bundled | Yes | No | Legacy home.nl/chello.nl work | https://smtpedia.com/old-email-domains/ |
| Netherlands | KPN Mail | ISP webmail | Bundled | Yes | No | Legacy planet.nl work | https://smtpedia.com/old-email-domains/ |
| Belgium | Telenet Mail | ISP webmail | Bundled | Yes | No | pandora.be legacy works | https://smtpedia.com/old-email-domains/ |
| Belgium | Proximus / Skynet Mail | ISP webmail | Bundled | Yes | No | skynet.be/belgacom.net legacy works | https://smtpedia.com/old-email-domains/ |
| Sweden | Telia Mail | ISP webmail | Bundled | Yes | No | IMAP mailin.telia.com | https://www.telia.se/en/business/support |
| Norway | Telenor Online e-post | ISP webmail | Paid since 2023 | Yes | No | Local part + Online password; enable third-party apps | https://univik.com/email-settings/telenor.html |
| Denmark | YouSee Mail / mail.dk | ISP webmail | Bundled/legacy | Yes | No | Password from Mit YouSee | https://univik.com/email-settings/yousee.html |
| Finland | Elisa / Saunalahti Mail | ISP webmail | Bundled | No (not verified) | No | Open signup not verified | https://findmymail.lexlabtools.com/providers |
| Iceland | Síminn / Simnet Mail | ISP webmail | Bundled | No (not verified) | No | Open signup not verified | https://findmymail.lexlabtools.com/providers |
| United Kingdom | BT Mail | ISP webmail | Bundled; Premium paid after leaving | Yes Premium/Standard; Basic web-only | No | Premium £7.50/mo in cited source | https://community.bt.com/t5/forums/forumtopicprintpage/board-id/Email/message-id/107240/print-single-message/true/page/1 |
| United Kingdom | Sky Mail | ISP webmail, Yahoo-operated | Bundled; keep free if used regularly | Yes | No | Sky/Yahoo sign-in | https://anymailmcp.com/providers |
| Ireland | Eir / eircom.net Mail | ISP webmail | Bundled/legacy | No (not verified) | No | ISP account | https://giggal.ai/free-email-providers |
| Canada | Rogers / Shaw Mail | ISP webmail | Bundled | Yes | No | Shaw webmail username+password | https://www.rogers.com/support/internet/shaw-email/about-shaw-webmail |
| Canada | Bell / Sympatico Mail | ISP webmail | Bundled | Yes | No | bell.net/sympatico.ca | https://anymailmcp.com/providers |
| Australia | Telstra Mail / BigPond | ISP webmail | Bundled/legacy | Yes | No | Existing BigPond supported | https://www.telstra.com.au/support/email/faq |
| New Zealand | Xtra Mail (Spark) | ISP webmail | Paid/bundled via MySpark | Yes | No | MySpark sign-up | https://www.spark.co.nz/help/get-more/xtra/xtra-mail-setup |
| Croatia | Net.hr Freemail | Portal webmail | Free | No (not verified) | No | Registration+password | https://www.adobochef.com/an-overview-of-net-hr-freemail/ |
| Serbia | EUnet Serbia Mail | ISP webmail | Bundled/legacy | No (not verified) | No | eunet.rs | https://www.speakfam.com/supported-email-providers/ |
| Greece | Freemail.gr | Portal webmail | Free | No (not verified) | No | Email+password | https://smtpedia.com/email-providers-list/ |
| Greece | Mailbox.gr | Portal webmail | Free | No (not verified) | No | Email+password | https://smtpedia.com/email-providers-list/ |
| Turkey | Mynet Mail | Portal webmail | Free | No (not verified) | No | Largest Turkish portal webmail per source | https://smtpedia.com/email-providers-list/ |
| Israel | Walla Mail | Portal webmail | Free | Yes, off by default | No | Turn IMAP on in account | https://univik.com/email-settings/walla.html |
| Egypt | TEData / WE Mail | ISP webmail | Bundled/legacy | No (not verified) | No | tedata.net.eg | https://www.speakfam.com/supported-email-providers/ |
| South Africa | Webmail.co.za | Independent webmail | Free | No (not verified) | No | Email+password | https://smtpedia.com/email-providers-list/ |
| South Africa | MWEB Mail | ISP webmail | Bundled | No (not verified) | No | mweb.co.za | https://smtpedia.com/email-providers-list/ |
| Nigeria | MTN Nigeria Mail | Telecom/ISP mail | Bundled; open signup not verified | No (not verified) | No | MTNonline.com listed | https://smtpedia.com/email-providers-list/ |
| Kenya | Wananchi / Zuku Mail | ISP webmail | Bundled | No (not verified) | No | wananchi.com | https://smtpedia.com/email-providers-list/ |
| India | Rediffmail | Portal webmail | Free | Yes | No | Email+password | https://www.mailpick.info/ |
| China | QQ Mail | Portal webmail | Free | Yes | No, Tencent Exmail separate | IMAP needs 16-char authorization code, not QQ password | https://plugin.dshx.dev/en/item/charonpi/dsh-mail/ |
| China | NetEase 163 Mail | Portal webmail | Free | Yes | No | IMAP authorization code; phone verification may be required | https://peep.moe/providers.html |
| China | NetEase 126 Mail | Portal webmail | Free | Yes | No | IMAP authorization code | https://peep.moe/providers.html |
| China | Sina Mail | Portal webmail | Free | Yes | No | Enable POP/IMAP/SMTP, authorization code | https://plugin.dshx.dev/en/item/charonpi/dsh-mail/ |
| China | Sohu Mail | Portal webmail | Free | Yes | No | Enable IMAP/SMTP | https://publications.lexmark.com/publications/lexmark_hardware/CX431_MC3426/UG/html/en/configuring-smtp-server-for-e-mail-topic.html |
| Japan | Yahoo! JAPAN Mail | Portal webmail | Free | Yes, after allowing access | No | Yahoo! JAPAN ID | https://ferrowl.com/guides/ |
| South Korea | Naver Mail | Portal webmail | Free | Yes | No | Turn on IMAP/SMTP, app password if 2-step | https://ferrowl.com/guides/ |
| South Korea | Daum Mail / Hanmail | Portal webmail | Free | Yes | No | Kakao account; app password, 2-step required for IMAP since Jan 2025 | https://ferrowl.com/guides/ |
| South Korea | Kakao Mail | Messenger-linked webmail | Free | No (not verified) | No | Kakao/KakaoTalk account | https://isbusinessemail.com/blog/top-100-free-email-providers |
| Taiwan | HiNet / hiMail (Chunghwa) | ISP webmail | Bundled | No (not verified) | No | hinet.net | https://www.facebook520.com/article/7883.html |
| Hong Kong | Netvigator Mail (HKT) | ISP webmail | Bundled | No (not verified) | No | netvigator.com | https://www.facebook520.com/article/7883.html |
| Vietnam | FPT Mail | ISP webmail | Bundled | Yes | No | Username excluding @fpt.vn for client | https://fpt.vn/en/personal/support/information-support/faqs/email |
| Thailand | TrueMail | ISP/portal, legacy | Bundled/legacy; signup not verified | No (not verified) | No | True account | https://emaildiscussions.com/printthread.php?s=8665561e9f04ec63fa55b85c3a37adcc&t=79442 |
| Indonesia | Telkom UMail | ISP webmail | Bundled | No (not verified) | No | Telkom account | https://findmymail.lexlabtools.com/providers |
| Philippines | PLDT Mail | ISP mail, legacy | Legacy; current not verified | No (not verified) | No | PLDT account | https://krillion.wiki/questions/name-an-email-service |
| Brazil | BOL Mail | Portal webmail | Free | Yes | No | UOL group | https://www.mailpick.info/ |
| Brazil | UOL Mail | Portal webmail | Paid/premium | Yes | Yes per source | Email+password | https://www.mailpick.info/ |
| Brazil | Terra Mail (Brazil) | Portal webmail | Paid/free not verified | Yes | No | Email+password | https://www.mailpick.info/ |
| Brazil | iG Mail | Portal webmail | Free/legacy | No (not verified) | No | ig.com.br | https://isbusinessemail.com/blog/top-100-free-email-providers |
| Argentina | Fibertel Mail | ISP webmail, legacy | Bundled/legacy; no new | Yes | No | Full @fibertel.com.ar + original credentials | https://smtpedia.com/fiber-tel-com-ar-email-settings-pop3-imap-smtp/ |
| Mexico | Prodigy / Telmex Infinitum Mail | ISP webmail | Bundled/at risk | Yes | No | prodigy.net.mx moved to Infinitum Mail | https://anymailmcp.com/providers |
| Chile | VTR Mail | ISP webmail | Bundled | No, POP3 documented | No | pop3.vtr.net/smtp.vtr.net | https://mundowin.com/en/How-to-configure-VTR-email-on-a-cell-phone/ |
| Colombia | ETB Mail | ISP webmail | Bundled/legacy | No (not verified) | No | etb.net.co | https://www.speakfam.com/supported-email-providers/ |
| Peru | Speedy.com.pe Mail | ISP webmail, legacy | Bundled/legacy; signup not verified | No (not verified) | No | speedy.com.pe | https://www.speakfam.com/supported-email-providers/ |
| Pakistan | PTCL Mail | ISP mail | Bundled/legacy; signup not verified | No (not verified) | No | PTCL account | https://findmymail.lexlabtools.com/providers |
| Bangladesh | Bangladesh Online (BOL) Mail | ISP mail | Bundled/legacy | No (not verified) | No | ISP account | https://findmymail.lexlabtools.com/providers |
| Sri Lanka | SLTNet Mail | ISP mail | Bundled/legacy | No (not verified) | No | Sri Lanka Telecom | https://findmymail.lexlabtools.com/providers |
| United Arab Emirates | Etisalat / Emirates.net.ae Mail | ISP webmail, legacy | Bundled/legacy | No (not verified) | No | Legacy webmail | https://smtpedia.com/email-providers-list/ |
| Saudi Arabia | STC Mail | Telecom mail | Bundled; signup not verified | No (not verified) | No | STC.com.sa listed | https://smtpedia.com/email-providers-list/ |
| Latvia | Inbox.lv | Portal webmail | Free | No (not verified) | No | Baltic shared domain | https://isbusinessemail.com/blog/free-email-providers |
| Lithuania | Inbox.lt | Portal webmail | Free | No (not verified) | No | Baltic shared domain | https://isbusinessemail.com/blog/free-email-providers |
| Estonia | Mail.ee | Portal webmail | Free | No (not verified) | No | Baltic shared domain | https://isbusinessemail.com/blog/free-email-providers |
| Kazakhstan | Mail.kz | Portal/ISP, legacy | Legacy; signup not verified | No (not verified) | No | mail.kz CIS domains | https://www.speakfam.com/supported-email-providers/ |
| Belarus | Tut.by Mail | Portal, legacy | Legacy; signup not verified | No (not verified) | No | tut.by CIS domains | https://www.speakfam.com/supported-email-providers/ |

Iran and Iraq omitted: no current mainstream local consumer webmail verified with a usable source; including them would be guessing. Several ISP/legacy regional rows are “addresses exist/bundled” not “anyone can sign up free today,” especially Nigeria, Saudi Arabia, Pakistan, Bangladesh, Sri Lanka, Thailand, Philippines, Peru, Kazakhstan, Belarus.

---

## D1. Niche/Other (18)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login notes | Source URL |
|---|---|---|---|---|---|---|
| HEY / Hey.com | Email service, own apps | Paid, trial | No IMAP/POP for other accounts | Yes, HEY for Domains | HEY account | https://www.hey.com/pricing/ |
| Superhuman | Premium email client, not host | Paid | No generic IMAP; Gmail/Workspace + Outlook/M365 | Yes via connected Google/Microsoft only | Google/Microsoft OAuth | https://help.superhuman.com/hc/en-us/articles/46005733349517-Pricing-Plans |
| Shortwave | AI client on Gmail | Free + Paid | No generic IMAP; Gmail/Workspace only | Yes via Workspace only | Gmail sign-in | https://www.shortwave.com/docs/migrations/migrating-from-superhuman/ |
| Missive | Collaborative client/shared inbox, not host | Paid/trial | Yes IMAP; Gmail, M365; API higher plans | Yes via connected accounts | Missive account + connected accounts; SSO higher | https://missiveapp.com/compare/missive-vs-gmelius-alternative |
| Front | Shared inbox/helpdesk platform | Paid, trial | API Yes; generic IMAP Unverified | Yes via connected support addresses | Front workspace; SSO/SCIM higher | https://front.com/pricing |
| Help Scout | Helpdesk/shared inbox | Free + Paid | API/integrations Yes; not IMAP client | Yes support inboxes | Help Scout account; SSO/SAML Pro | https://www.helpscout.com/pricing/ |
| Zendesk | Helpdesk platform | Paid, trial | API Yes; not IMAP client | Yes support addresses | Agent/admin account; SSO higher | https://www.zendesk.com/pricing/?utm_source=google&utm_medium=Search-Paid&utm_network=g&utm_campaign=SE_AW_AM_US_EN_N_Sup_NB_Core_Zeta_All_H&matchtype=b&utm_term=help desk software&utm_content=654038761572&theme=Support_Helpdesk_Software&gad_source=1&gad_campaignid=17634420133&gbraid=0AAAAADn4z6ix7soagTTzF44xT9ACNYDrJ&gclid=_removed_ |
| Freshdesk | Helpdesk/ticketing | Free Program + Paid | API/integrations Yes; not IMAP client | Yes support portal/email | Freshworks account; SSO by plan | https://www.freshworks.com/freshdesk/helpdesk-system/ |
| Intercom | Helpdesk/shared inbox; company rebranded Fin | Paid, trial | API Yes; not IMAP client | Yes support/help-center | Intercom/Fin workspace; SSO Expert | https://www.mobilefirsthq.com/insights/fin-intercom-pricing.html |
| Zoho Desk | Helpdesk/ticketing | Free + Paid | API/integrations Yes; not IMAP client | Yes from Express reported | Zoho account; SSO by plan | https://www.zoho.com/desk/pricing.html |
| Gmailify | Gmail feature, being removed/defunct for new use | Free while available | No; Gmailify/POP fetching removal reported Jan 2027 | No hosting | Google + linked third-party account | https://support.google.com/mail/answer/17101213 |
| Outlook connected accounts | Former Outlook.com feature, DEFUNCT/removed | Formerly included; now unavailable | No | No | Formerly Microsoft + third-party account | https://help.svc.cloud.microsoft/f1/article/a99a1f0b-700d-4b3b-8f9a-28d463ff07f2?app=sdxWeb&authdataboundary=us&authtype=unknown&isentrypoint=false&locale=en-us&ns=XLWAENDUSER&themeid=20&version=16 |
| Apple Mail Privacy Protection / Hide My Email | Apple privacy features, not service/client | MPP included; Hide My Email generally iCloud+ | No | No, Apple relay addresses | Apple Account; iCloud+ full use | https://support.apple.com/en-us/102548 |
| Proton Bridge | Local bridge exposing Proton to desktop clients | Paid Proton plan required | Yes local IMAP/SMTP via Bridge; no public Proton IMAP, no POP3 | Yes via paid Proton custom domain | Proton in Bridge, then Bridge-generated credentials in client | https://proton.me/support/imap-smtp-and-pop3-setup |
| Tuta desktop | Encrypted service + own clients, formerly Tutanota | Free + Paid | No IMAP/SMTP; Tuta apps required | Yes paid | Tuta account in Tuta apps | https://europeanalternatives.net/email/tuta-mail/ |
| Thunderbird | Free/open-source client, not host | Free | Yes IMAP/POP/SMTP | Yes via connected account | Provider OAuth or app password | https://privacygear.nl/en/reviews/thunderbird-review/ |
| Mailbird | Desktop client, not host | Free + Paid | Yes IMAP; Gmail, Outlook/M365, iCloud, Yahoo, Exchange, Proton via Bridge | Yes via connected accounts | Provider OAuth or IMAP credentials | https://www.getmailbird.com/is-mailbird-next-free/ |
| eM Client | Desktop/mobile client, not host | Free + Paid | Yes IMAP/POP3; Gmail, M365, Exchange, iCloud | Yes via connected accounts | Provider OAuth or IMAP/POP credentials | https://www.emclient.com/em-client-or-superhuman |

## D2. Education/Government (3)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login notes | Source URL |
|---|---|---|---|---|---|---|
| Google Workspace for Education | Institution suite with Gmail | Free + Paid; Fundamentals free qualifying | Yes IMAP/POP/API subject to admin; OAuth required | Yes institution domain | School Google account, institution SSO/MFA | https://edu.google.com/products/workspace-for-education/ |
| Microsoft 365 Education | Institution suite with Exchange Online | Free + Paid; A1 free eligible, A3/A5 paid | Exchange/API tenant-dependent; IMAP admin-dependent | Yes institution domain | School Microsoft account, SSO/MFA/device policies | https://www.microsoft.com/en-us/education/products/office?lc=1033 |
| .edu/.gov mail generally | Institution/agency mailbox category | Provided by institution/agency | Varies; admin may disable IMAP/POP, require OAuth/MFA/compliance | Institution/agency domain only | Institutional SSO/MFA, acceptable-use policies | https://support.google.com/a/users/answer/11339703 |

## D3. Transactional/API Mail — sending only, not inboxes (25)

| Name | Type | Free/Paid | IMAP/API | Custom domain | Login notes | Source URL |
|---|---|---|---|---|---|---|
| SendGrid | Transactional/marketing API/SMTP, Twilio | Paid, free trial; permanent free retired | API/SMTP Yes; IMAP No; Inbound Parse | Yes sending domain | SendGrid/Twilio account; API key | https://twilio.com/en-us/products/email-api/pricing |
| Mailgun | Transactional API/SMTP + inbound routing | Free + Paid | API/SMTP Yes; IMAP No; inbound routes | Yes | Mailgun account; API keys, per-domain SMTP | https://www.mailgun.com/pricing/ |
| Amazon SES | AWS API/SMTP sending/receiving | Paid pay-as-you-go | API/SMTP Yes; IMAP No; inbound via SES rules | Yes verified domain | AWS/IAM; separate SES SMTP credentials | https://aws.amazon.com/ses/pricing/ |
| Postmark | Transactional/broadcast API/SMTP | Free + Paid | API/SMTP Yes; IMAP No; inbound JSON/webhook | Yes | Postmark account; server token, SMTP credentials | https://postmarkapp.com/pricing |
| Brevo | Marketing + transactional API/SMTP, formerly Sendinblue | Free + Paid | API/SMTP Yes; IMAP No; inbound webhook reported | Yes | Brevo account; API key, separate SMTP key | https://emailstackreview.com/brevo-review/ |
| Mailjet | Marketing + transactional API/SMTP, Sinch-owned | Free + Paid | API/SMTP Yes; IMAP No; Parse API higher Premium | Yes | Mailjet account; API key/secret for SMTP | https://emailstackreview.com/mailjet-review/ |
| SparkPost / Bird | Transactional API/SMTP; SparkPost rebranded Bird Email | Free + Paid Bird Email | API/SMTP Yes; IMAP No | Yes | Bird account, API key SMTP auth | https://bird.com/en-sg/pricing/email |
| Resend | Developer transactional/marketing API/SMTP | Free + Paid | API/SMTP Yes; IMAP No; inbound offered, not IMAP mailbox | Yes | Resend account; API key, SMTP relay | https://resend.com/pricing |
| Loops | SaaS lifecycle/marketing + transactional API/SMTP | Free + Paid | API/SMTP Yes; IMAP No; does not receive | Yes | Loops account; API key, SMTP | https://loops.so/compare/sendgrid |
| Mailtrap | Email API/SMTP, sandbox testing, marketing | Free + Paid | API/SMTP Yes; IMAP No; sandbox captures test mail | Yes live sending | Mailtrap account; API token, SMTP | https://reachkit.ai/directory/tools/mailtrap |
| SocketLabs | Transactional/marketing API/SMTP relay | Paid; first month free Core reported | API/SMTP Yes; IMAP No; inbound not published | Yes | SocketLabs account; API + SMTP credentials | https://www.socketlabs.com/pricing/?utm_medium=ppc&utm_source=google&utm_campaign=SLEV3_PMAX&utm_term&utm_content=undefined |
| SMTP2GO | Outgoing SMTP relay/API | Free + Paid | SMTP/API Yes; IMAP No; inbound left out | Yes verified sender domains | SMTP2GO account; SMTP user/password or API key | https://www.smtp2go.com/blog/smtp2go-ranked-1-best-free-smtp-server-by-emailtooltester/ |
| Elastic Email | Marketing + transactional API/SMTP | Free + Paid | API/SMTP Yes; IMAP No; inbound Pro reported | Yes | Elastic Email account; API key, SMTP | https://emailstackreview.com/elastic-email-review/ |
| Pepipost / Netcore | Transactional API/SMTP; Pepipost absorbed into Netcore Email API | Free + Paid/quote | API/SMTP Yes; IMAP No | Yes | Netcore account; API key/SMTP | https://nanopo.st/smtp-email-services/netcore/ |
| Kaleyra | CPaaS with email API, Tata Communications | Paid/quote | Email API Yes; IMAP No; SMTP Unverified | Unverified | Kaleyra/Tata account; email unavailable North America-registered reported | https://developers.kaleyra.io/docs/email-apis-v1-overview |
| MessageBird / Bird | CPaaS, Bird Email API/SMTP; MessageBird rebranded Bird | Free + Paid Bird Email | API/SMTP Yes; IMAP No | Yes | Bird account; API key SMTP auth | https://bird.com/en-sg/pricing/email |
| Mailchimp Transactional / Mandrill | Transactional API/SMTP add-on, formerly Mandrill | Paid; requires qualifying Mailchimp plan + blocks | API/SMTP Yes; IMAP No; inbound routes | Yes | Mailchimp account; Transactional API key as SMTP password | https://mailchimp.com/pricing/transactional-email/?r=cto-bett |
| Vonage | CPaaS; email channel of Messages API | Paid; 3,000 free test emails new accounts | Email API Yes; IMAP No; SMTP Unverified | Unverified | Vonage API account/credentials | https://api.support.vonage.com/hc/en-us/articles/31219891743004-Messages-API-Email-channel-Pricing-Billing-FAQs |
| Plivo | CPaaS voice/messaging; no email product found | Paid voice/messaging; email N/A | Email API/SMTP No; IMAP No | No for email | Plivo account for voice/SMS/WhatsApp, not email | https://www.cloudtalk.io/plivo-vs-twilio/ |
| Sinch | CPaaS parent; email via Mailgun/Mailjet | Free + Paid via Mailgun/Mailjet | API/SMTP Yes via Mailgun/Mailjet; IMAP No | Yes via Mailgun/Mailjet | Separate Mailgun or Mailjet account | https://mailcandor.com/compare/mailgun-vs-mailjet/ |
| MailerSend | Transactional-only API/SMTP | Free + Paid; free needs approval/card reported | API/SMTP Yes; IMAP No; inbound routing | Yes; free 1 domain | MailerSend account; API token, SMTP user | https://www.mailersend.com/pricing |
| ZeptoMail / Zoho CPaaS | Transactional API/SMTP; ZeptoMail folded into Zoho CPaaS | Paid prepaid credits; first credit free reported | API/SMTP Yes; IMAP No; inbound not covered | Yes | Zoho account; Send Mail Token, SMTP username `emailapikey` reported | https://www.zoho.com/cpaas/transactional-email.html |
| Customer.io | Customer-engagement + transactional API, not pure SMTP relay | Pay-as-you-go Flex + Paid reported | Transactional API Yes; IMAP No; no native SMTP relay | Yes | Customer.io workspace; Bearer token | https://gtmchik.com/blog/customer-io-pricing |
| Iterable | Customer-engagement/marketing, email channel | Paid quote/demo only | API Yes; IMAP No; SMTP Unverified | Yes expected, not separately verified | Iterable workspace/API; sales onboarding | https://www.emailoptimize.com/blog/klaviyo-vs-braze |
| Braze | Customer-engagement, email among channels | Paid quote only | API Yes; IMAP No; SMTP Unverified | Yes expected, not separately verified | Braze workspace/API; sales onboarding | https://www.emailoptimize.com/blog/klaviyo-vs-braze |

SparkPost/Bird and MessageBird/Bird converge on the same Bird Email product; both names retained. Sinch retained as parent, email via Mailgun/Mailjet. Plivo retained to record no current email API verified.

---

# Design Implications Summary for MuseAi-Mail

1. **Webview core, clean frame.** MuseAi-Mail is a simple webview app, same proven frame as Muse Number Three Plus Three. Microsoft Store mail apps are also just webview wrappers; theirs suck with ads over the inbox, bloated sidebar, slow, subscription begging. Ours: each mail service opens its own webmail in an isolated webview, desktop and Android, GitHub Workflow 1 for Android too when building starts. No IMAP/OAuth protocol client build as the core. Still do not build until Git-FED says go; repo creation needs his explicit ask first.

2. **Sub-account icons are the core UI.** Sub-accounts sit under the mail service icon: clicking Gmail opens GM1, below that a + sign, clicking + makes GM2. Rename to match your emails, like HUN for his and TAT for Muse3's. Pencil icon in the upper right hand corner of the icon for renaming. Each sub-account needs its own isolated webview session/storage so HUN and TAT stay signed in separately.

3. **Service picker from this list, deduped.** Gross 583 rows across groups, not unique services. Dedupe by name, keep group tags (big webmail, privacy, disposable, self-hosted, forwarding, business, ISP, regional). Default sidebar should be short and clean — the opposite of the bloated Microsoft Store sidebar in his screenshot (Gmail, Outlook, Yahoo, Google search, Instagram, iCloud, Yandex, AOL, GMX, Mailinator, Mail.com, Inbox.com, Facebook, YouTube, TikTok, Twitter, Bing). Mail services only, user-added, no social/search clutter unless he orders it.

4. **Forwarding-only is not an inbox.** Cloudflare Email Routing, ImprovMX, Namecheap/Porkbun/Dynadot/Shopify forwarding, SimpleLogin, Addy.io, DuckDuckGo Email Protection, Firefox Relay, iCloud Hide My Email: no mailbox, no login-with-Cloudflare mailbox. In the UI these are management links showing destination inbox, labelled "forwarding only, no mailbox", never fake inbox tiles. Forwarding through Proton won't last forever and he could lose his Cloudflare — that is why the app must not depend on one forwarder.

5. **Webview solves the hard-login services.** Tuta and HEY have no IMAP; Proton IMAP is Bridge-desktop-only; Gmail/Outlook want OAuth; Yahoo/AOL/iCloud/Yandex/Mail.ru/QQ/NetEase/Naver want app passwords or authorization codes in clients; Telekom/Orange want dedicated mail-program passwords. In a webview, the user just signs in on the service's own webmail page like a browser. That is the whole point of the design.

6. **Disposable mail is a web tile, labelled public.** Mailinator, Temp-Mail, Guerrilla Mail, 10MinuteMail, YOPmail, Maildrop, Mail.tm and the rest: mostly no account, no password, receive-only, public inboxes anyone who knows the address can read. Label that in the UI. Only a few have APIs (Mailinator paid, Guerrilla, Maildrop, Mail.tm, MailSlurp).

7. **Dead/unverified never presented as available.** Excite (2021), Sify, Skiff (2024), CTemplar (2022), Windows Mail (2024), Blur, Google Domains, EE/Orange UK, O2 UK, StarHub i.Mail, Türk Telekom TTmail, True Thailand, Vodafone NZ, Telekom Malaysia, Airtel mail, and other defunct/migrated ISP mail flagged in the tables. Unverified: Inbox.com, India.com Mail, Times Mail, InMail, Secure-Mail, Safe-mail, Lavabit current signup, and the 29 unverified ISP/carrier entries in section 5B. Migrated ISP mail (Comcast/Verizon/AT&T/Cox/Frontier/Sky/Rogers to Yahoo/AOL, Telus to Google, Virgin Media to Junara, TalkTalk to Everymail, iiNet/TPG to The Messaging Company) opens the successor webmail, not the dead one.

8. **Self-hosted and business are endpoint/webmail tiles.** Mailcow, Mail-in-a-Box, iRedMail, Zimbra, Stalwart, Roundcube/SnappyMail, Google Workspace, Microsoft 365, Zoho, Titan, Lark, Yandex 360, Alibaba Mail, Tencent Exmail, Migadu, Purelymail, MXroute, Namecheap Private Email and the hosting mailboxes each open their own webmail/admin URL in a webview; server software (Zimbra, IceWarp, Axigen, Kerio, SmarterMail, MailEnable, MDaemon, Kolab) needs a user-entered hostname. Resellers (Wix/Squarespace = Google/Titan, Sherweb = Microsoft tenant) open the underlying provider login.

9. **Protocols stay reference.** IMAP, POP3, SMTP, JMAP, Exchange ActiveSync, EWS, Microsoft Graph, Gmail API, CalDAV/CardDAV, OAuth2/XOAUTH2, app passwords, PGP, S/MIME, Autoconfig/Autodiscover, Sieve, MTA-STS/DANE are recorded in section 3F for login-method knowledge only. They are not the build core unless Git-FED orders otherwise.

10. **No ads, no subscription begging, no bloat.** That is the product difference against the Microsoft Store wrappers. Clean sidebar, isolated webviews, GM1/GM2/+ /rename/pencil, desktop + Android.

End of list. Compiled 2026-12-17 from 5 research workers. DO NOT BUILD YET.
