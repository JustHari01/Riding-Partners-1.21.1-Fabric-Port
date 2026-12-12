# Riding Partners: Reforged (UNOFFICIAL)

An unofficial Fabric port of the 1.20.1 Riding Partners: Reforged project for Minecraft Java 1.21.1. This port is distinct from Jeryn's separate Riding Partners project, which has a Minecraft 1.21 release.

## Features

- Two players can ride the same standard Horse.
- The front rider controls the horse; the second rider sits behind.
- To exchange roles, dismount and mount again in the desired order.

## Requirements

- Minecraft Java Edition 1.21.1
- Java 21 or newer
- Fabric Loader 0.16.14 or newer
- Fabric API

Install the mod and its required dependencies on the client and server.

## Build from source

Run `./gradlew :fabric:build --no-daemon` on macOS/Linux, or `gradlew.bat :fabric:build --no-daemon` on Windows. The distributable Fabric JAR is written under `fabric/build/libs/`.

## Attribution, license, and modifications

This port follows the Minecraft 1.20.1 source published as Riding Partners: Reforged by LirxOwO. Its public source is [xiaoliziawa/HorseRider](https://github.com/xiaoliziawa/HorseRider), whose Fabric metadata credits Suff99. The 1.20.1 project is listed on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/riding-partners-reforged) and [Modrinth](https://modrinth.com/mod/riding-partnersreforged). This is not Jeryn's separate [Riding Partners project](https://www.curseforge.com/minecraft/mc-mods/riding-partners), which has a Minecraft 1.21 release.

The port source is available at [JustHari01/Riding-Partners-1.21.1-Fabric-Port](https://github.com/JustHari01/Riding-Partners-1.21.1-Fabric-Port). This project is not affiliated with or endorsed by the original authors.

The upstream repository contains the GPL version 3 license text, and the public Modrinth and CurseForge listings identify Riding Partners: Reforged as GPL-3.0-only/GPLv3. This port retains GPL-3.0-only; see [LICENSE](LICENSE). The upstream Fabric metadata also contains an LGPLv3 label; this port follows the included license text and the public release listings for Riding Partners: Reforged.

Modification notice: JustHari01 modified this work on 2026-12-12 for Minecraft 1.21.1 and Fabric. The port updates the Java target and Fabric metadata, removes the Forge module and unused runtime dependency, allows one additional player on a standard Horse while retaining vanilla interaction checks, and offsets the rear rider after vanilla positions both passengers. Modified source files include notices where their formats allow them; this README records the modifications to JSON metadata/configuration files. On 2026-12-13, the project title and metadata were clarified to preserve the Reforged lineage and distinguish this port from the separate 1.21 project.

## Verification status

The Fabric artifact compiles and packages locally. A Minecraft client/server gameplay test has not yet been completed.

AI disclosure: AI tools assisted with the 1.21.1 code adaptation, debugging, documentation, and creation of the replacement project icon; the icon is illustrative artwork and is not an in-game screenshot.
