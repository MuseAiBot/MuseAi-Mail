# MuseAi-Mail Android v0.2.1

Native Kotlin, plain Android Views (no Compose), one isolated WebView profile
per sub-account where AndroidX WebKit multi-profile is supported.

- Gradle 8.9 / AGP 8.7.3 / Kotlin 2.0.21 / JDK 17
- compileSdk 35, targetSdk 35, minSdk 26
- applicationId `com.museai.mail`
- CI builds with the `gradle` command from setup-gradle (no wrapper jar in
  repo): `gradle :app:assembleDebug` from this folder.
  `gradle/wrapper/gradle-wrapper.properties` pins 8.9 for local wrapper use
  once a wrapper jar is generated with `gradle wrapper`.

v0.2.1: full catalog (71 services at v0.2.1 copy) in `assets/services.json` with searchable
picker, BOTTED/HUMAN separation everywhere, per-account dark Auto/Dark/Off,
mail-pane navigation allowlist, fail-closed profile isolation, delete wipes
the account profile, Surf Fed address tracking + clear history/cookies,
two-row mode bar, rotation keeps live panes.
