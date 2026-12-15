<!--
SPDX-FileCopyrightText: 2026 PlaitOS contributors
SPDX-License-Identifier: GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL
-->

# Connect fork merge ledger

Baseline **upstream v1.37.6** (`46dcdb12`). Updated through M6. Keep upstream Kotlin packages, resource namespace, protocol identifiers and signing boundaries. The fork has its own Android sandbox, preferences and trust store. No changes to transports, pairing implementation, plugin packet formats, cryptography, keystore, COPYING or LICENSES.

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

## M3 upstream changes

Paths below are relative to `src/main/java/org/kde/kdeconnect/`. This section supersedes the M2 detail routing notes.

Path | Reason
---|---
`ui/MainActivity.kt` | Hide the old toolbar for device detail, retain system Back to discovery and route clipboard feedback to the visible device.
`ui/DeviceFragment.kt` | Host the Plait screen in the existing ComposeView. Observe peer and plugin changes, resolve live actions and permissions, retain the screen through connection loss and return home on unpair.
`ui/AlertDialogFragment.kt` | Replace the shared alert renderer with a Plait sheet. Retain result launchers in the existing subclasses and resolve peer-specific consent again after recreation. The unused custom XML view builder was removed.
`ui/compose/components/DeviceDisconnectedOverlay.kt` | Keep the Compose and CoordinatorLayout entry points and lifecycle-aware reachability. Show Plait recovery over existing tools.
`plugins/clipboard/ClipboardPlugin.kt` | Route manual-send feedback through the invoking activity for a Plait snackbar. Clipboard reads, propagation and packet handling are unchanged.

### M3 fork files and merge checks

- Under `src/main/java/app/plait/connect/ui/`, `DeviceScreen.kt` renders detail, settings entry, access, encryption, unpair and reconnection. `DiscoveryScreen.kt` shares the device glyph mapping. `DeviceActions.kt` maps plugin classes to keys and original button resource IDs or per-plugin menu slots, then resolves the live callback at tap time. Resource IDs here identify upstream actions only. All displayed glyphs were checked against Design's `design/icons.txt`.
- `src/main/res/values/connect.xml` holds additional UI text. `src/test/java/app/plait/connect/ui/DeviceActionsTest.kt` covers duplicate captions, TV subsets, stale callbacks, disabled or missing plugins, one-way capabilities, clipboard placements and access grouping.
- On merge, compare all overrides of `getUiButtons` and `getUiMenuEntries` to the adapter. Ping, Ring and automatic-sync Clipboard currently have one menu action each at slot zero. Recheck any change in ordering, button IDs, capability declarations or permission builders. The tool activities and plugin settings still use their original entry points until M4 and M5. Remove unused upstream Compose screens in M7.

### M3 verification

- Both Gradle gates passed, 151 tests with no skips or failures. Installed the final debug APK on plait36. Reviewed 28 pairs of light and dark PNGs in `docs/shots/m3/`.
- The real desktop exposed eight default actions. Enabling Drawing tablet and disabling Find remote device exchanged the corresponding tiles. Restored both. Verified Android storage settings and return, contact permission followed by per-peer consent cancellation, optional notifications access, encryption and unpair. Re-paired with matching codes and confirmed the desktop reported paired. Restored notification access and revoked the temporary emulator contacts grant.
- Disabling Presenter and Ping on the desktop removed them from its loaded plugins but Android still reported compatible actions after reconnect. The UI can only use the capabilities and callbacks exposed by KDE Connect. Both desktop plugins were restored. Missing and receive-only cases are covered in unit tests.
- A temporary localhost relay carried the real encrypted emulator connection so it could be interrupted without stopping the desktop daemon. Detail and Run Command both showed recovery and returned to live controls on reconnect. Removed the relay and emulator UDP forwarding.
- Files prefixed `fixture-` used temporary presentation inputs for the pre-Android 11 folder setup, TV microphone rationale, battery and mobile signal with a reduced action set, no actions and clipboard feedback. No clipboard contents were sent for this check. Fixture code is absent from the source and final APK. The `runtime-` images show Android's own contacts prompt.

## M4 upstream changes

