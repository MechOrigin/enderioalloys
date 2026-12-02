package com.secretasain.enderioalloys.recipe;

import com.google.gson.JsonObject;
import com.secretasain.enderioalloys.EnderIOAlloys;
import com.secretasain.enderioalloys.config.ConfOptions;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.IConditionSerializer;

/**
 * Recipe condition that checks a config option:
 * {@code {"type": "enderioalloys:config", "option": "compacting_recipes"}}
 */
public final class ConfigCondition implements ICondition {

    public static final ResourceLocation ID = new ResourceLocation(EnderIOAlloys.MODID, "config");

    private final String option;

    public ConfigCondition(String option) {
        this.option = option;
    }

    @Override
    public ResourceLocation getID() {
        return ID;
    }

    @Override
    public boolean test(IContext context) {
        return ConfOptions.isEnabled(option);
    }

    @Override
    @SuppressWarnings("removal")
    public boolean test() {
        return ConfOptions.isEnabled(option);
    }

    public static final class Serializer implements IConditionSerializer<ConfigCondition> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public void write(JsonObject json, ConfigCondition value) {
            json.addProperty("option", value.option);
        }

        @Override
        public ConfigCondition read(JsonObject json) {
            return new ConfigCondition(GsonHelper.getAsString(json, "option"));
        }

        @Override
        public ResourceLocation getID() {
            return ID;
        }
    }
}
