package dev.ultreon.devices.block.entity.model;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.ultreon.devices.OmnixerioDevicesMod;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class PaperModel extends Model {
    public static final ResourceLocation TEXTURE = OmnixerioDevicesMod.id("textures/block/paper.png");
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(OmnixerioDevicesMod.id("paper_model"), "main");
    private final ModelPart root;
    private final ModelPart main;

    public PaperModel(ModelPart pRoot) {
        super(RenderType::entitySolid);
        this.root = pRoot;
        this.main = pRoot.getChild("main");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        partdefinition.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 0).addBox(0, 0, 0, 22, 30, 1), PartPose.offset(0f, 0f, 0f));
        return LayerDefinition.create(meshdefinition, 256, 256);
    }

    public ModelPart getMain() {
        return main;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        RenderSystem.setShaderTexture(0, TEXTURE);
        this.root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}