- `src/main/java/org/kde/kdeconnect/plugins/clipboard/ClipboardPlugin.kt` retains the Plait snackbar for ClipboardFeedback hosts and restores the upstream short confirmation toast for every other host.

Other paths below are relative to `src/main/java/org/kde/kdeconnect/plugins/` except where noted.

Path | Reason
---|---
`clipboard/ClipboardFloatingActivity.kt` | Replace the invisible XML button with a transparent Plait composition. Keep the focus callback, optional system toast and immediate finish.
`digitizer/DigitizerActivity.kt` | Host the app bar, finger modifier and loss overlay. Retain session dimensions, DPI, corner preferences, event forwarding and shutdown. Back exits fullscreen only while fullscreen is active.
`digitizer/DrawingPadView.kt` | Take grid and surface colours from Plait instead of Material view attributes. Stylus, finger, hover and pressure calculations are unchanged.
`src/main/res/layout/activity_digitizer.xml` (repository root) | Keep split motion dispatch between the drawing surface and button. Replace old toolbar and FAB with Compose hosts.
`findmyphone/FindMyPhoneActivity.kt` | Use the ringing screen with bottom dismissal. Retain the window flags, playback, flashlight and notification lifecycle.
`mousepad/BigscreenActivity.kt` | Render the TV control pad and conditional buttons. Reuse recognition, microphone permission and pad navigation.
`mousepad/ComposeSendActivity.kt` | Bind the editor to the existing cached draft, clear and send actions.
`mousepad/MousePadActivity.kt` | Embed the existing key connection and feed pad events into the original detectors. Keep gyro, preferences, pointer acceleration, drag and keyboard lifetimes.
`mousepad/SendKeystrokesToHostActivity.kt` | Replace the legacy list and editor. Retain MIME, preference, safety and single-device gates. Editing cancels pending auto-send. The confirmation omits the text.
`mpris/MprisActivity.kt` | Use a Plait bar, pager and segmented selector. The existing fragment adapter still routes volume keys to the selected page.
`mpris/MprisNowPlayingFragment.kt` | Present player callbacks, progress, artwork and capability-aware controls in Compose. Retain activity visibility, media session selection, time preference, browser handoff and handler removal.
`systemvolume/SystemVolumeFragment.kt` | Adapt sink callbacks to output cards, remove old sink listeners on replacement and teardown, preserve default-sink volume keys.
`presenter/PresenterActivity.kt` | Pass the existing sensor listener, preferences and media controls to Plait slides, timer and zoom. Release the pointer on up, cancellation or disposal.
`runcommand/RunCommandActivity.kt` | Host the command UI, preserve URI construction, clipboard and platform pin support. Use the Design terminal glyph for the shortcut.
`runcommand/RunCommandScreen.kt` | Retire the upstream Compose screen. The callback registration, output and menu UI now live in CommandTools.
`runcommand/RunCommandUrlActivity.kt` | Present invalid, missing, unpaired, unavailable or unsupported targets with a close action. Valid links still run by key, vibrate and finish.

### M4 fork files and merge checks

- In `src/main/java/app/plait/connect/ui/`, `ToolScreen.kt` hosts shared bars, menus, connection recovery and the alarm. `MediaTools.kt`, `InputTools.kt`, `DrawingTools.kt`, `PresenterTools.kt` and `CommandTools.kt` own tool presentation. Additional strings are in `src/main/res/values/tools.xml`. Checked glyphs against Design's icon list, including `volume_off` for muted outputs. No dependency or Design changes.
- At the next merge compare plugin callbacks, hardware volume routing, input lifetimes, shortcut URI and alarm flags. Keep the existing pager ID when removing unused layouts in M7. The old sink holder and other inactive views can be removed then. Tool settings still use the M5 destinations.

### M4 verification

