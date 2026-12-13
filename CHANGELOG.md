# Changelog

## 2.1.0

- New: Minecraft 26.4 (Fabric, NeoForge), with Elytra Trims 4.9.6 or newer.

## 2.0.0

- One codebase for every supported version, built with Stonecutter: Minecraft 1.20.1 (Fabric, Forge), 1.21–1.21.1,
  1.21.5, 1.21.6–1.21.8, 1.21.9–1.21.10, 1.21.11, 26.1–26.1.2, 26.2 and 26.3 (Fabric, NeoForge), and 1.21.4 (Fabric).
- Fixed: crash on startup with Elytra Trims 4.9 (#1), which renamed a field this addon read.
- Fixed: only one trim showing on elytras with Elytra Trims 4.9, which resolves trim textures at a different point.
- If a future Elytra Trims changes its API again, elytras fall back to showing one trim instead of crashing the game.
- Releases are published to Modrinth and CurseForge automatically from a version tag.
