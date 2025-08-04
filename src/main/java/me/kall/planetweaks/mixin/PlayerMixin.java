package me.kall.planetweaks.mixin;

import me.kall.planetweaks.api.IEntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {
    protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "wantsToStopRiding", at = @At("RETURN"), cancellable = true)
    private void onCheckStopRiding(CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue()) {
            Entity vehicle = this.getVehicle();
            if (vehicle == null) return;
            if (((IEntityType)vehicle.getType()).planeTweaks$listed() && this.level().isEmptyBlock(vehicle.blockPosition().below())) {
                cir.setReturnValue(false);
            }
        }
    }
}
