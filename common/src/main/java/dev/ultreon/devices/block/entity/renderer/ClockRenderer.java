package dev.ultreon.devices.block.entity.renderer;


import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.ultreon.devices.OmnixerioDevicesMod;
import dev.ultreon.devices.block.ClockBlock;
import dev.ultreon.devices.block.entity.ClockBlockEntity;
import dev.ultreon.devices.core.TaskBar;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;

import java.awt.*;
import java.util.Objects;

/**
 * @author MrCrayfish
 */
public record ClockRenderer(BlockEntityRendererProvider.Context context) implements BlockEntityRenderer<ClockBlockEntity> {
    private static final Quaternionf tmpQ = new Quaternionf();
    public static final float DEG2RAD = 0.017453292519943295f;

    @Override
    public void render(ClockBlockEntity blockEntity, float partialTick, @NotNull PoseStack pose, @NotNull MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BlockState state = Objects.requireNonNull(blockEntity.getLevel()).getBlockState(blockEntity.getBlockPos());
        if (state.getBlock() != blockEntity.getBlock())
            return;

        pose.pushPose();

        // region <RenderMain()>
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);

        pose.pushPose();
        renderDisplay(blockEntity, pose, bufferSource, state);
        pose.popPose();
        // endregion

        pose.popPose();
    }

    private static void renderDisplay(ClockBlockEntity blockEntity, @NotNull PoseStack pose, @NotNull MultiBufferSource bufferSource, BlockState state) {
        RenderSystem.depthMask(false);

        // region <Prepare()>
        pose.pushPose();
        pose.translate(0.5, 0.5, 0.5);
        pose.mulPose(state.getValue(ClockBlock.FACING).getRotation());
        pose.mulPose(tmpQ.identity().rotateY(180f * DEG2RAD));
        pose.translate(0, 0.232, -0.375);
        pose.pushPose();
        pose.scale(-0.02f, -0.02f, -0.02f);
        pose.mulPose(tmpQ.identity().rotateX((90) * DEG2RAD));
        // endregion

        Level level = blockEntity.getLevel();
        long dayTime = level != null ? level.getDayTime() : 0;
        String string = TaskBar.timeToString(dayTime);

        if (OmnixerioDevicesMod.getConfig().clock24h) {
            Minecraft.getInstance().font.drawInBatch(string, -Minecraft.getInstance().font.width(string) / 2f, -Minecraft.getInstance().font.lineHeight, Color.WHITE.getRGB(), false, pose.last().pose(), bufferSource, Font.DisplayMode.NORMAL, 0x00000000, 15728880);
        } else {
            pose.pushPose();
            pose.scale(0.6f, 0.6f, 1f);
            pose.translate(0.0f, -2.0f, 0.0f);
            Minecraft.getInstance().font.drawInBatch(string, -Minecraft.getInstance().font.width(string) / 2f, -Minecraft.getInstance().font.lineHeight, Color.WHITE.getRGB(), false, pose.last().pose(), bufferSource, Font.DisplayMode.NORMAL, 0x00000000, 15728880);
            pose.popPose();
        }
        pose.popPose();
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.depthMask(true);
        pose.popPose();
    }
}
