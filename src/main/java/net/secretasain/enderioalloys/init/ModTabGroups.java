package net.secretasain.enderioalloys.init;

import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.secretasain.enderioalloys.enderioalloys;

public final class ModTabGroups {

    public static final ItemGroup MOD_ITEM_GROUP = new ItemGroup(enderioalloys.MODID) {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(Items.icon.get());
        }
    };

    private ModTabGroups() {}
}
