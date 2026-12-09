package net.bunten.enderscape.item;

import net.minecraft.world.item.Item;

public class DaggerItem extends Item {

    public DaggerItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getEnchantmentValue() {
        return 15;
    }
}
