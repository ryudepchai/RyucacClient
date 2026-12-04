# Ryucac Client — Fabric 1.21.11

A clean-room Fabric client project targeting Minecraft Java 1.21.11 and Java 21.

## Implemented in this starter

- Right Shift opens a dark-purple category ClickGUI (ESC closes it).
- ESC closes the GUI.
- Left-click toggles modules; settings are saved between sessions.
- HUD utilities are client-side and do not send gameplay packets.

## Meteor JAR review

The uploaded Meteor 1.21.11 JAR was inspected. A module inventory and import plan are in `docs/METEOR_IMPORT_REPORT.md`. The upload is compiled bytecode, not source code, so its implementations have not been copied into Ryucac. Candidate visual utilities are listed there; they are not yet working modules.

## Not implemented yet

- SusChunkFinder / chunk history / stash scanning.
- Zoom, Fullbright, ChestScan and additional visual tools.
- Persistent settings and polished configuration screens.

No anti-cheat bypass, stealth, packet manipulation, or unauthorized server-cheating features are included. The source has not been compiled in this environment, so API/build compatibility still needs to be confirmed by a successful Gradle build.

## Build locally (Windows)

1. Install JDK 21.
2. Install Gradle 9.9.3.
3. Open this folder in PowerShell or Command Prompt.
4. Run `gradle clean build`.
5. The remapped mod JAR should appear in `build/libs/`.

## Build with GitHub Actions

The project includes `.github/workflows/build.yml`. Push this folder to a GitHub repository, open **Actions**, and run **Build Ryucac Client**. The workflow installs Java 21 and Gradle 9.9.3, builds the mod, and uploads `build/libs/*.jar` as an artifact. A local `gradle-wrapper.jar` is not required for that workflow.

## Project details

- Minecraft: `1.21.11`
- Loader: Fabric
- Java: 21
- Gradle: 9.9.3
- Loom plugin: `net.fabricmc.fabric-loom-remap` 1.19.7

## Extra local HUD modules
This snapshot adds toggleable Ping HUD and Direction HUD alongside Coordinates and FPS. See `FEATURES.md` for what is implemented and what is intentionally not included. The source has not been compiled in this environment.
