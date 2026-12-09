package net.bunten.enderscape.registry;

import net.bunten.enderscape.Enderscape;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.bunten.enderscape.registry.tag.EnderscapeEntityTags;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;

public class EnderscapeAttributes {

    public static final Holder<Attribute> STEALTH = RegistryHelper.registerForHolder(BuiltInRegistries.ATTRIBUTE, Enderscape.id("stealth"), () -> new RangedAttribute("attribute.enderscape.stealth", 1, 0, 2).setSyncable(true));

    public static final Holder<Attribute> BACKSTAB_DAMAGE = RegistryHelper.registerForHolder(BuiltInRegistries.ATTRIBUTE, Enderscape.id("backstab_damage"), () -> new RangedAttribute("attribute.enderscape.backstab_damage", 0, 0, 2048).setSyncable(true));

    public static final int BACKSTAB_ANGLE = 110;

    public static double getBackstabDamage(Entity entity) {
        if (entity instanceof LivingEntity living) {
            AttributeInstance instance = living.getAttribute(BACKSTAB_DAMAGE);
            return instance != null ? instance.getValue() : 0.0;
        }
        return 0.0;
    }

    /** True when the attacker is behind the victim (outside a 110 degree cone in front of it). */
    public static boolean isBackstab(Vec3 attackerPos, Entity victim) {
        if (victim.getType().is(EnderscapeEntityTags.IGNORES_BACKSTAB_DAMAGE)) return false;
        Vec3 toAttacker = new Vec3(attackerPos.x - victim.getX(), 0, attackerPos.z - victim.getZ());
        if (toAttacker.lengthSqr() < 1.0E-7) return false;
        Vec3 facing = victim.calculateViewVector(0.0F, victim.getYHeadRot());
        facing = new Vec3(facing.x, 0, facing.z).normalize();
        return Math.acos(Math.max(-1.0, Math.min(1.0, toAttacker.normalize().dot(facing)))) > Math.toRadians(BACKSTAB_ANGLE);
    }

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
                if (!event.has(type, BACKSTAB_DAMAGE)) event.add(type, BACKSTAB_DAMAGE);
            });
        }
    }
}
