# ERROR 422: NULL INSTANCE

A lightweight psychological-horror Minecraft mod for **Minecraft Java 26.3 + NeoForge 26.3**.

## V0.1 features
- Per-player anomaly progression: NORMAL → ANOMALY → CORRUPTION → NULL.
- Timed, server-side anomaly messages in chat.
- Event frequency increases as the session progresses.
- No custom textures, entities, shaders, or heavy client effects in this first build.

## Build with GitHub Actions
1. Upload the contents of this folder to the root of your GitHub repository.
2. Open the repository's **Actions** tab.
3. Select **Build ERROR 422** and run it, or push a commit to start it automatically.
4. Open the completed workflow run and download the `ERROR422-jar` artifact.
5. Put the resulting `.jar` in your Minecraft `mods` folder.

## Requirements
- Minecraft Java 26.3
- NeoForge 26.3.0.119
- Java 25

The build workflow uses Gradle 9.2.1. No local Android Studio or PowerShell setup is needed.

## Notes
This is the first playable foundation, not the complete horror experience yet. The anomaly timer is session-based and resets when a player leaves the world/server. Multiplayer progression is tracked separately for each player.
