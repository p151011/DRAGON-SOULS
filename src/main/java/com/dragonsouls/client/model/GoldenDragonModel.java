package com.dragonsouls.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.util.Mth;

public class GoldenDragonModel<T extends LivingEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation("dragonsouls", "golden_dragon"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart tail;

    public GoldenDragonModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-7.0F, -6.0F, -11.0F, 14.0F, 12.0F, 22.0F)
                        .texOffs(0, 35).addBox(-5.0F, 5.0F, -8.0F, 10.0F, 3.0F, 16.0F),
                PartPose.offset(0.0F, 12.0F, 0.0F));

        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-5.0F, -4.0F, -8.0F, 10.0F, 8.0F, 9.0F)
                        .texOffs(38, 0).addBox(-3.0F, -2.0F, -13.0F, 6.0F, 4.0F, 6.0F)
                        .texOffs(40, 12).addBox(-4.0F, -7.0F, -2.0F, 2.0F, 4.0F, 3.0F)
                        .addBox(2.0F, -7.0F, -2.0F, 2.0F, 4.0F, 3.0F),
                PartPose.offset(0.0F, 9.0F, -13.0F));

        root.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(0, 52)
                        .addBox(0.0F, 0.0F, -2.0F, 15.0F, 1.0F, 19.0F)
                        .texOffs(0, 52).addBox(10.0F, 1.0F, 2.0F, 9.0F, 1.0F, 13.0F),
                PartPose.offset(6.0F, 7.0F, -4.0F));

        root.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(0, 52)
                        .addBox(-15.0F, 0.0F, -2.0F, 15.0F, 1.0F, 19.0F)
                        .texOffs(0, 52).addBox(-19.0F, 1.0F, 2.0F, 9.0F, 1.0F, 13.0F),
                PartPose.offset(-6.0F, 7.0F, -4.0F));

        root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(38, 18)
                        .addBox(-3.0F, -2.0F, 0.0F, 6.0F, 5.0F, 12.0F)
                        .texOffs(38, 36).addBox(-2.0F, -1.5F, 10.0F, 4.0F, 4.0F, 10.0F)
                        .texOffs(38, 50).addBox(-1.0F, -1.0F, 19.0F, 2.0F, 3.0F, 9.0F),
                PartPose.offset(0.0F, 14.0F, 10.0F));

        for (int i = 0; i < 4; i++) {
            float x = i % 2 == 0 ? -5.0F : 5.0F;
            float z = i < 2 ? -7.0F : 6.0F;
            root.addOrReplaceChild("leg_" + i,
                    CubeListBuilder.create().texOffs(48, 0)
                            .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F),
                    PartPose.offset(x, 16.0F, z));
        }

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        head.yRot = netHeadYaw * ((float)Math.PI / 180F);
        head.xRot = headPitch * ((float)Math.PI / 180F);
        float flap = Mth.sin(ageInTicks * 0.35F) * 0.55F;
        leftWing.zRot = flap;
        rightWing.zRot = -flap;
        tail.yRot = Mth.sin(ageInTicks * 0.12F) * 0.18F;
        body.xRot = Mth.sin(ageInTicks * 0.08F) * 0.025F;
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
