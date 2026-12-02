package com.secretasain.enderioalloys.config;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.ConfigValue;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent.Loading;
import net.minecraftforge.fml.event.config.ModConfigEvent.Reloading;
import net.minecraftforge.fml.loading.FMLPaths;

public class ConfOptions {

    public static final ForgeConfigSpec COMMON_CONFIG;
    private static final ForgeConfigSpec.Builder COMMON_BUILDER = new ForgeConfigSpec.Builder();

    public static Path configPath;
    private static final Logger LOGGER = LogManager.getLogger();

    static {
        init(COMMON_BUILDER);
        COMMON_CONFIG = COMMON_BUILDER.build();
    }

    public static ForgeConfigSpec.ConfigValue<String> spawnDimension;
    public static ConfigValue<Double> setX;
    public static ConfigValue<Double> setY;
    public static ConfigValue<Double> setZ;

    public static void init(ForgeConfigSpec.Builder builder) {
             /*   
        builder.comment("Configuration settings");

        .comment("Change initial spawn settings. Settings such as spawnDimension has to be modid:dimension. (javd:void, minecraft:overworld)")
        .push("initial-spawn-settings");
        spawnDimension = builder
        .comment("The dimension the islands will be generated in.")
        .worldRestart()
        .define("spawn.dimension", "javd:void", String.class::isInstance);
        setX = builder
        .comment("The decimal value in which you will spawn on X-axis. [default: 1.5]")
        .worldRestart()
        .define("setX", 1.5D);
        setY = builder
        .comment("The decimal value in which you will spawn on Y-axis. [default: 69.0]")
        .worldRestart()
        .define("setY", 69.0D);
        setZ = builder
        .comment("The decimal value in which you will spawn on Z-axis. [default: 1.5]")
        .worldRestart()
        .define("setZ", 1.5D);

        builder.pop();
                */
    }

    public static void setup() {
        configPath = Paths.get(FMLPaths.CONFIGDIR.get().toAbsolutePath().toString(), "enderioalloys");
        try {
            Files.createDirectory(configPath);
        } catch (FileAlreadyExistsException e) {
            LOGGER.info("Config directory " + "enderioalloys" + " already exists. Skip creating.");
        } catch (IOException e) {
            LOGGER.error("Failed to create " + "enderioalloys" + " config directory", e);
        }

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, COMMON_CONFIG, "enderioalloys" + "/config.toml");
    }

    @SubscribeEvent
    public static void onLoad(final Loading configEvent) {
    LOGGER.info("Loaded enderIOAlloys config file {}", configEvent);
    }

    @SubscribeEvent
    public static void onFileChange(final Reloading configEvent) {
    LOGGER.error("enderIOAlloys config just got changed on the file system!", configEvent);
    }

}
