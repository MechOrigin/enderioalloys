package com.secretasain.enderioalloys.init;

import com.secretasain.enderioalloys.EnderIOAlloys;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class Items {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EnderIOAlloys.MODID);

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EnderIOAlloys.MODID);

    /** Every alloy gets an ingot, a nugget and a storage block. */
    public static final String[] ALLOYS = {
            "conductive_iron", "construction_alloy", "crude_steel", "crystalline_alloy",
            "crystalline_pink_slime", "dark_steel", "electrical_steel", "end_steel",
            "energetic_alloy", "energetic_silver", "melodic_alloy", "pulsating_iron",
            "redstone_alloy", "soularium", "stellar_alloy", "vibrant_alloy", "vivid_alloy"
    };

    private static final String[] MATERIALS = {
            "item_material_glazed_nether_brick",
            "item_material_gear_wood", "item_material_gear_stone", "item_material_gear_iron",
            "item_material_gear_energized", "item_material_gear_vibrant", "item_material_gear_darksteel",
            "item_material_weather_crystal", "item_material_vibrant_crystal", "item_material_pulsating_crystal",
            "item_material_precient_crystal", "item_material_ender_crystal",
            "item_material_pulsating_powder", "item_material_precient_powder", "item_material_vibrant_powder",
            "item_material_skull_zombie_electrode", "item_material_skull_zombie_controller",
            "item_material_skull_skeletal_contractor", "item_material_skull_guardian_diode",
            "item_material_skull_ender_resonator"
    };

    private static RegistryObject<Item> icon;

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register(EnderIOAlloys.MODID,
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + EnderIOAlloys.MODID))
                    .icon(() -> new ItemStack(icon.get()))
                    .displayItems((params, output) ->
                            ITEMS.getEntries().forEach(item -> output.accept(item.get())))
                    .build());

    private Items() {}

    public static RegistryObject<Item> addItem(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    public static void addItems() {
        for (String alloy : ALLOYS) {
            RegistryObject<Item> ingot = addItem("item_alloy_ingot_" + alloy);
            addItem("item_alloy_nugget_" + alloy);
            if (alloy.equals("vibrant_alloy")) {
                icon = ingot;
            }
        }
        for (String material : MATERIALS) {
            addItem(material);
        }
    }
}
