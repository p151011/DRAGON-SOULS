package com.dragonsouls.registry;

import com.dragonsouls.DragonSouls;
import com.dragonsouls.entity.GoldenDragonEntity;
import com.dragonsouls.entity.GoldenDragonSpiritEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class DSEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DragonSouls.MOD_ID);

    public static final RegistryObject<EntityType<GoldenDragonEntity>> GOLDEN_DRAGON =
            ENTITIES.register("golden_dragon", () -> EntityType.Builder
                    .of(GoldenDragonEntity::new, MobCategory.MONSTER)
                    .sized(3.2F, 2.8F)
                    .clientTrackingRange(10)
                    .updateInterval(2)
                    .build("golden_dragon"));

    public static final RegistryObject<EntityType<GoldenDragonSpiritEntity>> GOLDEN_DRAGON_SPIRIT =
            ENTITIES.register("golden_dragon_spirit", () -> EntityType.Builder
                    .of(GoldenDragonSpiritEntity::new, MobCategory.MISC)
                    .sized(2.4F, 2.2F)
                    .clientTrackingRange(10)
                    .updateInterval(10)
                    .build("golden_dragon_spirit"));

    private DSEntities() {}
}
