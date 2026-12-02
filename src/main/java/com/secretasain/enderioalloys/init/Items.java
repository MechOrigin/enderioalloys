package com.secretasain.enderioalloys.init;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import com.secretasain.enderioalloys.EnderIOAlloys;

public final class Items {

    public static final DeferredRegister<net.minecraft.world.item.Item> ITEMS = 
    DeferredRegister.create(ForgeRegistries.ITEMS, EnderIOAlloys.MODID);

    @SuppressWarnings("unused")
    public static void addItem(String name, net.minecraft.world.item.CreativeModeTab group) {

        net.minecraftforge.registries.RegistryObject<net.minecraft.world.item.Item> modItems = ITEMS.register(
            name, () -> new net.minecraft.world.item.Item(
                new net.minecraft.world.item.Item.Properties().tab(group)
            ));
        /*
        RegistryObject<Item> modItems = ITEMS.register(
            name,
            () -> new Item(new Item.Properties().tab(group))
        );*/
    }

        // List of items
        public static void addItems() {
            addItem("item_alloy_ingot_conductive_iron", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_conductive_iron", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_crude_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_crude_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_crystalline_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_crystalline_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_crystalline_pink_slime", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_crystalline_pink_slime", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_dark_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_dark_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_electrical_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_electrical_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_end_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_end_steel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_energetic_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_energetic_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_energetic_silver", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_energetic_silver", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_melodic_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_melodic_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_pulsating_iron", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_pulsating_iron", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_redstone_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_redstone_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_soularium", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_soularium", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_stellar_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_stellar_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_vibrant_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_nugget_vibrant_alloy", CreativeModeTab.TAB_MATERIALS);
            addItem("item_alloy_ingot_vivid_alloy", CreativeModeTab.TAB_MATERIALS);
            //nugget registered below
            addItem("item_material_glazed_nether_brick", CreativeModeTab.TAB_MATERIALS); 

            addItem("item_material_gear_darksteel", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_gear_energized", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_gear_iron", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_gear_stone", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_gear_vibrant", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_gear_wood", CreativeModeTab.TAB_MATERIALS);

            addItem("item_material_weather_crystal", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_vibrant_crystal", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_pulsating_crystal", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_precient_crystal", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_ender_crystal", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_pulsating_powder", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_precient_powder", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_vibrant_powder", CreativeModeTab.TAB_MATERIALS);

            addItem("item_material_skull_zombie_electrode", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_skull_zombie_controller", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_skull_skeletal_contractor", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_skull_guardian_diode", CreativeModeTab.TAB_MATERIALS);
            addItem("item_material_skull_ender_resonator", CreativeModeTab.TAB_MATERIALS);
        }
        /* 
        public static final net.minecraftforge.registries.RegistryObject<net.minecraft.world.item.Item> item_alloy_nugget_vivid_alloy = ITEMS.register("item_alloy_nugget_vivid_alloy",
        ()-> new Item(new Item.Properties().tab(CreativeModeTab.TAB_MATERIALS)));*/
}
