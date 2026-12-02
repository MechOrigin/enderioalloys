package com.secretasain.enderioalloys;

import com.secretasain.enderioalloys.config.ConfOptions;
import com.secretasain.enderioalloys.init.Blocks;
import com.secretasain.enderioalloys.init.Items;
import com.secretasain.enderioalloys.recipe.ConfigCondition;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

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

        modEventBus.addGenericListener(RecipeSerializer.class, this::registerRecipeConditions);
    }

    private void registerRecipeConditions(final RegistryEvent.Register<RecipeSerializer<?>> event) {
        CraftingHelper.register(ConfigCondition.Serializer.INSTANCE);
    }
}
