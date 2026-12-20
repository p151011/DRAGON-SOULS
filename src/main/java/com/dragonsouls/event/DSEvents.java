package com.dragonsouls.event;

import com.dragonsouls.DragonSouls;
import com.dragonsouls.entity.GoldenDragonEntity;
import com.dragonsouls.entity.GoldenDragonSpiritEntity;
import com.dragonsouls.registry.DSEntities;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DragonSouls.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class DSEvents {
    @SubscribeEvent
    public static void onGoldenDragonDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof GoldenDragonEntity dragon) || dragon.hasSpawnedSpirit()) {
            return;
        }
        if (dragon.level().isClientSide) {
            return;
        }

        event.setCanceled(true);
        dragon.markSpiritSpawned();

        GoldenDragonSpiritEntity spirit = DSEntities.GOLDEN_DRAGON_SPIRIT.get().create(dragon.level());
        if (spirit != null) {
            spirit.moveTo(dragon.getX(), dragon.getY() + 0.25D, dragon.getZ(), dragon.getYRot(), 0.0F);
            dragon.level().addFreshEntity(spirit);
        }
        dragon.discard();
    }
}
