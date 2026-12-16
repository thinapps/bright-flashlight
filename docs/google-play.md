# Google Play

This file records the canonical Google Play listing for Bright Flashlight and tracks applicable Google Play requirements and outstanding verification tasks. The listing content below is separate from the maintenance guidance that follows.

## App name

Bright Flashlight

## Category

Tools

## Short description

LED flashlight & torch with strobe light, SOS, screen colors, and auto-off timer

## Full description

Turn your phone into a bright LED flashlight, adjustable strobe light, and SOS signaling tool with Bright Flashlight. This lightweight torch app uses your device's built-in camera flash for convenient everyday lighting. Whether you're walking in the dark, searching for something, camping outdoors, or dealing with a power outage, essential lighting controls are always within easy reach.

Enjoy steady torch lighting with adjustable LED brightness on compatible devices. Switch between flashlight, strobe, and SOS modes with simple controls. Need softer illumination? Turn your phone's display into a full-screen color light with presets for reading, bedside lighting, and other everyday situations.

Bright Flashlight also includes an automatic shutoff timer, locally saved preferences, and a clean interface without unnecessary clutter. No account or Internet connection is required.

<strong>Advanced Flashlight & Lighting Modes</strong>

• <strong>Bright LED Flashlight:</strong> Activate your phone's built-in camera flash for steady torch lighting. The flashlight starts at its highest supported strength level, with adjustable brightness on compatible devices.

• <strong>Adjustable Strobe Light:</strong> Turn your LED flash into a blinking strobe light with five selectable speeds from 1 Hz to 5 Hz. Useful for visual signaling, lighting effects, and situations where a flashing light is preferred.

• <strong>SOS Flashlight:</strong> Activate a repeating Morse code SOS pattern for visual distress signaling. A convenient additional lighting option for camping, outdoor activities, and unexpected situations. Visibility and effectiveness depend on your device and surroundings.

• <strong>Screen Light & Color Light:</strong> Turn your phone's display into a full-screen light with selectable color presets. Choose colors for bedside illumination, reading, and everyday lighting.

• <strong>Auto-Off Flashlight Timer:</strong> Set the flashlight to turn off automatically after 5, 15, 30, or 60 minutes. Ideal for temporary lighting without leaving the camera flash running indefinitely.

<strong>Key Features</strong>

• Bright LED flashlight using your phone's built-in camera flash
• Simple torch controls with adjustable brightness on supported devices
• Strobe flashlight with five speed settings from 1 Hz to 5 Hz
• SOS flashlight with a repeating Morse code distress signal
• Full-screen color light with selectable display colors
• Screen light available without a camera flash or Camera permission
• Automatic flashlight shutoff timer with four duration presets
• Clean, lightweight interface with quick access to lighting modes
• Locally saved preferences with no account or Internet connection required

## Policy and compliance

Bright Flashlight uses Camera permission to control the device flash for Torch, Strobe, and SOS. It does not capture photos, video, or audio. Screen Light needs no Camera permission, and camera, autofocus, and flash hardware are explicitly optional in the manifest. Confirm device eligibility in the Play Console device catalog. See [Permissions](permissions.md) for permission requests, denial recovery, hardware detection, and the in-app privacy policy.

The current manifest declares `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_CAMERA`, and the `camera` foreground service type for TorchService. This service supports user-selected lighting modes while the app is not visible. For apps targeting Android 14 or newer, Google Play requires a foreground service declaration in Play Console. Confirm that the declared type and use case are accepted for flashlight control, explain why continued operation is necessary and user-perceptible, and provide the required demonstration of starting and stopping the service. Verify that the service starts from a permitted context with Camera permission, retains its required notification, and stops when the user turns off the light, Auto-off expires, or operation cannot continue. The source manifest alone does not establish policy approval.

Maintain accurate Data safety disclosures and a publicly accessible privacy policy linked from the Play listing, consistent with the in-app policy. The current app stores preferences locally, disables Android cloud backup, and has no accounts, ads, analytics, tracking, or Internet permission. Camera access is for flash control, not media capture or transfer. Confirm the published disclosures against the actual release bundle and its dependencies; no-data-collection claims must reflect the complete distributed app.

The January 27, 2027 changes concerning contacts, precise location, call-log access for account verification, geofencing foreground services, and eligibility-based subscription discounts do not apply to the current feature set. Broad photo and video access, all-files access, account deletion, and sign-in restoration requirements are also inapplicable while the app does not use those permissions or account features. Reassess applicability if the product scope changes.

**Android compatibility and dependencies:** Google Play may report deprecated system bar APIs originating from Material Components or other AndroidX dependencies. These warnings are compatibility considerations rather than evidence of crashes or policy violations. Review them alongside Android 15 and newer device testing, particularly dialogs, system bars, and edge-to-edge layouts. Update dependencies when a verified compatibility fix or other demonstrated benefit justifies the change, and test affected interfaces before release.

