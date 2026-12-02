package com.secretasain.enderioalloys.init;

import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.secretasain.enderioalloys.EnderIOAlloys;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public final class Blocks {
    
    public static final DeferredRegister<net.minecraft.world.level.block.Block> BLOCKS = 
    DeferredRegister.create(ForgeRegistries.BLOCKS, EnderIOAlloys.MODID);
    
    @SuppressWarnings("unused")
    public static void addBlock(String name, net.minecraft.world.level.material.Material material) {
        net.minecraftforge.registries.RegistryObject<net.minecraft.world.level.block.Block> modBlocks = 
        BLOCKS.register(name, () -> new net.minecraft.world.level.block.Block(
            Block.Properties.copy(net.minecraft.world.level.block.Blocks.IRON_BLOCK)
            /*net.minecraft.world.level.block.state.BlockBehaviour.Properties.of(*/
            .strength(10.0F, 22.0F)
            .requiresCorrectToolForDrops()
            .destroyTime(1.0F)
            )

        );
        /*BLOCKS.register(
            name,
            () -> new Block(Block.Properties.of(material,
            MaterialColor.TERRACOTTA_GRAY)
            .strength(10.0F, 22.0F).requiresCorrectToolForDrops()
            .harvestTool(ToolType.PICKAXE).harvestLevel(0))
        );*/
    }

        // List of blocks
        public static void addBlocks() {
            addBlock("block_alloy_conductive_iron", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_crude_steel", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_crystalline_alloy", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_crystalline_pink_slime", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_dark_steel", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_electrical_steel", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_end_steel", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_energetic_alloy", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_energetic_silver", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_melodic_alloy", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_pulsating_iron", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_redstone_alloy", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_soularium", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_stellar_alloy", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_vibrant_alloy", net.minecraft.world.level.material.Material.METAL);
            addBlock("block_alloy_vivid_alloy", net.minecraft.world.level.material.Material.METAL);
        }

        
    // automatically creates items for all your blocks
    // you could do it manually instead by registering BlockItems in your ItemInit class
    @SubscribeEvent
    public static void onRegisterItems(final RegistryEvent.Register<Item> event) {
        final IForgeRegistry<Item> registry = event.getRegistry();

        // for each block we registered above...
        BLOCKS.getEntries().stream().map(RegistryObject::get).forEach( (block) -> {
            // make an item properties object that puts it in your creative tab
            final Item.Properties properties = new Item.Properties().tab(CreativeModeTab.TAB_MATERIALS);

            // make a block item that places the block
            // note, if you have a special block that needs a custom implementation for the BlockItem, just add an if statement here
            final BlockItem blockItem = new BlockItem(block, properties);

            // register the block item with the same name as the block
            blockItem.setRegistryName(block.getRegistryName());
            registry.register(blockItem);
        });
    }
}
