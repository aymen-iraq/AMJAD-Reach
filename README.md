# AMJAD Reach — Minecraft 1.14.4

This project targets **Minecraft Java 1.14.4** with **Fabric Loader 0.20.1** and Fabric API **0.28.5+1.14**. The default menu key is **L**.

## Features
- AMJAD purple side panel with a short slide-in animation.
- Reach value configurable from 1 to 1000 blocks, with +1/-1 and +10/-10 controls.
- Saves the selected value in `config/amjad-reach.json`.
- The reach override is intentionally active only in singleplayer worlds. It does not change multiplayer sessions.

## Build
Run `gradle build`. The remapped mod JAR is generated under `build/libs/`.

## Compatibility note
Minecraft 1.14.4 is a legacy release. This project uses Yarn `1.14.4+build.18` and Fabric API `0.28.5+1.14`; the GitHub Actions build is the authoritative compile check. The runtime mixin is optional at injection time so a missing legacy method will not crash startup, but in that case reach remains unchanged until the hook is adapted to the exact game mappings.
