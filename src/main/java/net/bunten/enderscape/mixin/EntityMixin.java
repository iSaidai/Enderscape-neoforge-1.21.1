package net.bunten.enderscape.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.bunten.enderscape.EnderscapeConfig;
import net.bunten.enderscape.entity.rubblemite.Rubblemite;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.monster.Silverfish;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import net.bunten.enderscape.registry.EnderscapeAttributes;

@Mixin(Entity.class)
public class EntityMixin {

    @Unique
    private final Entity self = (Entity) (Object) this;

    @ModifyReturnValue(method = "getPickRadius", at = @At(value = "RETURN"))
    public float expandHitRange(float original) {
        float expanded = 0.35F;

        if (self instanceof Silverfish && EnderscapeConfig.getInstance().silverfishExpandHitRange) {
            return expanded;
        }
        if (self instanceof Endermite && EnderscapeConfig.getInstance().endermiteExpandHitRange) {
            return expanded;
        }
        if (self instanceof Rubblemite && EnderscapeConfig.getInstance().rubblemiteExpandHitRange) {
            return expanded;
        }

        return original;
    }

    @ModifyArg(method = "playCombinationStepSounds", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"), index = 1)
    private float Enderscape$playCombinationStepSoundsVolume(float original) {
        return Math.max(0, original * (float) EnderscapeAttributes.getStealthMultiplier((Entity) (Object) this));
    }

    @ModifyArg(method = "playStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"), index = 1)
    private float Enderscape$playStepSoundVolume(float original) {
        return Math.max(0, original * (float) EnderscapeAttributes.getStealthMultiplier((Entity) (Object) this));
    }

    @ModifyArg(method = "playMuffledStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"), index = 1)
    private float Enderscape$playMuffledStepSoundVolume(float original) {
        return Math.max(0, original * (float) EnderscapeAttributes.getStealthMultiplier((Entity) (Object) this));
    }
}