- `./gradlew assembleDebug` and `./gradlew testDebugUnitTest` passed with 151 tests and zero failures, errors or skips. Installed the final debug APK on plait36. Reviewed 30 light/dark pairs at 1008 × 2244 in [shots/m4](shots/m4/).
- Used the installed KDE Connect desktop daemon in a separate D-Bus session, X display and temporary home paired as Studio. A temporary NAT relay forwarded discovery. VLC played silent local media on a temporary audio sink. Confirmed pause, resume, seek, player volume, hardware volume and system output volume and mute through desktop state. The normal output stayed selected.
- A desktop test window recorded pointer movement, all three mouse clicks, wheel and two-finger scroll events, keyboard input, composed text and the keystroke share target. Presenter advanced slide 1 to 2. A temporary Android instrumentation APK sent a two-finger gesture and opened the private TV activity against the real mouse plugin. The right arrow reached the desktop. The digitizer received emulated finger and stylus input in the AVD. Physical pen pressure and gyro motion were not measured.
- Used desktop command setup to run a harmless echo/sleep command from the list and again via its URL. Confirmed both completions in the desktop log. Verified the missing-device error. The desktop did not advertise command output, the launcher did not offer pinning and the emulator lacked speech recognition. The eight `fixture-` PNGs show running output, the pin menu, hidden mouse buttons and the microphone rationale using temporary inputs. No real pin, voice transcription or remote stop was verified. The transparent clipboard focus window has no screen to capture. No personal clipboard content was sent manually.
- Rang the emulator from the desktop in the foreground and with the screen asleep. Found it dismissed the alarm and Android recorded stopped playback. Dropped the relayed connection with the player sheet open and while holding the presenter pointer. The sheet closed, controls were covered, and playback worked again on reconnect. Checked sensor and presenter session cleanup after leaving.
- Removed the instrumentation APK, temporary peer, relay, audio sink and isolated test session. Restored the AVD keyboard setting, reconnected the original desktop and removed UDP forwarding. No fixture hooks or test credentials ship.

## M5 upstream changes

Paths below are relative to `src/main/java/org/kde/kdeconnect/` except the root build script.

| File | Reason |
| --- | --- |
| `build.gradle.kts` | Track COPYING and the existing GPLv3 and KDE licence files as inputs to the offline licence report, followed by the generated dependency notices. |
| `ui/MainActivity.kt` | Retire the activity toolbar and retain the existing Back dispatcher for all destinations. |
| `ui/SettingsFragment.kt` | Group the existing preference objects, keep name, theme, notification and log callbacks and route permission and picker feedback to Plait. |
| `ui/CustomDevicesActivity.kt` | Host the Plait list and editor with the upstream saved-state view model. Keep the LAN address parser and storage format. |
| `ui/TrustedNetworksActivity.kt` | Host the network controls backed by TrustedNetworkHelper. |
| `ui/PluginSettingsActivity.kt` | Replace the toolbar layout with an edge-to-edge fragment host. Keep direct intents and fragment back stack. |
| `ui/PluginSettingsListFragment.kt` | Route the device to Plait plugin toggles, detail actions and selectable stats. |
| `ui/PluginSettingsFragment.kt` | Use the common renderer and label the scope while preserving XML inflation and plugin.sharedPreferencesName. |
| `plugins/findmyphone/FindMyPhoneSettingsFragment.kt` | Show Plait camera denial and app settings sheets. Keep the ringtone result and camera checks. |
| `plugins/notifications/NotificationsSettingsFragment.kt` | Supply installed and work-profile apps to searchable Plait rows and AppDatabase privacy controls. |
| `plugins/sftp/SftpSettingsFragment.kt` | Bind Plait tree editing and selection to the existing peer JSON and plugin reload. Retain getStorageInfoList for the service. |
| `ui/about/AboutFragment.kt` | Present Connect, KDE credits and upstream links. Remove the easter egg entry. |
| `ui/about/AboutKDEActivity.kt` | Render the existing KDE community and support text with links. |
| `ui/about/LicensesActivity.kt` | Show selectable offline licence text with top and end navigation. |

### M5 fork files and merge checks

