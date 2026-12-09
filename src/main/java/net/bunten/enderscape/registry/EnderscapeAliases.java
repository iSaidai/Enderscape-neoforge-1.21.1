package net.bunten.enderscape.registry;

import net.bunten.enderscape.Enderscape;
import net.bunten.enderscape.item.component.RubbleShieldVariant;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = Enderscape.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class EnderscapeAliases {

    /** The four separate Rubble Shield items from older versions now map to the single Rubble Shield item. */
    @SubscribeEvent
    public static void onRegister(RegisterEvent event) {
        if (!event.getRegistryKey().equals(Registries.ITEM)) return;
        for (var variant : RubbleShieldVariant.VARIANTS) {
            BuiltInRegistries.ITEM.addAlias(Enderscape.id(variant.getPath() + "_rubble_shield"), Enderscape.id("rubble_shield"));
        }
    }
}
