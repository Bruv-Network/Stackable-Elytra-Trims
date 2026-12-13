# Stackable Elytra Trims

An addon mod that bridges [Stackable Trims](https://github.com/Bruv-Network/Stackable-Trims) and [Elytra Trims](https://codeberg.org/KikuGie/elytra-trims) to render all stacked trims on elytras.

## The Problem

When both Stackable Trims and Elytra Trims are installed, applying multiple trims to an elytra only renders the last one. This is because Elytra Trims reads the vanilla single-trim component, while Stackable Trims stores trims in a separate stacked list.

## The Fix

This addon uses Elytra Trims rendering API to intercept the trim renderer. When an elytra has multiple stacked trims, it iterates through them and renders each one so all your trims show up.

## Requirements

- [Stackable Trims](https://modrinth.com/mod/stackable-trims)
- [Elytra Trims](https://modrinth.com/mod/elytra-trims), the version listed below or newer

## Supported Versions

| Minecraft | Loaders | Elytra Trims |
| --- | --- | --- |
| 1.20.1 | Fabric, Forge | 3.10.0 |
| 1.21–1.21.1 | Fabric, NeoForge | 3.10.0 |
| 1.21.4 | Fabric | 4.0.0-alpha.3 |
| 1.21.5 | Fabric, NeoForge | 4.3.2 |
| 1.21.6–1.21.8 | Fabric, NeoForge | 4.5.8 |
| 1.21.9–1.21.10 | Fabric, NeoForge | 4.5.8 |
| 1.21.11 | Fabric, NeoForge | 4.6.2 |
| 26.1–26.1.2 | Fabric | 4.9.1 |
| 26.1.2 | NeoForge | 4.9.1 |
| 26.2 | Fabric, NeoForge | 4.9.1 |
| 26.3 | Fabric, NeoForge | 4.9.1 |
| 26.4 | Fabric, NeoForge | 4.9.6 |

Elytra Trims has no NeoForge release for 1.21.4, and its 4.9 NeoForge release covers only 26.1.2 of the 26.1 line.

## Building

Every version and loader is built from one source tree with [Stonecutter](https://stonecutter.kikugie.dev/):

```sh
./gradlew chiseledBuild
```

Each node's jar is in `versions/<node>/build/libs/`.

## In-game tests

Golem Core's harness drives real dev clients. Its `-dev` jar (release named by `deps.golemcore`) and, on Fabric,
Fabric API join the dev run only, through `gradle/golem/harness-runtime.gradle.kts`; the mod's jars never contain or
require either.

```
./harness/harness up --nodes 26.4-fabric,26.4-neoforge
./harness/harness run StackedElytra.java
./harness/harness down
```

The harness runs Gradle offline: after changing `deps.golemcore` or `deps.fabric_api`, run
`./gradlew :<node>:runClient -Pharness.spec=<any file>` once online so the new jars are cached.

`harness.json` lists the 26.4 nodes. 26.1 and 1.21.4 to 1.21.10 set `deps.golemcore=` blank (no jar under their
`deps.minecraft`).

`StackedElytra` shows three armor stands from behind: coast/gold only, both trims stacked, wild/lapis only, then the
player wearing the stacked elytra in third person. Check the screenshots by eye: the middle elytra must show both
patterns. The log must hold no errors.

## Releasing

Push a tag matching `mod.version` in `gradle.properties`, such as `v2.0.0`. The Release workflow builds every node and
uploads it to Modrinth and CurseForge. It needs the repository secrets `MODRINTH_TOKEN` and `CURSEFORGE_TOKEN`.

To publish only some nodes, fill the workflow's Nodes field, or run locally with `-Ppublish.nodes`: comma
separated node names, `*` matching any text (`26.4-*`, `*-fabric`). A pattern that matches no node fails the run.

```bash
./gradlew publishAllMods -Ppublish.nodes=26.4-fabric,26.4-neoforge -Ppublish.dryRun=true
```
