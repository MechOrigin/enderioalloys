package com.secretasain.enderioalloys;

import com.secretasain.enderioalloys.config.ConfOptions;
import com.secretasain.enderioalloys.init.Blocks;
import com.secretasain.enderioalloys.init.Items;
import com.secretasain.enderioalloys.recipe.ConfigCondition;

import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

@Mod(EnderIOAlloys.MODID)
public class EnderIOAlloys {

    public static final String MODID = "enderioalloys";

    public EnderIOAlloys() {
        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ConfOptions.setup();

        Items.addItems();
        Blocks.addBlocks();
        Blocks.BLOCKS.register(modEventBus);
        Items.ITEMS.register(modEventBus);
        Items.TABS.register(modEventBus);

        modEventBus.addListener(this::registerRecipeConditions);
    }

    private void registerRecipeConditions(final RegisterEvent event) {
        if (event.getRegistryKey().equals(ForgeRegistries.Keys.RECIPE_SERIALIZERS)) {
            CraftingHelper.register(ConfigCondition.Serializer.INSTANCE);
        }
    }
}