## Developer account requirements

- Developer identity and package registration: the September 30, 2026 registration deadline has passed. Confirm in Play Console that `top.thinapps.brightflashlight` is registered to the correct verified developer account and resolve any remaining verification or signing-key ownership issues.
- Trader status: existing developer accounts worldwide must declare their status by February 1, 2027. Review the developer account details in Play Console, determine the status based on the developer's actual activities rather than assuming that a free app is non-trader, and complete applicable confirmations and contact information. Missing declarations may restrict app updates or distribution. This is distinct from developer identity verification.

These are developer account obligations, not reasons by themselves to modify app code or publish a release. Completion has not been verified.

## Upcoming requirements

Last reviewed: December 16, 2026. These dates are Google Play milestones, not planned app release dates. Recheck official guidance and any app-specific Play Console notices before each deadline.

| Deadline | Requirement | App status and follow-up |
| --- | --- | --- |
| February 1, 2027 | Updates targeting API 35 or newer must support 16 KB memory pages on 64-bit devices. | Verify the uploaded release AAB, including native libraries contributed by dependencies, if any. The app has no custom native code; verify compatibility using Play Console and Google's artifact checks rather than assuming it from source. |
| February 15, 2027 | Meet applicable memory and bitmap usage thresholds. | Review Android vitals across released versions with available data, especially during prolonged torch operation, activity transitions, and idle service cleanup. Confirm measured memory use and background bitmap retention; no measured compliance is asserted. |
| February 15, 2027 | Apps with more than 10 MB of DEX code must achieve at least 25% coverage of each applicable optimization, shrinking, and obfuscation metric. | Check the actual uploaded bundle in Play Console's App bundle explorer. Release minification and resource shrinking are currently disabled; evaluate R8 only if measurements or a demonstrated benefit warrant a separately approved change. |
| April 2027 | Tier 3 adaptive quality for foldables and dedicated foldable screenshots for submissions. | Test MainActivity and Screen Light through folding, unfolding, rotation, resizing, and multi-window operation. Check control visibility, scrolling, state continuity, and permission and hardware fallbacks. Prepare the required screenshots; compliance remains unverified. |
| August 2027 | New apps and updates must target Android 17 (API 37). | The app currently targets API 36. Review Android 17 behavior, particularly large-screen orientation and resizability changes, camera and foreground service behavior, and supported build tooling before raising the target SDK. No minimum SDK increase is implied. |

Google Play evaluates memory metrics for existing versions where measurements are available, including devices running Android 16 or later. Review daily P90 measurements over the rolling seven-day evaluation period in Android vitals against Google's limits for the applicable device RAM tier and process state, including user-perceived services. Check bitmap memory separately. Not publishing an update does not exempt the existing release from these requirements.

The adaptive quality requirements apply to new publications and updates; existing apps that are not updated remain downloadable under the announced adaptive rollout, subject to other Play requirements. The new foldable screenshot requirements also apply to store listing submissions. Prepare three foldable screenshots in addition to the two standard phone screenshots: unfolded 1:1, unfolded 4:3, and folded portrait 10:16. Capture representative screens on actual devices or suitable emulators. Tier 2 and Tier 1 support and related merchandising opportunities are optional; do not redesign the app solely to pursue them.

## Official references

- [Developer Program deadlines](https://support.google.com/googleplay/android-developer/table/12921780)
- [User Data policy and Data safety](https://support.google.com/googleplay/android-developer/answer/10144311)
- [Foreground service policy and declarations](https://support.google.com/googleplay/android-developer/answer/13392821)
- [Android foreground service types](https://developer.android.com/develop/background-work/services/fgs/service-types)
- [Android developer verification and package registration](https://developer.android.com/developer-verification/guides/google-play-console)
- [Trader status declaration](https://support.google.com/googleplay/android-developer/answer/17594752)
- [16 KB page size compatibility](https://developer.android.com/guide/practices/page-sizes)
- [Memory usage and DEX optimization requirements](https://support.google.com/googleplay/android-developer/answer/18852573)
- [Android vitals](https://developer.android.com/topic/performance/vitals)
- [Adaptive quality standards and API 37 milestones](https://developer.android.com/blog/posts/google-play-adaptive-quality-standards)
- [Adaptive app quality guidelines](https://developer.android.com/develop/adaptive-apps/quality-guidelines/adaptive-app-quality)
- [Store screenshot capture guidance](https://developer.android.com/google/play/requirements/screenshots-android-cli)

See [Build](build.md) for the current toolchain and optimization configuration, [Design](design.md) for interface rules, and [Main Controls](main-controls.md) for lighting behavior and testing. This document records requirements and pending checks; it does not establish measured compliance, Play Console approval, or a need for an immediate app release.
