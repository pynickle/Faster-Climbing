# Faster Climbing

[![CurseForge](https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/faster-climbing)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

**Faster Climbing** is a **_client-side_** Minecraft mod for **Fabric** and **NeoForge** that makes climbing ladders, vines, scaffolding, and other climbable blocks faster — the steeper you look in your climbing direction, the faster you climb.

> The climbing speed now depends on your viewpoint orientation. So you can actually make the climbing slower as well.

## Features

- **Viewpoint-based climbing speed** — extra climb speed scales with the sine of your pitch angle, so looking almost straight up or down climbs fastest, while looking nearly level gives almost no bonus.
- **Upward and downward can be enabled separately** — speed up climbing up, sliding down, both, or neither.
- **Configurable speed multiplier** — defaults to `2.0`, where a 30° pitch matches vanilla climbing speed; the in-game slider ranges from `1.0` to `30.0`.
- **Scaffolding support** — faster climbing on scaffolding can be toggled independently.
- **Vanilla crouch behaviour preserved** — crouching on a ladder or vines still holds you in place; the speed bonus only applies while you are not crouching there.

## How to use

Climb as usual — no new keybinds:

- **Climb up faster**: look up while holding forward (or jumping).
- **Descend faster**: look down without holding forward/backward.
- On **scaffolding**, the same pitch-based rules apply while `Enable Scaffolding` is on.

> This is a client-side mod, so you don't need to install it on the server — but it might be seen as cheating by the server, so be careful when using it in multiplayer.

## Supported Versions & Branches

Each Minecraft version lives on its own branch in this repository:

| Minecraft Version | Branch | Java | Loaders | Status |
| --- | --- | --- | --- | --- |
| `26.4` | `master` | Java 25 | Fabric, NeoForge | Active (Primary) |
| `26.3` | `26.3` | Java 25 | Fabric, NeoForge | Released as 5.0.0 |
| `26.2` | `26.2` | Java 25 | Fabric, NeoForge | Released as 4.0.0 |
| `26.1`–`26.1.2` | `26.1.2` | Java 25 | Fabric, NeoForge | Released as 3.0.0 |
| `1.21.11` | `1.21.11` | Java 21 | Fabric, NeoForge | Released as 2.0.0 |

## Configuration & Dependencies

- Almost every feature can be toggled and customized individually.
- **[YetAnotherConfigLib (YACL)](https://modrinth.com/mod/yacl)** is **required** on both loaders (Fabric: `yet_another_config_lib_v3 >= 3.9`; NeoForge: mandatory, client-side) — install it to configure all options visually in-game.
- Configuration is also stored in `config/faster_climbing.json` for direct editing.
- On Fabric, install **Mod Menu** to open the config screen from the mods list. On NeoForge, open it from the mods list config button.

| Option | Default | Description |
| --- | --- | --- |
| Enable Faster Upward | `true` | Whether to enable faster upward climbing. |
| Enable Faster Downward | `true` | Whether to enable faster downward climbing. |
| Speed Multiplier | `2.0` | Multiplied by the sine of your pitch angle; `2.0` corresponds to 30° for the original speed. Slider range `1.0`–`30.0`, step `0.5`. |
| Enable Scaffolding | `true` | Enjoy faster climbing on scaffolding. |

## Development & Building

- This branch (`master`) targets **Minecraft 26.4** on **Java 25** (Architectury multi-loader layout: `common`, `fabric`, `neoforge`; no Architectury API runtime dependency since 26.1, Gradle `9.9.3` pinned).
- Compile all modules:

```powershell
$env:JAVA_HOME = "<path-to-JDK-25>"
.\gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava
```

- Build the distributable jars (`fabric/build/libs/FasterClimbing-<version>.jar`, `neoforge/build/libs/FasterClimbing-<version>.jar`):

```powershell
.\gradlew :fabric:build :neoforge:build
```

- There is no automated test suite.
- Releases are automated with `semantic-release` (Bun) on every push to `master` and published to [CurseForge](https://www.curseforge.com/minecraft/mc-mods/faster-climbing/files). See `.github/workflows/release.yml` and `.releaserc.json`.

Found a bug or have a suggestion? Please open an issue on [GitHub](https://github.com/pynickle/Faster-Climbing/issues).

## License

MIT License. Copyright (c) 2025 ENC_Euphony. See [LICENSE](LICENSE) for details.

## Acknowledgements

- Configuration UI is provided by [YetAnotherConfigLib (YACL)](https://modrinth.com/mod/yacl).
