# Google Play

This file records the canonical Google Play listing for Bright Flashlight and tracks applicable Google Play requirements and outstanding verification tasks. The listing content below is separate from the maintenance guidance that follows.

## App name

Bright Flashlight

## Category

Tools

## Short description

Powerful torch with strobe light, SOS, full-screen color light, and auto-off.

## Full description

Looking for the brightest flashlight app and powerful utility torch in one lightweight tool? Bright Flashlight activates your phone's built-in camera flash to instantly deliver a high-lumen LED light for any dark environment. Easily switch from the default torch mode with adjustable brightness to a reliable emergency light using our built-in SOS mode. You can also tap into the strobe light mode with adjustable speeds, or transform your display into a screen light with either calming or urgent color light swatches in a single tap.

Built for demanding situations, Bright Flashlight features advanced hardware-level integration and custom tool sets. Our adjustable brightness mode automatically detects your device's supported system brightness levels to let you choose the exact light output you need. For signaling and visibility, the integrated strobe light mode features 5 precise speed levels ranging from 1Hz to 5Hz. In critical moments, our emergency SOS mode flashes the universal Morse code distress pattern to attract rescue attention. Additionally, a built-in auto-off timer can be set anywhere from 5 minutes to 1 hour, allowing for safe, hands-free handling or mounting your device out of reach without draining your battery.

Advanced Lighting Modes

* High-Power Torch Mode: Defaults instantly to the maximum brightest flashlight level your hardware can safely deliver. On compatible devices, you can smoothly reduce the light output to your exact preference using an easy slider control.
* Adjustable Strobe Light: Cycle through 5 precise frequency levels from 1Hz to 5Hz using an easy speed slider. Perfect for high-visibility signaling, outdoor safety, or parties.
* Emergency Light & SOS: Activate the built-in SOS mode to flash the universal Morse code distress pattern. Use this emergency light signal to alert search and rescue teams if you are stranded in the outdoors, lost at sea, or in life-threatening situations.
* Screen Light & Color Light: Transform your device display into a full-screen lantern with gentle color light swatches for reading and bedside glows, or choose bold, urgent colors for entertainment and alternative communication needs.

Key Features

* Super bright LED flashlight capability that automatically maxes out your device hardware brightness level
* Zero-fuss torch light utility controls utilizing your phone camera flash with no bloat or unnecessary clutter
* Strobe light mode with an easy speed adjustment slider to cycle through 5 precise frequency levels between 1Hz and 5Hz
* Emergency SOS mode that flashes the universal Morse code distress pattern using high-precision timing
* Screen light with color light preset tray for soft display illumination, alternative communication, or visual entertainment
* Signature auto-off timer options to preserve battery life during hands-free handling with settings from 5 minutes to 1 hour
* Clean interface with no login or internet required that securely remembers your last saved configuration settings

## Policy and compliance

Bright Flashlight uses Camera permission to control the device flash for Torch, Strobe, and SOS. It does not capture photos, video, or audio. Screen Light needs no Camera permission, and camera, autofocus, and flash hardware are explicitly optional in the manifest. Confirm device eligibility in the Play Console device catalog. See [Permissions](permissions.md) for permission requests, denial recovery, hardware detection, and the in-app privacy policy.

The current manifest declares `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_CAMERA`, and the `camera` foreground service type for TorchService. This service supports user-selected lighting modes while the app is not visible. For apps targeting Android 14 or newer, Google Play requires a foreground service declaration in Play Console. Confirm that the declared type and use case are accepted for flashlight control, explain why continued operation is necessary and user-perceptible, and provide the required demonstration of starting and stopping the service. Verify that the service starts from a permitted context with Camera permission, retains its required notification, and stops when the user turns off the light, Auto-off expires, or operation cannot continue. The source manifest alone does not establish policy approval.

Maintain accurate Data safety disclosures and a publicly accessible privacy policy linked from the Play listing, consistent with the in-app policy. The current app stores preferences locally, disables Android cloud backup, and has no accounts, ads, analytics, tracking, or Internet permission. Camera access is for flash control, not media capture or transfer. Confirm the published disclosures against the actual release bundle and its dependencies; no-data-collection claims must reflect the complete distributed app.

The January 27, 2027 changes concerning contacts, precise location, call-log access for account verification, geofencing foreground services, and eligibility-based subscription discounts do not apply to the current feature set. Broad photo and video access, all-files access, account deletion, and sign-in restoration requirements are also inapplicable while the app does not use those permissions or account features. Reassess applicability if the product scope changes.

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
