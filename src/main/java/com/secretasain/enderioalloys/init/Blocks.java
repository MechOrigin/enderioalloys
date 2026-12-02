package com.secretasain.enderioalloys.init;

import com.secretasain.enderioalloys.EnderIOAlloys;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class Blocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, EnderIOAlloys.MODID);

    private Blocks() {}

    public static RegistryObject<Block> addBlock(String name) {
        RegistryObject<Block> block = BLOCKS.register(name, () -> new Block(
                BlockBehaviour.Properties.copy(net.minecraft.world.level.block.Blocks.IRON_BLOCK)
                        .strength(1.0F, 22.0F)
                        .requiresCorrectToolForDrops()));
        Items.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(Items.TAB)));
        return block;
    }

    /** One storage block per alloy. Mining needs an iron pickaxe (see data/minecraft/tags). */
    public static void addBlocks() {
        for (String alloy : Items.ALLOYS) {
            addBlock("block_alloy_" + alloy);
        }
    }
}
