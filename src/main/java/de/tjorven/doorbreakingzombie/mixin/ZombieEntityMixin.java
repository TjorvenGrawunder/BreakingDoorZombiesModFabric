package de.tjorven.doorbreakingzombie.mixin;

import net.minecraft.entity.ai.goal.BreakDoorGoal;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.world.Difficulty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Predicate;

@Mixin(ZombieEntity.class)
public abstract class ZombieEntityMixin {

    @Unique
    private final ZombieEntity self = (ZombieEntity) (Object) this;

    @Inject(at = @At("TAIL"), method = "<init>*")
    private void constructorInject(CallbackInfo info) {
        self.setCanBreakDoors(true);
    }
}
