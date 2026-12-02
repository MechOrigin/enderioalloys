package net.secretasain.enderioalloys;

import net.minecraft.item.crafting.IRecipeSerializer;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.secretasain.enderioalloys.config.ConfOptions;
import net.secretasain.enderioalloys.init.Blocks;
import net.secretasain.enderioalloys.init.Items;
import net.secretasain.enderioalloys.recipe.ConfigCondition;

@Mod(enderioalloys.MODID)
public class enderioalloys {

    public static final String MODID = "enderioalloys";

    public enderioalloys() {
        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ConfOptions.setup();

        Items.addItems();
        Blocks.addBlocks();
        Blocks.BLOCKS.register(modEventBus);
        Items.ITEMS.register(modEventBus);

        modEventBus.addGenericListener(IRecipeSerializer.class, this::registerRecipeConditions);
    }

    private void registerRecipeConditions(final RegistryEvent.Register<IRecipeSerializer<?>> event) {
        CraftingHelper.register(ConfigCondition.Serializer.INSTANCE);
    }
}
