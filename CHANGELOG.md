# Changelog
All notable changes to this project will be documented in this file.

## [26.2.0.4]

### Changed
* Ported to 26.4

## [26.2.0.3]

### Changed 
* Ported to 26.3

## [26.2.0.2]

### Added
- API for configuring `Post` actions that are the result of a successful growth action. This allows other mods to add their own growth actions to the mod.
  - By default, the mod supports 2 post actions, one for XP cost and one for item durability cost
  - The `PostActions`, although somewhat named poorly, can also have pre-checks that ensure a growth is possible. Say a user does not have enough XP, we can't punish the player for that, so instead we check if the player meets the requirements before attempting growth.
  - Post actions are still subject to a growth action being successful so random chance based on the config is still used
- XP config option for requiring XP to grow things

## [26.2.0.1]

### Changed
* Port to 26.2

## [26.1.1.1]

### Changes

- Ported to 26.1+
- We now require Nanite Library
  - Configs are now `json5` and better documented
  - If Nanite Library is not yet on Modrinth, you can get it from [CurseForge](https://www.curseforge.com/minecraft/mc-mods/nanite-library/files/all?page=1&pageSize=20&showAlphaFiles=hide)
- Migrated off of Architectury
- Migrated off of Cloth Config
- Requirements system has been reworked to be easier to understand and work with

## [21.11.0]

### Changed

- Ported to 1.21.11

## [21.10.0]

### Changed

- Ported to 1.21.10/9

## [21.6.0]

### Changed

- Ported to 1.21.6/7/8

## [21.5.0]

### Changed

- Ported to 1.21.5

## [21.4.0]

### Changed

- Ported to 1.21.4

## [21.2.0]

### Changed

- Ported to 1.21.2/3
- The config is now a .json5 file to support comments.

## [21.1.1]

### Added
* Key binding to enable/disable the squat to grow functionality.
  * Default key is `U` but can be changed in the controls menu.

## [21.01.0]

- 1.21.1 update

## [21.0.3]

- Updated neo and fabric
- Added short grass to the default config

## [21.0.2]

- Fixed neoforge version issue

## [21.0.1]

- Fixed neoforge crash

## [21.0.0]

- Ported to 1.21

## [6.0.1]

- Updated modloader versions

## [6.0.0]

- Ported to 1.20.4

## [5.2.0]

### Added

- An new action that allows the player to hold a grass block in their offhand to quickly squat to convert dirt to grass

### Fixed

- Fixed another crash causing clients to be disconnected from the server or crash in single player due to poor validation

### Changed

- Rewrote most of the mod to be more robust and extendable

## [5.1.1]

### Fixed

- Fixed an issue causing the mod to cause world crashes when using mods like canary.

## [5.1.0]

### Possibly breaking
- Build for NeoForge instead of Forge
  - Should still work on forge
- Refactored code

### Additions/Changes
- Added support for AE2 growth acceleratable blocks
- Added multiplier config option for sugarcane and ae2

## [5.0.4]

- Better sugar cane chances

## [5.0.3]

- Added config option requiring hoe to be held

## [5.0.1]
- Updated forge/fabric
- Use new build task

## [3.0.0]
- Ported to architectury (Forge and Fabric versions \o/)
