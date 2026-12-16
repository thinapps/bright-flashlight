# Design

Bright Flashlight should feel like a simple hardware tool: dark, stable, readable, and safe to use quickly.

## Core UI philosophy

- Keep the app focused on the main light controls.
- Avoid extra settings screens, onboarding, dismissible notices, ads, tracking, login, or database features.
- Do not add a custom Quick Settings tile. Android already provides a built-in flashlight tile, and this app should focus on the full in-app control surface.
- Keep controls visually stable so switching modes does not rearrange the screen.
- Use XML Material UI only. Do not introduce Jetpack Compose.
- Reserve orange for active, selected, or primary controls.
- Use the dark app background for the main surface, not stacked card backgrounds.

## Icons

- Prefer Google Material Icons for core UI icons.
- Keep original Material icon paths whenever possible.
- Convert SVG files to Android VectorDrawable format without changing the icon geometry.
- SVG `viewBox="0 -960 960 960"` icons should be converted to a positive Android `960 x 960` viewport.
- Remove hardcoded SVG fill colors such as `#1f1f1f`; use neutral white fill in the vector and apply the actual color from layout tint.
- Keep icon vector dimensions at the standard `24dp` unless there is a strong reason not to.
- Control visible icon size from layout XML, using button size, padding, `iconSize`, or `scaleType`.
- Do not shrink icons by scaling the vector path or editing the Material path data.
- Keep tap targets larger than visible glyphs when needed.

## Dimmed and disabled controls

- Dimmed unavailable controls should use `0.45` alpha.
- Disabled previews should preserve layout rhythm but must not accept value-changing input.
- If a disabled-looking control must keep an active selection visible, consume touches before they can change or clear the current value.
- Keep the inactive Strobe Speed warning icon visible but non-interactive; only the active warning icon should open the safety dialog.
- Locked controls should not save preferences, fire haptics, or leave the UI with no selected value.

## Layout rhythm

- Maintain the current 24dp effective screen gutters.
- Preserve stable vertical slots for Brightness, Strobe Speed, and Auto-off so the UI does not jump between modes.
- Keep Mode and Auto-off segmented rails at `52dp` with `4dp` horizontal padding and `2dp` vertical padding so every child button retains a full `48dp` touch height.
- Keep the Brightness and Strobe Speed slider wells, slider heights, and `32dp` header rows matched.
- Keep the Strobe warning button visually compact at `28dp` with `8dp` padding around the approximately `12dp` glyph.
- Preserve a `48dp` effective target for the active warning button by expanding its touch area sideways and upward only; never extend it downward into the slider gap or well.
- Use larger tappable areas around small icons instead of making visible glyphs oversized.
- Prefer clear text labels and predictable placement over dense controls.

## Power button

- Keep the main power button size stable so the home layout does not shift between OFF, ON, and disabled states.
- The ON state may use a static upper glow, but it should not become a full-circle halo.
- Make the active glow feel like a soft CSS-style light spill, not a hard vector line, border, ring, or donut.
- Keep the ON glow as a warm radial haze around roughly the upper 75% of the button, fading as it moves lower.
- Keep the halo decorative and separate from the actual 156dp power button touch target.
- Do not use a dark center mask that creates a visible donut ring around the button.
- Do not shrink, inset, or reshape the ON button face to make room for the glow.
- Do not animate the glow unless there is a clear reason and lifecycle handling stays simple.
- Show the Auto-off countdown as a compact dark glass pill inside the power button.
- Keep the countdown pill between the power icon and ON/OFF label with matching 4dp gaps above and below.
- Keep the countdown pill small: 20dp minimum height, 8dp horizontal padding, 2dp vertical padding, 8dp radius, and 12sp monospace text.

## Screen Light

- Screen Light should stay available even when Camera permission or flash hardware is unavailable.
- Keep Screen Light simpler than the main flashlight controls.
- Prefer fixed, tappable color preset tiles over always-visible RGB sliders.
- Keep exactly 20 color preset tiles for the current compact grid unless the Screen Light panel is intentionally redesigned.
- Keep the 20-color palette balanced across utility light, reading/study light, night light, emergency/alert colors, and playful color testing.
- Avoid near-duplicate preset colors, especially crowded warm-orange, cyan-blue, or green-mint clusters.
- Keep color preset tiles visually unlabeled so they read as simple swatches, while preserving accessibility names with content descriptions.
- Keep Screen Light preset RGB values in `ScreenLightActivity.kt` matched to the visible swatch colors in `colors.xml`.
- Give Screen Light color preset tiles the same tap haptic style as the main app controls.
- Keep the Screen Light color tray expanded by default until the user changes it.
- Let users collapse the Screen Light color tray from the color row with a chevron button instead of adding another floating control.
- Remember the user's expanded or collapsed tray state across app opens.
- Do not use a segmented-control rail or toggle-bar layout for Screen Light color swatches.
- Use compact square-corner swatch tiles so the color choices stay visual instead of reading like navigation buttons.
- Do not use rounded corners on Screen Light color swatches.
- Do not show inactive or selected borders around Screen Light color swatches.
- Keep the color row and preset grid in a bottom-aligned `ScrollView` that wraps its content on ordinary portrait screens and scrolls as needed in short windows.
- Reserve space above the scrollable tray through the bottom of the floating back button, including the top system-bar or display-cutout inset. Keep the bottom inset on the scroll viewport so controls do not scroll behind the navigation bar.
- Use a floating top-left back button for Screen Light instead of adding a header or toolbar.
- Keep the Screen Light back button as a `48dp` tap target with a `24dp` icon.
- Keep the visible Screen Light back button oval and ripple inset to about `40dp` so the control is easy to tap without feeling oversized.
- Keep the Screen Light back button background visible without feeling more dominant than the bottom control panel.
- Keep the Screen Light back button press feedback masked to its oval background; do not use a square foreground ripple.
- Give the Screen Light back button the same tap haptic style as the main app controls.
- Do not show an extra `Presets` label above the swatches.
- Do not add custom color input, color wheels, or advanced controls unless there is a clear user need.

### Adaptive layout testing

- Verify that normal portrait Screen Light retains its existing bottom-aligned tray, all 20 swatches, and the floating back button.
- In landscape, short split-screen windows, and larger display or font settings, confirm that scrolling reaches every swatch and the color tray toggle without covering the back button or scrolling controls behind system bars.
- Fold and unfold or resize the window with the tray expanded and collapsed; check that the selected color and tray state remain intact, the back button is accessible, and insets are reapplied without accumulating padding or margins.
- Confirm that returning from Screen Light preserves the main screen's normal lighting behavior. Source review is not a substitute for these device checks.

## Safety and clarity

- Strobe controls should keep the flashing-light warning visible and easy to open.
- Strobe Speed should use simple numbered presets with hertz shown in the header.
- Auto-off should always show one selected value and should lock while a light mode is active.
