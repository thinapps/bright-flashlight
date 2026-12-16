# Performance

Bright Flashlight prioritizes responsive light controls, predictable timing, low idle overhead, and reliable cleanup over additional infrastructure or speculative optimization. The app intentionally uses the Android camera torch APIs, small local preferences, and ordinary XML views rather than a camera preview, media-processing pipeline, or background monitoring SDK.

## Startup and hardware access

- MainActivity restores the saved preferences with a one-shot DataStore read in its lifecycle scope. It checks device flash hardware before requesting Camera permission and initializes or refreshes torch capabilities only when the relevant hardware and permission are available.
- TorchController uses the application context, lazily obtains CameraManager, and reuses the selected camera ID and probed torch strength information while valid. Preserve the ability to recover from permission changes, unavailable hardware, and invalid camera state rather than introducing a permanent capability cache.
- Screen Light is independent of camera access. Keep it available on devices without a flash or without Camera permission.
- Preserve the lightweight local-only preference model. Avoid synchronous disk reads, continuous preference polling, image-loading frameworks, or new initialization work that delays access to the light controls.

See [Permissions](permissions.md), [App Preferences](app-preferences.md), and [Main Controls](main-controls.md) for the behavior and validation rules.

## Foreground service and timing

TorchService owns active Torch, Strobe, and SOS operation. Its service-level timer continues to govern Auto-off when the UI is no longer visible.

- Steady Torch does not use a repeating flash pattern; Strobe and SOS schedule their next transition through the service's main-looper Handler only while the corresponding pattern is running. Preserve the bounded timing work and avoid busy loops or unnecessary background threads.
- Auto-off checks the configured deadline once per second when enabled. Changing brightness or strobe speed must not reset the active deadline. The activity's visible countdown is a separate once-per-second UI update, not the sole shutdown mechanism.
- The service registers a camera torch callback for hardware interruption and unavailability. It unregisters that callback and removes pending callback-handler work on destruction; stopping patterns removes pending pattern and Auto-off work.
- Stop the service and remove its foreground notification after a normal stop, failed start, unavailable hardware, or a stale parameter update received when no light mode is active. A late update must not restart the light or retain an idle service. Preserve the distinction between service instances that actually handled a start action and those created only for an update or stop.
- Keep the non-sticky service behavior so the app does not automatically resume lighting after process termination. Keep the required service notification and its stop action; it is not redundant background work.

These are implementation properties, not measured timing guarantees. Handler delays and camera operations are subject to scheduling, hardware behavior, and device power management. The current Auto-off deadline uses wall-clock time; include clock changes and device sleep in any future timing review. Do not introduce wake locks, exact alarms, or periodic jobs merely to compensate for theoretical timing issues.

## Screen Light and power use

ScreenLightActivity displays a solid background color with a small preset tray, changing colors in response to selection rather than continuously rendering frames. Its activity-level `FLAG_KEEP_SCREEN_ON` intentionally prevents normal screen timeout while the light screen is visible; Android can turn the display off normally after the activity goes into the background. The app does not set a global screen brightness override or request a wake-lock permission in its manifest.

LED use and keeping the display illuminated naturally consume power. Battery usage depends on the device, brightness, selected pattern, and session length. Use Auto-off where appropriate for camera-flash modes; do not imply that it also controls Screen Light. Preserve the actual hardware brightness levels and avoid continuous UI animation or additional polling solely for visual effects. Test prolonged lighting sessions within the device's normal operating limits and respect system thermal and camera restrictions.

