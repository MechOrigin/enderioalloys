# Changelog (1.16.5)

## 1.16.5-1.1.0

### Fixed
- **Storage blocks now drop themselves when mined.** They had no loot tables before, so mining one destroyed it.
- **The config file is no longer empty.** `config/enderioalloys/config.toml` now has real, commented options (see below).
- Construction Alloy now has its ingot, nugget and storage block (the textures were there, the items weren't).

### Added
- Crafting recipes to convert nuggets <-> ingots <-> storage blocks for every alloy (on by default).
- Crafting recipes for all six gears: Wooden, Stone Compound, Infinity Bimetal, Energized Bimetal, Vibrant Bimetal and Dark Bimetal (on by default).
- Optional crafting-table recipes that make each alloy from vanilla materials (off by default).
- Optional Immersive Engineering Arc Furnace recipes for each alloy (off by default, only load when IE is installed).
- Forge tags so other mods and scripts can use the items: `forge:ingots/<alloy>`, `forge:nuggets/<alloy>`, `forge:storage_blocks/<alloy>` and `forge:gears/<gear>`.

### Config options
- `compactingRecipes` (default true): nugget/ingot/block recipes.
- `gearRecipes` (default true): gear recipes.
- `alloyCraftingRecipes` (default false): recipes that make alloys from raw materials.
- `immersiveEngineeringRecipes` (default false): IE Arc Furnace alloy recipes.

Recipe changes apply after a restart or `/reload`.

Source code is now on GitHub: https://github.com/MechOrigin/enderioalloys (branch `1.16.5`).
