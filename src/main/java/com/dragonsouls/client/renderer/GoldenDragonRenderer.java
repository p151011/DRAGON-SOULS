package com.dragonsouls.client.renderer;

import com.dragonsouls.client.model.GoldenDragonModel;
import com.dragonsouls.entity.GoldenDragonEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GoldenDragonRenderer extends MobRenderer<GoldenDragonEntity, GoldenDragonModel<GoldenDragonEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("dragonsouls", "textures/entity/golden_dragon.png");

    public GoldenDragonRenderer(EntityRendererProvider.Context context) {
        super(context, new GoldenDragonModel<>(context.bakeLayer(GoldenDragonModel.LAYER_LOCATION)), 1.6F);
    }

    @Override
    public ResourceLocation getTextureLocation(GoldenDragonEntity entity) {
        return TEXTURE;
    }
}
