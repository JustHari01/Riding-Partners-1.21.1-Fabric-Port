# Riding Partners (UNOFFICIAL)

An unofficial Fabric port of Riding Partners for Minecraft Java 1.21.1. It carries the shared-horse riding feature from the 1.20.1 Riding Partners: Reforged source to 1.21.1.

## Features

- Two players can ride the same horse.
- The front rider controls the horse; the second rider sits behind.
- To exchange roles, dismount and mount again in the desired order.

## Requirements

- Minecraft Java Edition 1.21.1
- Java 21 or newer
- Fabric Loader 0.16.14 or newer
- Fabric API
- Architectury API 13.0.8 or newer for Minecraft 1.21.1

Install the mod and its required dependencies on the client and server.

## Build from source

Run `./gradlew :fabric:build --no-daemon` on macOS/Linux, or `gradlew.bat :fabric:build --no-daemon` on Windows. The distributable Fabric JAR is written under `fabric/build/libs/`.

## Attribution, license, and modifications

This port follows the Minecraft 1.20.1 source published as Riding Partners: Reforged by LirxOwO. Its public source is [xiaoliziawa/HorseRider](https://github.com/xiaoliziawa/HorseRider), whose Fabric metadata credits Suff99. The 1.20.1 project is listed on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/riding-partners-reforged) and [Modrinth](https://modrinth.com/mod/riding-partnersreforged).

The port source is available at [JustHari01/Riding-Partners-1.21.1-Fabric-Port](https://github.com/JustHari01/Riding-Partners-1.21.1-Fabric-Port). This project is not affiliated with or endorsed by the original authors.

The upstream repository contains the GPL version 3 license text, and the public Modrinth and CurseForge listings identify Riding Partners: Reforged as GPL-3.0-only/GPLv3. This port retains GPL-3.0-only; see [LICENSE](LICENSE). The upstream Fabric metadata also contains an LGPLv3 label; this port follows the included license text and the public release listings for Riding Partners: Reforged.

Modification notice: JustHari01 modified this work on 2026-12-12 for Minecraft 1.21.1 and Fabric. The port updates the Java target and Fabric metadata, removes the Forge module from this Fabric-only distribution, adapts rear-seat positioning to the 1.21.1 passenger attachment API, and fixes the horse passenger-capacity check to inspect the vehicle. Modified source files include notices where their formats allow them; this README records the modifications to JSON metadata/configuration files.

## Verification status

The Fabric artifact compiles and packages locally. A Minecraft client/server gameplay test has not yet been completed.

AI disclosure: AI tools assisted with the 1.21.1 code adaptation, debugging, documentation, and creation of the replacement project icon; the icon is illustrative artwork and is not an in-game screenshot.
