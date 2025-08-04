package me.kall.planetweaks.mixin;

import me.kall.planetweaks.api.IEntityType;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityType.class)
public class EntityTypeMixin implements IEntityType {
    @Unique private boolean planeTweaks$listed;

    @Override
    public boolean planeTweaks$listed() {
        return this.planeTweaks$listed;
    }

    @Override
    public void planeTweaks$setListed(boolean listed) {
        this.planeTweaks$listed = listed;
    }
}
