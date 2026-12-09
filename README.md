# Always Eat

[![CurseForge](https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/always-eat)
[![Modrinth](https://img.shields.io/badge/Modrinth-1bd96a?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/always-eat)

**Always Eat** is a lightweight Minecraft mod for **Fabric** and **NeoForge** that lets you eat food in survival mode even when your hunger bar is completely full.

Never get caught unable to eat for saturation or food effects just because your hunger bar is topped off.

## Supported Versions & Branches

| Minecraft Version | Branch | Java | Loaders | Status |
| --- | --- | --- | --- | --- |
| `26.4` | `master` | Java 25 | Fabric, NeoForge | Active (Primary) |
| `26.3` | `26.3` | Java 25 | Fabric, NeoForge | Previous |
| `26.2` | `26.2` | Java 25 | Fabric, NeoForge | Previous |
| `26.1.2` | `26.1.2` | Java 25 | Fabric, NeoForge | Previous |
| `1.21.1` | `1.21.1` | Java 21 | Fabric, NeoForge | Legacy |

> Older branches (`1.21.6`, `1.21.7`, `1.21.11`) are archived on their respective version branches.

## Installation & Requirements

- **Environment**: Required on both **client** and **server** (singleplayer works out of the box).
- **Fabric**: Requires [Fabric Loader](https://fabricmc.net/) (`>=0.20.1` on `26.4`). No Fabric API required.
- **NeoForge**: Requires [NeoForge](https://neoforged.net/) (`>=26.4-beta` on `26.4`).

## Excluding Specific Items

Modpack authors and players can exclude specific food items from full-hunger eating via the data-driven item tag `#always_eat:blacklist` (`data/always_eat/tags/item/blacklist.json`). Items in this tag fall back to vanilla eating rules.

## Development & Building

- This branch (`master`) targets **Minecraft 26.4** on **Java 25** (Architectury multi-loader layout: `common`, `fabric`, `neoforge`).
- Compile all modules and run unit tests:

```bash
./gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava :common:test
```

- Build release JARs for Fabric and NeoForge:

```bash
./gradlew :fabric:build :neoforge:build
```

## Feedback & Issues

Found a bug or have a suggestion? Open an issue on [GitHub Issues](https://github.com/pynickle/Always-Eat/issues) or join the [Discord](https://discord.gg/J2TwHucyzk).

## License

Licensed under the [MIT License](LICENSE).
