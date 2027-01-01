package com.benbenlaw.utility.block.entity.renderer;

import com.benbenlaw.utility.block.entity.ItemCollectorBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;

import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.neoforge.client.CustomBlockOutlineRenderer;

public class CollectorPreviewRender implements CustomBlockOutlineRenderer {

    private final Camera camera;

    public CollectorPreviewRender(Camera camera) {
        this.camera = camera;
    }

    @Override
    public boolean render(BlockOutlineRenderState renderState, SubmitNodeCollector collector, PoseStack poseStack, LevelRenderState levelRenderState) {

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || ClientRenderState.get() == null) return false;

        BlockPos pos = ClientRenderState.get();
        BlockEntity be = mc.level.getBlockEntity(pos);

        if (!(be instanceof ItemCollectorBlockEntity itemCollector)) return false;

        AABB box = itemCollector.createArea();

        double camX = camera.position().x;
        double camY = camera.position().y;
        double camZ = camera.position().z;

        AABB shifted = box.move(-camX, -camY, -camZ);

        collector.submitShapeOutline(poseStack, Shapes.create(shifted), RenderTypes.lines(),
                ARGB.colorFromFloat(0.4F, 0, 1, 0), 2F, false);

        return false;
    }
}