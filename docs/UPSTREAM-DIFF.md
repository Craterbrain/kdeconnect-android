<!--
SPDX-FileCopyrightText: 2026 PlaitOS contributors
SPDX-License-Identifier: GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL
-->

# Connect fork merge ledger

Baseline **upstream v1.37.6** (`46dcdb12`). Updated through M2. Keep upstream Kotlin packages, resource namespace, protocol identifiers and signing boundaries. The fork has its own Android sandbox, preferences and trust store. No changes to transports, pairing implementation, plugin packet formats, cryptography, keystore, COPYING or LICENSES.

## M2 upstream changes

Path | Reason
---|---
`build.gradle.kts` | Set app ID, version and minimum SDK. Build matching Design AARs and run unit tests on JDK 21.
`settings.gradle.kts` | Include the sibling Plait Design build.
`src/debug/res/values-en-rGB/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/debug/res/values/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/debug/res/xml/shortcuts.xml` | Target app.plait.connect.debug for the debug Quit shortcut.
`src/main/AndroidManifest.xml` | Use Connect launcher artwork for normal, round and banner entries.
`src/main/java/org/kde/kdeconnect/plugins/notifications/NotificationsPlugin.kt` | Filter the running package to avoid mirroring our own notifications.
`src/main/java/org/kde/kdeconnect/plugins/share/CompositeReceiveFileJob.kt` | Resolve auto-open URIs with the running package and .fileprovider suffix.
`src/main/java/org/kde/kdeconnect/ui/DeviceFragment.kt` | Return disconnected and unpaired detail to discovery for the Plait recovery sheet.
`src/main/java/org/kde/kdeconnect/ui/MainActivity.kt` | Host the overview, route notifications, toolbar/back and remaining legacy destinations.
`src/main/java/org/kde/kdeconnect/ui/PairingFragment.kt` | Adapt discovery lifecycle, permissions, saved state and network observation to the Plait UI.
`src/main/java/org/kde/kdeconnect/ui/SettingsFragment.kt` | Use Connect in the suggested log filename and exported header.
`src/main/res/layout-w820dp/activity_main.xml` | Remove the wide drawer override so the common host works at all widths.
`src/main/res/layout/activity_main.xml` | Replace the drawer with the fragment host and temporary legacy toolbar.
`src/main/res/values-ar/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-az/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-bg/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ca/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-cs/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-da/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-de/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-el/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-en-rGB/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-eo/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-es/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-et/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-eu/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-fi/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-fr/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-gl/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-hu/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ia/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-in/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-is/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-it/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-iw/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ja/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ka/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ko/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-lt/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-nl/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-nn/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-pl/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-pt-rBR/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-pt/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ro/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ru/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-sk/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-sl/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-sr/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-sv/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-ta/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-tg/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-tr/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-uk/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-zh-rCN/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values-zh-rTW/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.
`src/main/res/values/strings.xml` | Use Connect for self-branding and retain references to upstream software and authors.

## Fork additions

- `src/main/java/app/plait/connect/ui/ConnectBridge.kt` holds the current sheet, checks the peer, state and code before acting and detaches listeners on stop. PairingHandler owns the timeout and verification key.
- `src/main/java/app/plait/connect/ui/DiscoveryScreen.kt` renders PlaitTheme, grouped peers, recovery and pairing sheets, status and bottom actions. Existing paired detail, settings and About are still accessible. These migrate in M3 and M5.
- `src/test/java/app/plait/connect/ui/PairingTest.kt` covers stale or changed requests, missing codes, disconnection and starting a request before a code exists.
- `src/main/res/values/connect.xml` defines M2 copy and the pre-adaptive launcher fallback. `src/main/res/mipmap-anydpi-v26/connect.xml` uses ps_devices. `src/main/res/mipmap-anydpi-v31/connect.xml` and `src/main/res/mipmap-night-anydpi-v31/connect.xml` are Spool icons generated with Plait Design's tools/app_icons.py in a temporary copy using `app.plait.connect = devices`. Leave the shared app icon manifest untouched.
- `docs/PLAIT-UI-PLAN.md`, this ledger and [review images](shots/m2/) track delivery and the source inventory.

## Build notes

Keep `../plait-design` beside the checkout. The composite builds its matching debug or release AAR using a Gradle task dependency. No binary is checked in. The direct module substitution in plait-listen fails because the Android Gradle plugins differ (9.5.3 vs 9.0.1). Aligning Connect downwards also conflicts with AndroidX metadata, D8 Kotlin metadata and the licence report. The AAR boundary keeps the upstream compiler, dependency versions and generateLicenseReport. Recheck Design's dependency list on upgrades because file dependencies do not import its Gradle metadata. Connect already supplies Compose UI, Material 3 and AndroidX Core. Return to normal substitution when both builds and the report plugin support it.

Use SDK 37 and an installed JDK 21 test toolchain. Here the Gradle daemon runs on JDK 17. Its JAR index reader failed Robolectric package discovery with InvalidJarIndexError. The test task alone selects 21. No unit tests were excluded. No new external libraries or dependency removals in M2. The old UI dependencies remain until their last consumers migrate.

## M2 verification

- Both Gradle gates passed, including 146 tests with zero skipped. Installed `app.plait.connect.debug` (0.1.0-debug, min 24, target 37) on plait36, API 36, 1008 × 2244 px, 360 dpi. Confirmed `app.plait.connect.debug.fileprovider` in the installed package.
- The actual local KDE Connect daemon and the emulator paired in both directions. A temporary emulator UDP redirection forwarded the desktop's own discovery announcement through NAT. TCP, TLS, code comparison, pairing and reconnection used the real implementations. The forwarding rule was removed. Fresh discovery may need that relay again. The test peer remains paired.
- Exercised rejection on both devices, local cancellation, real 30-second timeout and retry, incoming notification open and reject, offline remembered device after process restart, reconnection, Settings, About and detail navigation. Captured a stale device ID via an explicit intent for the unavailable state. No simulated peer. The API 37 local network permission prompt cannot run on this API 36 AVD.
- Reviewed the light and dark PNGs in `docs/shots/m2/`. Drawer and launcher images show Android surfaces. Prompt images show the Android notification permission request. Remaining images show app states. No release signing or release install.

## Merging the next upstream tag

1. Start from a clean reviewed checkout on an integration branch. Fetch with `git fetch upstream --tags` and verify the intended upstream tag and commit.
2. Inspect `git diff --stat v1.37.6 <new-tag>`, then review changes to manifests, build dependencies, plugins, permissions, notifications, preference contracts and resources. Inventory new surfaces before merging.
3. Run `git merge --no-commit <new-tag>`. Preserve upstream security and protocol behavior. Reapply the identity, host and UI changes above only where still needed. Check new package literals and FileProvider references. Keep release signing external.
4. Compare the result to the new tag with `git diff --name-status <new-tag>` and check untracked additions. Update this ledger and the register, including new upstream paths and retired exceptions.
5. Run `./gradlew assembleDebug` and `./gradlew testDebugUnitTest`. Inspect the merged manifest, licence output and dependency graph. Install on plait36, repeat the light/dark and peer tests, record exceptions and submit for review before committing.
