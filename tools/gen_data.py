"""Generate EnderIO Alloys data files (tags, loot tables, recipes).

Usage: python gen_data.py <src/main/resources dir> <118|116>
"""
import json, os, shutil, sys

RES = sys.argv[1]
VER = sys.argv[2]
NS = "enderioalloys"
DATA = os.path.join(RES, "data")

ALLOYS = [
    "conductive_iron", "construction_alloy", "crude_steel", "crystalline_alloy",
    "crystalline_pink_slime", "dark_steel", "electrical_steel", "end_steel",
    "energetic_alloy", "energetic_silver", "melodic_alloy", "pulsating_iron",
    "redstone_alloy", "soularium", "stellar_alloy", "vibrant_alloy", "vivid_alloy",
]

GEARS = {
    # item suffix: forge tag name
    "wood": "wood",
    "stone": "stone",
    "iron": "infinity_bimetal",
    "energized": "energized_bimetal",
    "vibrant": "vibrant_bimetal",
    "darksteel": "dark_bimetal",
}


def t(tag):
    return {"tag": tag}


def i(item):
    return {"item": item}


# Alloy "make" recipes. Inputs are rough stand-ins for EnderIO's Alloy Smelter
# recipes, using only vanilla/forge-tagged materials. Off by default (config).
ALLOY_INPUTS = {
    "conductive_iron": [t("forge:ingots/iron"), t("forge:dusts/redstone")],
    "construction_alloy": [t("forge:ingots/iron"), t("forge:cobblestone"), i("minecraft:clay_ball")],
    "crude_steel": [t("forge:ingots/iron"), i("minecraft:clay_ball"), i("minecraft:flint")],
    "crystalline_alloy": [t("forge:ingots/gold"), t("forge:gems/emerald"), t("forge:gems/diamond")],
    "crystalline_pink_slime": [t("forge:ingots/crystalline_alloy"), t("forge:slimeballs"), i("minecraft:pink_dye")],
    "dark_steel": [t("forge:ingots/iron"), t("minecraft:coals"), t("forge:obsidian")],
    "electrical_steel": [t("forge:ingots/iron"), t("minecraft:coals"), t("forge:sand")],
    "end_steel": [t("forge:ingots/dark_steel"), t("forge:end_stones"), t("forge:obsidian")],
    "energetic_alloy": [t("forge:ingots/gold"), t("forge:dusts/redstone"), t("forge:dusts/glowstone")],
    "energetic_silver": [t("forge:ingots/silver"), t("forge:dusts/redstone"), t("forge:dusts/glowstone")],
    "melodic_alloy": [t("forge:ingots/end_steel"), i("minecraft:popped_chorus_fruit")],
    "pulsating_iron": [t("forge:ingots/iron"), t("forge:ender_pearls")],
    "redstone_alloy": [t("forge:dusts/redstone"), t("forge:dusts/redstone"), t("forge:sand")],
    "soularium": [t("forge:ingots/gold"), i("minecraft:soul_sand")],
    "stellar_alloy": [t("forge:ingots/melodic_alloy"), t("forge:nether_stars"), t("forge:end_stones")],
    "vibrant_alloy": [t("forge:ingots/energetic_alloy"), t("forge:ender_pearls")],
    "vivid_alloy": [t("forge:ingots/energetic_silver"), t("forge:ender_pearls")],
}

GEAR_RECIPES = {
    "wood": (" S |S S| S ", {"S": t("forge:rods/wooden")}),
    "stone": (" C |CGC| C ", {"C": t("forge:cobblestone"), "G": i(f"{NS}:item_material_gear_wood")}),
    "iron": (" I |IGI| I ", {"I": t("forge:ingots/iron"), "G": i(f"{NS}:item_material_gear_stone")}),
    "energized": (" I |IGI| I ", {"I": t("forge:ingots/energetic_alloy"), "G": i(f"{NS}:item_material_gear_iron")}),
    "vibrant": (" I |IGI| I ", {"I": t("forge:ingots/vibrant_alloy"), "G": i(f"{NS}:item_material_gear_energized")}),
    "darksteel": (" I |IGI| I ", {"I": t("forge:ingots/dark_steel"), "G": i(f"{NS}:item_material_gear_iron")}),
}


def cfg(option):
    return {"type": f"{NS}:config", "option": option}


def write(rel, obj):
    path = os.path.join(DATA, rel)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", newline="\n") as f:
        json.dump(obj, f, indent=2)
        f.write("\n")


def tag(rel, values):
    write(rel, {"replace": False, "values": values})


def block(a): return f"{NS}:block_alloy_{a}"
def ingot(a): return f"{NS}:item_alloy_ingot_{a}"
def nugget(a): return f"{NS}:item_alloy_nugget_{a}"


# Start clean so removed files don't linger.
for sub in (f"{NS}", "forge", "minecraft"):
    shutil.rmtree(os.path.join(DATA, sub), ignore_errors=True)

blocks = [block(a) for a in ALLOYS]

