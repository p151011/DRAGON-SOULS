package com.dragonsouls.client;

import com.dragonsouls.DragonSouls;
import com.dragonsouls.client.model.GoldenDragonModel;
import com.dragonsouls.client.renderer.GoldenDragonRenderer;
import com.dragonsouls.client.renderer.GoldenDragonSpiritRenderer;
import com.dragonsouls.registry.DSEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DragonSouls.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class DSClientEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GoldenDragonModel.LAYER_LOCATION, GoldenDragonModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DSEntities.GOLDEN_DRAGON.get(), GoldenDragonRenderer::new);
        event.registerEntityRenderer(DSEntities.GOLDEN_DRAGON_SPIRIT.get(), GoldenDragonSpiritRenderer::new);
    }
}
