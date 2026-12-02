# Changelog (1.20.1)

## 1.20.1-1.1.0

First release for Minecraft 1.20.1 (Forge 47.2.0+). Same content as 1.18.2-1.1.0:

- 17 alloys, each with an ingot, a nugget and a storage block. Blocks need an iron pickaxe and drop themselves when mined.
- 6 gears, plus EnderIO crystals, powders, skull components and nethercotta.
- Crafting recipes to convert nuggets <-> ingots <-> storage blocks (on by default).
- Crafting recipes for all six gears (on by default).
- Optional crafting-table recipes that make each alloy from vanilla materials (off by default).
- Optional Immersive Engineering Arc Furnace recipes for each alloy (off by default, only load when IE is installed).
- Forge tags: `forge:ingots/<alloy>`, `forge:nuggets/<alloy>`, `forge:storage_blocks/<alloy>` and `forge:gears/<gear>`.
- Own creative tab ("EnderIO Alloys").

### Config options (`config/enderioalloys/config.toml`)
- `compactingRecipes` (default true): nugget/ingot/block recipes.
- `gearRecipes` (default true): gear recipes.
- `alloyCraftingRecipes` (default false): recipes that make alloys from raw materials.
- `immersiveEngineeringRecipes` (default false): IE Arc Furnace alloy recipes.

Recipe changes apply after a restart or `/reload`.

Source code: https://github.com/MechOrigin/enderioalloys (branch `1.20.1`).