# --- Block tags -------------------------------------------------------------
if VER == "118":
    tag("minecraft/tags/blocks/mineable/pickaxe.json", blocks)
    tag("minecraft/tags/blocks/needs_iron_tool.json", blocks)
for a in ALLOYS:
    tag(f"forge/tags/blocks/storage_blocks/{a}.json", [block(a)])
tag("forge/tags/blocks/storage_blocks.json", [f"#forge:storage_blocks/{a}" for a in ALLOYS])

# --- Item tags --------------------------------------------------------------
for a in ALLOYS:
    tag(f"forge/tags/items/ingots/{a}.json", [ingot(a)])
    tag(f"forge/tags/items/nuggets/{a}.json", [nugget(a)])
    tag(f"forge/tags/items/storage_blocks/{a}.json", [block(a)])
tag("forge/tags/items/ingots.json", [f"#forge:ingots/{a}" for a in ALLOYS])
tag("forge/tags/items/nuggets.json", [f"#forge:nuggets/{a}" for a in ALLOYS])
tag("forge/tags/items/storage_blocks.json", [f"#forge:storage_blocks/{a}" for a in ALLOYS])
for g, name in GEARS.items():
    tag(f"forge/tags/items/gears/{name}.json", [f"{NS}:item_material_gear_{g}"])
tag("forge/tags/items/gears.json", [f"#forge:gears/{n}" for n in GEARS.values()])

# --- Loot tables: every storage block drops itself ----------------------------
for a in ALLOYS:
    write(f"{NS}/loot_tables/blocks/block_alloy_{a}.json", {
        "type": "minecraft:block",
        "pools": [{
            "rolls": 1,
            "entries": [{"type": "minecraft:item", "name": block(a)}],
            "conditions": [{"condition": "minecraft:survives_explosion"}],
        }],
    })

# --- Recipes ------------------------------------------------------------------
R = f"{NS}/recipes"
for a in ALLOYS:
    c = [cfg("compacting_recipes")]
    write(f"{R}/compacting/{a}_block_from_ingots.json", {
        "type": "minecraft:crafting_shaped", "conditions": c, "group": f"{NS}:storage_blocks",
        "pattern": ["###", "###", "###"], "key": {"#": t(f"forge:ingots/{a}")},
        "result": {"item": block(a)},
    })
    write(f"{R}/compacting/{a}_ingots_from_block.json", {
        "type": "minecraft:crafting_shapeless", "conditions": c, "group": f"{NS}:ingots",
        "ingredients": [t(f"forge:storage_blocks/{a}")],
        "result": {"item": ingot(a), "count": 9},
    })
    write(f"{R}/compacting/{a}_ingot_from_nuggets.json", {
        "type": "minecraft:crafting_shaped", "conditions": c, "group": f"{NS}:ingots",
        "pattern": ["###", "###", "###"], "key": {"#": t(f"forge:nuggets/{a}")},
        "result": {"item": ingot(a)},
    })
    write(f"{R}/compacting/{a}_nuggets_from_ingot.json", {
        "type": "minecraft:crafting_shapeless", "conditions": c, "group": f"{NS}:nuggets",
        "ingredients": [t(f"forge:ingots/{a}")],
        "result": {"item": nugget(a), "count": 9},
    })

for g, (pattern, key) in GEAR_RECIPES.items():
    write(f"{R}/gears/gear_{g}.json", {
        "type": "minecraft:crafting_shaped", "conditions": [cfg("gear_recipes")],
        "group": f"{NS}:gears", "pattern": pattern.split("|"), "key": key,
        "result": {"item": f"{NS}:item_material_gear_{g}"},
    })


def tag_conditions(inputs):
    """Skip a recipe when a modded tag it needs (e.g. silver) is empty."""
    conds = []
    for ing in inputs:
        name = ing.get("tag", "")
        if name.startswith("forge:ingots/") and name.split("/")[1] not in ALLOYS + ["iron", "gold"]:
            conds.append({"type": "forge:not", "value": {"type": "forge:tag_empty", "tag": name}})
    return conds


for a, inputs in ALLOY_INPUTS.items():
    write(f"{R}/alloying/crafting/{a}.json", {
        "type": "minecraft:crafting_shapeless",
        "conditions": [cfg("alloy_crafting_recipes")] + tag_conditions(inputs),
        "group": f"{NS}:alloying", "ingredients": inputs,
        "result": {"item": ingot(a)},
    })
    write(f"{R}/alloying/arc_furnace/{a}.json", {
        "type": "immersiveengineering:arc_furnace",
        "conditions": [{"type": "forge:mod_loaded", "modid": "immersiveengineering"},
                       cfg("immersive_engineering_recipes")] + tag_conditions(inputs),
        "input": inputs[0], "additives": inputs[1:],
        "results": [{"item": ingot(a)}],
        "time": 100, "energy": 51200,
    })

print("ok", sum(len(fs) for _, _, fs in os.walk(DATA)), "data files")
