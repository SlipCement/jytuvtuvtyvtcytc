# BedrockConnect+

An independent Android companion project exploring a free way to help Minecraft Bedrock players connect to custom servers from supported consoles, including Nintendo Switch.

## Project status

Early scaffold. No working Switch connection flow is implemented yet.

## Planned direction

- Android app with a simple, ad-free interface
- Saved custom server profiles
- Connection diagnostics and clear setup instructions
- Investigate a local-network DNS/Bedrock discovery approach for Switch
- Investigate texture-pack compatibility and limits separately

## Important limitations

A console connection helper depends on the current Minecraft console UI, local network behavior, and platform restrictions. Texture packs used by singleplayer worlds, Realms, and servers are controlled by Minecraft and content ownership/settings; this app cannot promise to replace or merge those packs. Features will be marked supported only after testing.

## Build

The Android project uses Gradle Kotlin DSL. Open the repository in Android Studio or use the included GitHub Actions workflow to build a debug APK.
