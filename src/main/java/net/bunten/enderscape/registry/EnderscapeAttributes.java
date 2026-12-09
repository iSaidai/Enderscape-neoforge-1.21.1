package net.bunten.enderscape.registry;

import net.bunten.enderscape.Enderscape;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;

public class EnderscapeAttributes {

    public static final Holder<Attribute> STEALTH = RegistryHelper.registerForHolder(BuiltInRegistries.ATTRIBUTE, Enderscape.id("stealth"), () -> new RangedAttribute("attribute.enderscape.stealth", 1, 0, 2).setSyncable(true));

    public static double getStealthValue(Entity entity) {
        if (entity instanceof LivingEntity living) {
            AttributeInstance instance = living.getAttribute(STEALTH);
            return instance != null ? instance.getValue() : 1.0;
        }
        return 1.0;
    }

    /** 1.0 with no stealth gear, 0.3 with a full set of Shadoline armor. */
    public static double getStealthMultiplier(Entity entity) {
        return 2 - getStealthValue(entity);
    }

    @EventBusSubscriber(modid = Enderscape.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
    public static class Events {
        @SubscribeEvent
        public static void addToLivingEntities(EntityAttributeModificationEvent event) {
            event.getTypes().forEach(type -> {
                if (!event.has(type, STEALTH)) event.add(type, STEALTH);
            });
        }
    }
}