- `app/plait/connect/ui/Preferences.kt` renders the AndroidX preference objects in a ComposeView. The framework initializes a detached list for preference dependency and adapter callbacks. Only Plait controls join the window. Check change listeners, XML types and scopes again when merging. The descriptions are on the plugin list. The detail heading identifies the plugin and the scope label identifies the peer or all devices.
- `NetworkSettings.kt`, `PluginOptions.kt` and `About.kt` implement discovery settings, specialist controls and credits. Compare the URI checks against Plugin.sharedPreferencesName and the share destination key on upgrades. Keep grants used by another peer or by Share.
- `src/test/java/app/plait/connect/ui/PreferenceXmlTest.kt` flags new XML control types. All 14 preference XMLs and the Share and ringtone picker contracts remain in place. No new dependencies or glyphs. The six explicit PlaitIcon names were checked against the design catalogue.
- Remove unused layouts, preference view holders, old Compose routes and easter egg activity in M7. No temporary capture hooks belong in production.

### M5 verification

- `assembleDebug` and `testDebugUnitTest` passed with 152 tests. Light and dark captures from plait36 are in [shots/m5](shots/m5/). The TV rows combine the two upstream XMLs in a temporary fixture. The SFTP folder screens use the actual SAF fragment opened directly on API 36. The no-picker sheets simulate ActivityNotFoundException. Temporary routes and test overrides were removed before the final build.
- The paired desktop saw the renamed emulator after a cold start. The dark preference overrode a light system. Confirmed the manually added host after undo and restart, SSID restriction after restart, and denied Bluetooth, camera and location requests. Verified Android notification settings and exported a log through the system picker.
- Checked per-peer clipboard protection separately from the global presenter switch and sensitivity, the plugin-wide screen-off flag and per-package privacy. Cold launches reloaded the changed controls. The desktop sent a test file to the chosen share folder after restart. Verified the file content.
- On Android 16, all-files access removed the Filesystem access warning. Revocation and cold reconnection brought it back. The SAF test saved and reloaded a peer folder, then deleted it. Android dropped its persisted URI grant while retaining the distinct Share grant. No pre-30 OS or managed profile was available for a native run.
- Restored the original identity, theme, discovery, plugin settings, permissions and share defaults. Removed temporary grants and test files. The emulator remains paired.

## M6 upstream changes

The M5 follow-up in `app/plait/connect/ui/About.kt` reflows the offline licences and dependency notices at paragraph boundaries. The packaged report remains unchanged. About retains KDE’s website, source and donation links. It omits Report Bug so issues with the fork do not go to KDE. There is no replacement tracker.

### M6 path ledger

Paths below are relative to `src/main/java/org/kde/kdeconnect/` unless prefixed by `src/`.

| Files | Merge guidance |
|---|---|
| `src/main/AndroidManifest.xml`, `src/debug/res/xml/shortcuts.xml` | Keep the Plait service, tile, controls and debug shortcut icons. The widget configuration activity accepts launcher requests for owned IDs. Keep the widget receiver private and the service binding permissions intact. |
| `plugins/share/ShareActivity.kt`, `plugins/share/SendFileActivity.kt` | Plait destination picker and refresh, existing shortcut IDs, offline URL store, system picker restoration and URI grant lifetime. |
| `plugins/share/ShareChooserTargetService.kt`, `plugins/share/SharePlugin.kt` | Use the peer glyph for legacy targets and dynamic shortcuts. Keep transport and queue handling upstream. |
| `BackgroundService.kt`, `plugins/runcommand/RunCommandPlugin.kt` | Connection and action icons. Refresh widgets on device changes throughout the service lifetime. Rebuild the notification when commands arrive after connection. Keep the command decoder unchanged. |
| `Device.kt`, `helpers/IntentHelper.kt`, `plugins/ping/PingPlugin.kt`, `plugins/receivenotifications/ReceiveNotificationsPlugin.kt` | Pairing, background launches, ping and mirrored notification icons. |
| `plugins/findmyphone/FindMyPhonePlugin.kt` | Alarm icon and content intent. A tap uses the same pending intent as the full-screen path. |
| `plugins/mpris/MprisMediaSession.kt`, `plugins/mpris/MprisPlugin.kt` | Transport, media and continue-watching glyphs. Preserve session actions, URL transforms and timeout. |
| `plugins/share/ReceiveNotification.kt`, `plugins/share/UploadNotification.kt` | Progress, success, error, cancel and reshare icons. Keep job IDs and grants. |
| `src/main/res/values/strings.xml` | English channel labels and pairing code. Keep NotificationHelper channel IDs, importance and user choices. |
| `plugins/remotekeyboardime/RemoteKeyboardService.kt` | Compose input view with service lifecycle and saved state. Finish the framework input view before destroying its lifecycle. |
| `KdeConnectAccessibilityService.kt`, `src/main/res/layout/mouse_receiver_cursor.xml` | Pressed state and Plait arrow selector. Keep overlay positioning and gesture dispatch. |
| `plugins/runcommand/RunCommandControlsProviderService.kt` | Terminal glyph and matching routine type in discovery and live controls. |
| `plugins/runcommand/RunCommandWidgetConfigActivity.kt`, `plugins/runcommand/RunCommandWidgetProvider.kt`, `plugins/runcommand/RunCommandWidgetDataProvider.kt` | Plait peer selection, per-widget state, live rows, explicit empty states and validation of cached launcher taps against the current peer and command. |
| `src/main/res/xml/remotecommandplugin_widget.xml`, `src/main/res/layout/widget_remotecommandplugin.xml`, `src/main/res/layout/list_item_entry.xml` | Reconfiguration, resize, preview and RemoteViews for the title and commands. |

