package com.dragonsouls.event;

import com.dragonsouls.DragonSouls;
import com.dragonsouls.entity.GoldenDragonEntity;
import com.dragonsouls.entity.GoldenDragonSpiritEntity;
import com.dragonsouls.registry.DSEntities;
import com.dragonsouls.registry.DSItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DragonSouls.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DSModEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(DSEntities.GOLDEN_DRAGON.get(), GoldenDragonEntity.createAttributes().build());
        event.put(DSEntities.GOLDEN_DRAGON_SPIRIT.get(), GoldenDragonSpiritEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(DSItems.GOLDEN_DRAGON_SPAWN_EGG.get());
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(DSItems.SOUL_EXTRACTOR.get());
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(DSItems.GOLDEN_DRAGON_SOUL.get());
            event.accept(DSItems.SHADOW_DRAGON_SOUL.get());
            event.accept(DSItems.FROST_DRAGON_SOUL.get());
            event.accept(DSItems.INFERNO_DRAGON_SOUL.get());
            event.accept(DSItems.NATURE_DRAGON_SOUL.get());
            event.accept(DSItems.COSMIC_DRAGON_SOUL.get());
            event.accept(DSItems.GOD_DRAGON_SOUL.get());
        }
    }
}
