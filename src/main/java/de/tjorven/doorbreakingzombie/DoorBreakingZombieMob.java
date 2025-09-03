package de.tjorven.doorbreakingzombie;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.world.World;

public class DoorBreakingZombieMob extends ZombieEntity {
    public DoorBreakingZombieMob(EntityType<? extends ZombieEntity> entityType, World world) {
        super(entityType, world);
    }
}
