package net.secretasain.enderioalloys.init;

import java.util.function.Supplier;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.secretasain.enderioalloys.enderioalloys;

public final class ModTabGroups
{
    public static final ItemGroup MOD_ITEM_GROUP =
            new ModTabGroup(enderioalloys.MODID, () -> new ItemStack(Items.item_alloy_nugget_vivid_alloy.get()));

    public static final class ModTabGroup extends ItemGroup
    {
        @Nonnull
        private final Supplier<ItemStack> iconSupplier;

        /**
         * @param name  String: mod id
         * @param iconSupplier
         */
        public ModTabGroup(@Nonnull final String name, @Nonnull final Supplier<ItemStack> iconSupplier)
        {
            super(name);
            this.iconSupplier = iconSupplier;
        }

        @Override
        @Nonnull
        public ItemStack makeIcon() {
            return iconSupplier.get();
        }
    } // end ModTabGroup()

} // end class ModTabGroups
