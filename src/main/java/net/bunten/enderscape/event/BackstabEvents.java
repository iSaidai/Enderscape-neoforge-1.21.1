package net.bunten.enderscape.event;

import net.bunten.enderscape.Enderscape;
import net.bunten.enderscape.registry.EnderscapeAttributes;
import net.bunten.enderscape.registry.EnderscapeItemSounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = Enderscape.MOD_ID)
public class BackstabEvents {

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        if (!(event.getSource().getDirectEntity() instanceof LivingEntity attacker)) return;
        if (!(attacker.level() instanceof ServerLevel level)) return;

        double bonus = EnderscapeAttributes.getBackstabDamage(attacker);
        if (bonus <= 0 || !EnderscapeAttributes.isBackstab(attacker.position(), event.getEntity())) return;

        event.setAmount((float) (event.getAmount() + bonus));
        level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), EnderscapeItemSounds.DAGGER_BACKSTAB.get(), attacker.getSoundSource(), 1.0F, 1.0F);
    }
}