Fork additions include `src/main/java/app/plait/connect/ui/ExternalTools.kt` for the picker and IME strip, `src/test/java/app/plait/connect/ui/LicenseTextTest.kt` for reflow, and `src/main/res/` resources `color/connect_cursor.xml`, `drawable/connect_command.xml`, `drawable/connect_widget.xml` and `connect_remote.xml` in `values`, `values-night`, `values-v31` and `values-night-v31`. RemoteViews use Plait palette roles and system wallpaper colours where available. Android owns the notification templates, tile chrome, controls and document picker.

### M6 verification

- `assembleDebug` and `testDebugUnitTest` passed with 154 tests. [Light and dark captures](shots/m6/) use plait36 at 448 dp. Studio was a real KDE Connect daemon in an isolated D-Bus session. The physical phone was not used.
- A separate sender granted temporary read access to one URI and then two. All three desktop files matched the generated bytes. The received PNG matched SHA-256 and opened in Gallery. Share launched Android’s chooser. The offline URL appeared in the target peer’s queue and cleared on reconnection. Browser display on the headless peer was not verified.
- Exercised `persistent` clipboard, files and commands, `default` reject, accept and ping, `highpriority` URL and alarm dismissal, `media_control` previous, play, pause and next with VLC, and `continuewatching` opening the browser. Verified `filetransfer` and `filetransfer_upload` cancellation, `filetransfer_complete` open and share, and `filetransfer_error` with an unavailable transfer port. The `receive` notification and tap used a synthetic mirrored packet. A temporary debug receiver invoked Android pending intents and positioned the cursor. It and its manifest entry were removed before the final build.
- The clipboard tile opened the clipboard activity. The remote IME entered desktop text and switched back to LatinIME without restarting Connect. Resized and reconfigured the Launcher3 widget, verified offline rows cleared and confirmed command execution by a desktop marker file.

- Saved a command in Android device controls and verified the marker changed on tap after a cold boot. SystemUI uses a dark picker in both themes and renders the terminal glyph at low contrast even with explicit tinting. Restored the original launcher, keyboard, tiles, accessibility state and desktop connection. The installed APK matched the final build by SHA-256.

## Merging the next upstream tag

1. Start from a clean reviewed checkout on an integration branch. Fetch with `git fetch upstream --tags` and verify the intended upstream tag and commit.
2. Inspect `git diff --stat v1.37.6 <new-tag>`, then review changes to manifests, build dependencies, plugins, permissions, notifications, preference contracts and resources. Inventory new surfaces before merging.
3. Run `git merge --no-commit <new-tag>`. Preserve upstream security and protocol behavior. Reapply the identity, host and UI changes above only where still needed. Check new package literals and FileProvider references. Keep release signing external.
4. Compare the result to the new tag with `git diff --name-status <new-tag>` and check untracked additions. Update this ledger and the register, including new upstream paths and retired exceptions.
5. Run `./gradlew assembleDebug` and `./gradlew testDebugUnitTest`. Inspect the merged manifest, licence output and dependency graph. Install on plait36, repeat the light/dark and peer tests, record exceptions and submit for review before committing.
