# Roblox Mobile Studio

Android-first, touch-friendly 3D scene editor for building Roblox-inspired maps.

## Prototype features
- 3D viewport with orbit and zoom controls
- Add blocks, spheres, and cylinders
- Select, move, rotate, scale, recolor, rename, duplicate, and delete parts
- Export/import scene JSON locally
- Export starter Luau scene data

## Build
Open in Android Studio, sync Gradle, and run the `app` configuration on Android 7.0 (API 24) or newer.

## Important scope
This is an independent scene editor, not Roblox Studio and not the Roblox game engine. It does not execute Roblox experiences, fully parse all `.rbxl/.rbxlx` files, or publish maps to Roblox yet. Direct publishing requires a secure Roblox Open Cloud integration. Never commit API keys.

## Structure
- `app/src/main/java/com/robloxmobilestudio/MainActivity.kt`: Android WebView host
- `app/src/main/assets/index.html`: 3D editor
