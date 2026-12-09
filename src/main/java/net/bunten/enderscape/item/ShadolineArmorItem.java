package net.bunten.enderscape.item;

import net.bunten.enderscape.registry.EnderscapeItems;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class ShadolineArmorItem extends ArmorItem {

    public ShadolineArmorItem(Type type, Properties properties) {
        super(EnderscapeItems.SHADOLINE_ARMOR_MATERIAL, type, properties);
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers() {
        return ItemAttributeModifiers.EMPTY;
    }
}
