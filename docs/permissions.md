# Permissions

Bright Flashlight uses Camera permission to control the device flashlight.

## Camera permission

Android exposes the physical flashlight through the camera APIs, so Camera permission is required for:

- Torch
- Strobe
- SOS

The app does not take photos, record video, upload camera data, or use Camera permission for anything beyond controlling the flashlight.

## First launch behavior

On devices that report flash hardware, the app requests Camera permission on launch if it is not already granted. Flashlight control is the main purpose of the app, so waiting until the user taps Torch would make it feel broken or delayed for many users.

The app checks `PackageManager.FEATURE_CAMERA_FLASH` before requesting Camera permission. Devices that report no flash hardware skip the permission prompt entirely.

## Permission missing behavior

If the device reports flash hardware but Camera permission is missing or denied:

- Torch, Strobe, SOS, brightness, speed, and Auto-off controls stay disabled or hidden.
- A short inline message explains that Camera permission is required for flashlight control.
- An `Allow Camera Permission` button lets the user request permission again while normal requests are available.
- After a denied request, if Android no longer indicates that a permission rationale should be shown, the button changes to `Permission Settings` as a recovery option. Tapping it opens Android's app details settings so the user can manage Camera permission.
- Screen Light remains available because it does not need Camera permission.

The app checks `shouldShowRequestPermissionRationale()` only after a denied permission request when determining whether to offer Settings. A fresh launch without a permission result is not treated as permanent denial. Android Settings is never opened automatically.

When the activity resumes after Camera permission is granted through Android Settings, it checks permission and initializes or refreshes the existing torch controller before updating the controls. If permission remains denied, flashlight controls remain unavailable.

## No-flash devices

Camera permission and flash availability are separate states.

The manifest explicitly marks camera, autofocus, and flash hardware as optional. This prevents the Camera permission's implied camera and autofocus requirements from unnecessarily restricting Google Play distribution to devices that can still use Screen Light. Verify actual device availability in the Play Console device catalog.

If the device reports no flash hardware, or Camera permission is granted but the existing Camera2 probe finds no usable flash:

- flashlight controls stay disabled or hidden
- the no-flash message is shown instead of the Camera permission notice
- Screen Light remains available

The system feature check avoids unnecessary permission requests; the existing Camera2 probe still validates usable flash hardware and supported torch strength levels when permission is granted on a device that reports flash hardware.

## Foreground service notification

Torch, Strobe, and SOS run through a foreground service so the selected light mode can remain active when the app is no longer visible. Android requires that service to create and submit an ongoing notification.

The notification code is therefore required service infrastructure and must not be removed as unused code.

The app intentionally does not request `POST_NOTIFICATIONS` merely to display this persistent service notice. On Android 13 and newer, the foreground service can still run without that permission. Android may omit its notice from the normal notification drawer while continuing to show the running app through the system foreground-service Task Manager or Active apps interface.

On Android versions where the service notification is shown normally, it uses a low-importance channel and includes a `Turn Off` action.

## In-app privacy policy

The main-screen footer includes an underlined `Privacy Policy` link below the local/open-source message.

The link opens a Material dialog inside the app instead of requiring a browser or Internet connection. It uses the same tap haptic as other controls and provides a `Close` button.

The policy explains only current behavior:

- Camera permission controls the flash and does not capture photos, video, or audio
- Torch, Strobe, SOS, and Auto-off service activity stays local
- Screen Light does not require Camera permission
- interface preferences are stored locally with DataStore
- the app has no Internet permission, accounts, advertising, analytics, or ThinApps cloud service
- Android cloud backup is disabled

Keep the footer link at a minimum `48dp` touch height. Update the policy text whenever permissions, stored information, network behavior, analytics, advertising, backup behavior, or external services change.

## What not to add

Do not add a long onboarding screen for Camera permission.

Keep permission UX direct:

- request on app launch only if the device reports flash hardware and permission is missing
- show a short recovery message if permission is missing on a device that reports flash hardware
- offer Android Settings through an explicit button tap when normal permission requests are no longer available
- keep Screen Light available
- avoid long privacy copy in the main UI

Do not request notification permission solely to make the required foreground-service notice appear in the normal notification drawer.

## Testing checklist

Before shipping permission changes, test:

- fresh install on a device with flash hardware and no Camera permission yet
- grant permission from the launch prompt
- deny permission from the launch prompt
- tap `Allow Camera Permission` after a denial when another prompt is available
- deny Camera permission until Android stops showing the permission prompt and verify that the `Permission Settings` button appears
- tap `Permission Settings` and verify that the app details screen opens without any automatic navigation
- return from Settings without granting permission and verify that Screen Light remains available and flashlight controls remain unavailable
- grant Camera permission through Android Settings after denial and verify that flashlight availability and controls refresh on return
- confirm Torch/Strobe/SOS controls stay unavailable without permission
- confirm Screen Light opens without permission
- confirm devices reporting no flash hardware show the no-flash message without requesting Camera permission, including after preference restoration and activity resume
- confirm devices reporting flash hardware but exposing no usable flash through Camera2 show the no-flash message after permission is granted
- confirm Screen Light remains usable on devices without camera hardware and verify their eligibility in the Play Console device catalog
- confirm the footer Privacy Policy link has a full `48dp` touch height
- tap the Privacy Policy link and confirm haptic feedback, policy text, scrolling, and the `Close` button work
- confirm the policy accurately matches the manifest, DataStore preferences, foreground service, backup setting, and network behavior
