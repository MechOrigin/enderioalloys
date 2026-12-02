package net.secretasain.enderioalloys.init;

import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.secretasain.enderioalloys.enderioalloys;

public final class Items {

    public static final DeferredRegister<Item> ITEMS = 
    DeferredRegister.create(ForgeRegistries.ITEMS, enderioalloys.MODID);

    @SuppressWarnings("unused")
    public static void addItem(String name, ItemGroup group) {

        RegistryObject<Item> modItems = ITEMS.register(
            name,
            () -> new Item(new Item.Properties().tab(group))
        );
    }

        // List of items
        public static void addItems() {
            addItem("item_alloy_ingot_conductive_iron", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_conductive_iron", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_crude_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_crude_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_crystalline_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_crystalline_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_crystalline_pink_slime", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_crystalline_pink_slime", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_dark_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_dark_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_electrical_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_electrical_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_end_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_end_steel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_energetic_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_energetic_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_energetic_silver", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_energetic_silver", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_melodic_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_melodic_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_pulsating_iron", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_pulsating_iron", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_redstone_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_redstone_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_soularium", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_soularium", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_stellar_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_stellar_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_vibrant_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_nugget_vibrant_alloy", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_alloy_ingot_vivid_alloy", ModTabGroups.MOD_ITEM_GROUP);
            //nugget registered below
            addItem("item_material_glazed_nether_brick", ModTabGroups.MOD_ITEM_GROUP); 

            addItem("item_material_gear_darksteel", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_gear_energized", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_gear_iron", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_gear_stone", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_gear_vibrant", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_gear_wood", ModTabGroups.MOD_ITEM_GROUP);

            addItem("item_material_weather_crystal", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_vibrant_crystal", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_pulsating_crystal", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_precient_crystal", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_ender_crystal", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_pulsating_powder", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_precient_powder", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_vibrant_powder", ModTabGroups.MOD_ITEM_GROUP);

            addItem("item_material_skull_zombie_electrode", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_skull_zombie_controller", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_skull_skeletal_contractor", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_skull_guardian_diode", ModTabGroups.MOD_ITEM_GROUP);
            addItem("item_material_skull_ender_resonator", ModTabGroups.MOD_ITEM_GROUP);
        }

        public static final RegistryObject<Item> item_alloy_nugget_vivid_alloy = ITEMS.register("item_alloy_nugget_vivid_alloy",
        ()-> new Item(new Item.Properties().tab(ModTabGroups.MOD_ITEM_GROUP)));
}