See [Design](design.md) for Screen Light and interface guidance, and [Android's keep-screen-on documentation](https://developer.android.com/develop/background-work/background-tasks/awake/screen-on) for the activity flag's behavior.

## Monitoring and testing

Use [Android vitals](https://developer.android.com/topic/performance/vitals) in Play Console to monitor user-perceived crashes and ANRs, startup and rendering where reported, excessive wake locks, memory, and bitmap retention. Inspect available metrics by release, Android version, device model, RAM tier, and process state. Missing or insufficient data is not evidence of compliance.

When investigating regressions, prioritize these scenarios on representative supported devices:

- Cold and warm startup, saved preference restoration, permission denial and recovery, and launch without flash hardware.
- Repeated start/stop cycles, switching modes, rapid supported brightness or strobe changes, and stale updates after shutdown.
- Extended steady Torch and pattern sessions, Auto-off with the screen off and activity hidden, hardware interruptions, and return to the main screen.
- Repeated opening and closing of Screen Light, color changes, tray changes, rotation, folding, resizing, and background/foreground transitions with a light mode active or inactive.
- Idle behavior after shutdown, including whether the foreground service, scheduled callbacks, and UI work terminate as expected. A cached Android process is not itself a leak or evidence that the service is still running.

Compare equivalent workloads before and after an optimization. For local diagnostics, use Android Studio profiling or [dumpsys memory commands](https://developer.android.com/tools/dumpsys) on a test device, for example `adb shell dumpsys meminfo top.thinapps.brightflashlight`. Local snapshots help diagnose retention but do not replace Google Play's production P90 metrics. Keep monitoring outside the distributed app; do not introduce analytics, network access, or performance SDKs for this purpose.

## Google Play memory thresholds

As reviewed December 16, 2026, Google's [memory and DEX requirements](https://support.google.com/googleplay/android-developer/answer/18852573) take effect February 15, 2027. Memory enforcement covers phones and tablets. Daily 90th-percentile (P90) values are evaluated across a rolling seven-day period, with metrics reported from Android 16 and newer.

The published anonymous RSS plus swap limits for apps are shown below in GB. The service column includes user-perceived service states.

| RAM tier (reported total memory) | Foreground | Service or background |
| --- | ---: | ---: |
| 4 GB (3200–4800 MB) | 2 | 1 |
| 6 GB (4800–6800 MB) | 2.25 | 1.25 |
| 8 GB (6800–9216 MB) | 2.25 | 1.5 |
| 12 GB (9216–14336 MB) | 3.25 | 1.75 |
| 16 GB (14336–18432 MB) | 4.25 | 2 |

Use the reported RAM tier rather than marketed device RAM; the lower end of each range is included. Google does not publish an anonymous RSS plus swap limit for cached states or the tiers outside the table. Separate bitmap limits are 200 MB for background and user-perceived services and 400 MB for cached processes; no separate foreground bitmap limit is specified.

These are enforcement ceilings, not reasonable memory targets for a flashlight utility. Inspect both corresponding memory metrics in the Play Console Android vitals overview, particularly when TorchService runs without a visible activity and after light modes stop. Investigate any sustained increase or unexplained retained activity or bitmap allocation using representative device testing before adding cleanup mechanisms.

## DEX optimization

Release minification and resource shrinking are intentionally disabled; see [Build](build.md). Beginning February 15, 2027, apps with more than 10 MB of DEX code must reach 25% coverage for each available optimization, shrinking, and obfuscation metric, across all form factors.

Open Play Console's App bundle explorer for Bright Flashlight and inspect the current production bundle's DEX size and available optimization measurements. Record its version code and reported values. Total AAB size, APK download size, and source size are not substitutes for DEX size, and an unavailable metric is not necessarily zero.

Consider R8 only if the applicable threshold or a demonstrated benefit warrants a separately approved change. Verify the signed optimized build's lighting, preference, permission, and service behavior and retain the appropriate mapping artifacts if minification is introduced. The policy deadline and 16 KB artifact verification requirement are tracked in [Google Play](google-play.md).

## Deferred optimizations

- MainActivity removes its countdown Runnable when destroyed or when its countdown stops, but has no dedicated `onStop` cancellation. Review whether hidden activity ticks can be suspended and restored from the service deadline on return without changing Auto-off behavior; first verify the actual lifecycle and timing behavior.
- Review wall-clock versus monotonic Auto-off timing only if testing identifies a meaningful correctness issue. Do not change the timer architecture, strobe scheduling, or power-management strategy without verifying compatibility and the existing service stop behavior.
- Do not add Baseline Profiles, general caching layers, extra performance libraries, or memory-trimming logic without a concrete measurement or clear maintenance need. The current app has no custom large bitmap cache requiring a media-specific eviction strategy.

This document records a source review and a verification strategy for the 1.1.9 implementation. Actual device memory, DEX size, startup, battery, and production performance measurements have not been verified. Keep the requirements and outstanding checks aligned with [Google Play](google-play.md) as new evidence becomes available.
