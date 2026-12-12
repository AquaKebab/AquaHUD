# AquaHUD

Client-side Fabric mod project for Minecraft 1.21.11 / Java 21.

## Build
GitHub Actions builds the project on every push. The JAR is available in the workflow run's **Artifacts** section.
Local build (Java 21 + Gradle 9.2.1): `gradle --no-daemon clean build`.

## Controls
- Right Shift: open AquaHUD menu
- H: open HUD editor
- Both keys can be rebound in Minecraft Options → Controls.

## Included in this starter
- AquaHUD menu and safe optimization preset with restore for saved FPS/render-distance values.
- HUD widgets: FPS, CPS and ping; draggable HUD position; visibility and scale controls.
- Theme presets, two accent colors, gradient toggle and panel opacity setting.
- Translucent Liquid Glass-style panels.

## Important implementation notes
- This is the first source package, not a verified release. The GitHub Actions build is the compile check.
- Minecraft's standard screen background blur is used behind screens; localized per-panel Gaussian blur is not yet implemented.
- Manrope is not bundled in this starter. Add a licensed Manrope TTF as `src/main/resources/assets/aquahud/font/manrope.ttf` and wire its font provider before claiming custom Manrope rendering.
- The CPS counter currently exposes a click-registration method; mouse event integration is the next small task.
- The HUD scale setting is stored and editable; rendering scale is not yet applied.
- The theme editor offers presets and opacity/gradient toggles; free-form color picker and custom named theme saving are planned follow-up work.

## Compatibility
Designed as a client-only Fabric mod. Do not install it on a server.
