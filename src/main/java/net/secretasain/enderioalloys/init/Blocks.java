package net.secretasain.enderioalloys.init;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.secretasain.enderioalloys.enderioalloys;

public final class Blocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, enderioalloys.MODID);

    private Blocks() {}

    public static RegistryObject<Block> addBlock(String name) {
        RegistryObject<Block> block = BLOCKS.register(name, () -> new Block(
                Block.Properties.of(Material.METAL, MaterialColor.TERRACOTTA_GRAY)
                        .strength(10.0F, 22.0F)
                        .requiresCorrectToolForDrops()
                        .harvestTool(ToolType.PICKAXE)
                        .harvestLevel(0)));
        Items.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().tab(ModTabGroups.MOD_ITEM_GROUP)));
        return block;
    }

    /** One storage block per alloy. */
    public static void addBlocks() {
        for (String alloy : Items.ALLOYS) {
            addBlock("block_alloy_" + alloy);
        }
    }
}
