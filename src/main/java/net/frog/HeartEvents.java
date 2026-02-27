package net.frog;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.Set;


public class HeartEvents {

    static Set<Class<?>> bossSet = Set.of(
            WitherEntity.class,
            EnderDragonEntity.class,
            WardenEntity.class
    );

    static Set<Class<?>> hardSet = Set.of(
            BlazeEntity.class,
            WitherSkeletonEntity.class,
            ElderGuardianEntity.class,
            GhastEntity.class,
            GuardianEntity.class,
            PiglinBruteEntity.class,
            ShulkerEntity.class,
            BreezeEntity.class
    );

    static Set<Class<?>> weakSet = Set.of(
            SilverfishEntity.class,
            EndermiteEntity.class,
            SlimeEntity.class,
            CaveSpiderEntity.class
    );

    static void register(){
        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((world, killer, killed, damageSource) -> {
            if (killer instanceof ServerPlayerEntity player) {
                if (bossSet.contains(killed.getClass())) {
                    var attr = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                    if (attr != null) {
                        attr.setBaseValue(attr.getBaseValue() + 20);
                    }
                }
                else if (hardSet.contains(killed.getClass())){
                    var attr = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                    if (attr != null) {
                        attr.setBaseValue(attr.getBaseValue() + 6);
                    }
                }
                else if (weakSet.contains(killed.getClass())){
                    var attr = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                    if (attr != null) {
                        attr.setBaseValue(attr.getBaseValue() + 2);
                    }
                }
                else if (killed instanceof HostileEntity || killed instanceof IronGolemEntity) {
                    var attr = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                    if (attr != null) {
                        attr.setBaseValue(attr.getBaseValue() + 4);
                    }
                }
                else if (killed instanceof PassiveEntity) {
                    if(HeartHarvestConfig.passiveMobsGiveHearts){
                        var attr = player.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                        if (attr != null) {
                            attr.setBaseValue(attr.getBaseValue() + 1);
                        }
                    }
                }
            }
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {  //Health Reset
            if(HeartHarvestConfig.resetHealthOnDeath){
                if(!alive){
                    var cur = newPlayer.getAttributeInstance(EntityAttributes.MAX_HEALTH);
                    if(cur != null){
                        cur.setBaseValue(20);
                    }
                }
            }
        });
    }

}
