package net.secretasain.enderioalloys.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.secretasain.enderioalloys.enderioalloys;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLPaths;

/**
 * Common config, saved to config/enderioalloys/config.toml.
 *
 * Every option controls a group of recipes. Recipes are data, so changes apply
 * after a restart or a /reload.
 */
public final class ConfOptions {

    public static final ForgeConfigSpec COMMON_CONFIG;

    public static final ForgeConfigSpec.BooleanValue COMPACTING_RECIPES;
    public static final ForgeConfigSpec.BooleanValue GEAR_RECIPES;
    public static final ForgeConfigSpec.BooleanValue ALLOY_CRAFTING_RECIPES;
    public static final ForgeConfigSpec.BooleanValue IMMERSIVE_ENGINEERING_RECIPES;

    private static final Logger LOGGER = LogManager.getLogger();

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment(
                "EnderIO Alloys recipe settings.",
                "This mod is made for modpack makers, so recipes that create alloys from raw",
                "materials are OFF by default. Turn them on here, or add your own with KubeJS,",
                "CraftTweaker or a datapack. Changes apply after a restart or /reload.")
                .push("recipes");

        COMPACTING_RECIPES = builder
                .comment("Crafting recipes to convert between nuggets, ingots and storage blocks",
                        "(9 nuggets <-> 1 ingot, 9 ingots <-> 1 block).")
                .define("compactingRecipes", true);

        GEAR_RECIPES = builder
                .comment("Crafting recipes for the six gears (wood, stone, infinity, energized, vibrant, dark).",
                        "The bimetal gears need alloy ingots, so they only matter once you have alloys.")
                .define("gearRecipes", true);

        ALLOY_CRAFTING_RECIPES = builder
                .comment("Shapeless crafting-table recipes that MAKE alloy ingots from vanilla materials",
                        "(e.g. iron + redstone = conductive iron). Handy for packs without an alloy machine.")
                .define("alloyCraftingRecipes", false);

        IMMERSIVE_ENGINEERING_RECIPES = builder
                .comment("Arc Furnace recipes that make the alloys. Only loads when Immersive Engineering is installed.")
                .define("immersiveEngineeringRecipes", false);

        builder.pop();
        COMMON_CONFIG = builder.build();
    }

    private ConfOptions() {}

    public static void setup() {
        Path dir = FMLPaths.CONFIGDIR.get().resolve(enderioalloys.MODID);
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            LOGGER.error("Failed to create config directory {}", dir, e);
        }
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, COMMON_CONFIG,
                enderioalloys.MODID + "/config.toml");
    }

    /** Looks up a boolean option by the name used in recipe JSON conditions. */
    public static boolean isEnabled(String option) {
        switch (option) {
            case "compacting_recipes": return COMPACTING_RECIPES.get();
            case "gear_recipes": return GEAR_RECIPES.get();
            case "alloy_crafting_recipes": return ALLOY_CRAFTING_RECIPES.get();
            case "immersive_engineering_recipes": return IMMERSIVE_ENGINEERING_RECIPES.get();
            default:
                LOGGER.warn("Unknown EnderIO Alloys config option in recipe condition: {}", option);
                return false;
        }
    }
}
