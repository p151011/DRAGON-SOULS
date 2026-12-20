package com.dragonsouls.client.renderer;

import com.dragonsouls.client.model.GoldenDragonModel;
import com.dragonsouls.entity.GoldenDragonSpiritEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GoldenDragonSpiritRenderer extends MobRenderer<GoldenDragonSpiritEntity, GoldenDragonModel<GoldenDragonSpiritEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("dragonsouls", "textures/entity/golden_dragon.png");

    public GoldenDragonSpiritRenderer(EntityRendererProvider.Context context) {
        super(context, new GoldenDragonModel<>(context.bakeLayer(GoldenDragonModel.LAYER_LOCATION)), 1.2F);
    }

    @Override
    public ResourceLocation getTextureLocation(GoldenDragonSpiritEntity entity) {
        return TEXTURE;
    }
}
