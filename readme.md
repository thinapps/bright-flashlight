# Bright Flashlight

Bright Flashlight is an open-source Android lighting utility for everyday tasks such as finding objects in dark spaces, walking in poorly lit areas, and providing temporary illumination. It offers a steady Torch, a Strobe with five selectable speeds from 1 to 5 Hz, and a repeating SOS light pattern for signaling. On compatible devices, Torch brightness can be adjusted using the actual strength levels supported by the camera flash.

Torch, Strobe, and SOS can remain active when the app is no longer visible through an Android foreground service. An optional Auto-off timer shuts the light off after 5, 15, 30, or 60 minutes, with a countdown shown on the main screen. The app provides a stop action through its foreground service notification when Android displays it, and handles unavailable flash hardware and camera interruptions without requiring a camera preview.

Screen Light turns the display into a full-screen lamp with a selection of fixed color presets and a collapsible color tray. It is useful when softer illumination is preferred, when camera flash hardware is unavailable, or when Camera permission has not been granted. The interface is designed around clear controls, readable contrast, consistent touch targets, and support for Android 7.0 and newer, with hardware-dependent features available where supported.

The app operates entirely offline and requests Camera permission only for flash control on devices that report flash hardware; it does not capture photos, video, or audio. Lighting preferences and Screen Light choices are stored locally using Android DataStore, without persisting the active flashlight state that could unexpectedly turn on the flash when reopening the app. There are no accounts, ads, analytics, tracking, Internet permission, or cloud backups, and the privacy policy is available directly inside the app.

## Documentation

The documentation below covers this app's features, design, development, and maintenance, alongside the shared guidelines used across ThinApps.

| Document | Description |
| --- | --- |
| [Agent Instructions](agents.md) | Defines repository policies, approval boundaries, documentation standards, one-file commits, workflow restrictions, and verification expectations. |
| [Scope](docs/scope.md) | Defines supported lighting modes, reliability and safety priorities, intentional product boundaries, and criteria for approving future improvements. |
| [Main Controls](docs/main-controls.md) | Documents the main screen, lighting modes, brightness and speed controls, Auto-off behavior, service updates, accessibility, and interaction testing. |
| [Design](docs/design.md) | Defines the visual and interaction standards for layout rhythm, icons, touch targets, dimmed states, the power button, Screen Light, and safety. |
| [Permissions](docs/permissions.md) | Explains Camera permission, optional flash hardware, denied-access recovery, the foreground service notification, and the offline privacy policy. |
| [App Preferences](docs/app-preferences.md) | Documents the locally stored lighting settings, preset validation, DataStore persistence, restoration behavior, and intentionally unsaved power state. |
| [Performance](docs/performance.md) | Explains lighting and service efficiency, timer cleanup, battery considerations, device testing, Android vitals, and memory and DEX optimization. |
| [Build](docs/build.md) | Records the Android and Gradle toolchain, temporary wrapper generation, release configuration, and the rationale for deferred R8 and resource shrinking. |
| [Google Play](docs/google-play.md) | Records the canonical store listing, policy and account requirements, forthcoming compatibility deadlines, and pending Play Console verification. |
| [Changelog](changelog.md) | Lists the complete release history, including lighting features, interface refinements, compatibility fixes, reliability improvements, and build changes. |
| [ThinApps Guidelines](https://github.com/thinapps/android-guidelines) | Provides the shared Android, product, design, privacy, repository, workflow, Google Play, and release standards used across ThinApps applications. |
