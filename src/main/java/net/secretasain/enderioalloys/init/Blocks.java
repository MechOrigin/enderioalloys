package net.secretasain.enderioalloys.init;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialColor;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.secretasain.enderioalloys.enderioalloys;

public final class Blocks {
    
    public static final DeferredRegister<Block> BLOCKS = 
    DeferredRegister.create(ForgeRegistries.BLOCKS, enderioalloys.MODID);
    
    @SuppressWarnings("unused")
    public static void addBlock(String name, Material material) {
        RegistryObject<Block> modBlocks = BLOCKS.register(
            name,
            () -> new Block(Block.Properties.of(material,
            MaterialColor.TERRACOTTA_GRAY)
            .strength(10.0F, 22.0F).requiresCorrectToolForDrops()
            .harvestTool(ToolType.PICKAXE).harvestLevel(0))
        );
    }

        // List of blocks
        public static void addBlocks() {
            addBlock("block_alloy_conductive_iron", Material.METAL);
            addBlock("block_alloy_crude_steel", Material.METAL);
            addBlock("block_alloy_crystalline_alloy", Material.METAL);
            addBlock("block_alloy_crystalline_pink_slime", Material.METAL);
            addBlock("block_alloy_dark_steel", Material.METAL);
            addBlock("block_alloy_electrical_steel", Material.METAL);
            addBlock("block_alloy_end_steel", Material.METAL);
            addBlock("block_alloy_energetic_alloy", Material.METAL);
            addBlock("block_alloy_energetic_silver", Material.METAL);
            addBlock("block_alloy_melodic_alloy", Material.METAL);
            addBlock("block_alloy_pulsating_iron", Material.METAL);
            addBlock("block_alloy_redstone_alloy", Material.METAL);
            addBlock("block_alloy_soularium", Material.METAL);
            addBlock("block_alloy_stellar_alloy", Material.METAL);
            addBlock("block_alloy_vibrant_alloy", Material.METAL);
            addBlock("block_alloy_vivid_alloy", Material.METAL);
        }
}
