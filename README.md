# TameAll

[![Build](https://github.com/riqvip/tameall/actions/workflows/build.yml/badge.svg)](https://github.com/riqvip/tameall/actions/workflows/build.yml)

TameAll is a Fabric mod for Minecraft Java 26.4 that turns eligible living
creatures into persistent, configurable companions while keeping their original
entity, equipment, variant, and name.

## Screenshots

| Companion controls | Movement and combat |
|:--:|:--:|
| ![Companion overview](docs/images/companion-overview.png) | ![Movement controls](docs/images/companion-movement.png) |

| Collection | Abilities |
|:--:|:--:|
| ![Collection controls](docs/images/companion-collection.png) | ![Ability controls](docs/images/companion-abilities.png) |

| Companion inventory | Target editor |
|:--:|:--:|
| ![Companion inventory](docs/images/companion-inventory.png) | ![Target editor](docs/images/target-editor.png) |

| Companion roster | Riding |
|:--:|:--:|
| ![Companion roster](docs/images/companion-roster.png) | ![Companion riding](docs/images/companion-riding.png) |

| Item textures |
|:--:|
| ![TameAll item textures](docs/images/items.png) |

## Features

- Bond eligible creatures with Golden Wheat or the chance-based Gilded Wheat.
- Vanilla taming stays separate: naturally tamed wolves, cats, parrots,
  nautiluses, and horse-family mobs cannot also be bonded with Golden Wheat,
  and a Golden Wheat companion cannot be natively tamed afterward.
- Manage movement, combat stance, operating area, protection abilities, item
  collection, equipment, cargo, and nametags from dark-themed screens.
- Use Passive, Assist, or Defend Area behavior with include and exclude target
  groups, entity types, and tags.
- Recall existing companions with the Companion Whistle, including companions
  that are currently unloaded when they can be found.
- Preserve bond state, equipment, cargo, target selections, and roster records
  across saves and entity conversions.
- Keep the original entity and its behavior identity while making its actions
  owner-aware and configurable.
- Ride bonded pets with a saddle by default. Permission level 2 can waive the
  saddle requirement per pet. Ground, hopping, flying, aquatic, amphibious,
  and stationary profiles use the pet's movement attributes and effects; native
  mount controls remain native.
  Mounted attacks are off by default and use the pet's normal melee, ranged, and
  special attack goals when enabled without allowing pursuit or autonomous
  steering. Companion inventory titles use the pet name or localized species
  name, while the saddle, chest, and offhand empty-slot outlines remain visible.
  Press the normal inventory key (E by default) while mounted to open the
  ridden companion's inventory. Cargo requires an equipped chest, trapped chest,
  barrel, or shulker box by default; permission level 2 can waive that per pet.
  Shulker cargo stays packed in the shulker when it is removed.
- Movement controls scroll when the minimized window cannot fit every option.

## Requirements

- Minecraft Java 26.4 or 26.4.1
- Fabric Loader 0.20.1 or newer
- Fabric API for your Minecraft version

## Building and testing

Use Java 25 and run Gradle through the included wrapper:

```text
./gradlew build                # compiles, runs server tests, writes build/libs/
./gradlew runClientGameTest    # client tests
```

Contributor and agent notes are in [AGENTS.md](AGENTS.md).

## Versions and releases

TameAll supports only the latest Minecraft release. Releases are stable
[SemVer](https://semver.org/) versions published on the
[releases page](https://github.com/riqvip/tameall/releases). For Minecraft 26.2,
use [0.2.0](https://github.com/riqvip/tameall/releases/tag/v0.2.0), which gets no
further updates.

## License

TameAll is licensed under the [Mozilla Public License 2.0](LICENSE).
