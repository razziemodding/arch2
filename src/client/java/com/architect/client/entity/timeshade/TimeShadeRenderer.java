package com.architect.client.entity.timeshade;

import com.architect.ArchTrials;
import com.architect.client.entity.ModModelLayerLocations;
import com.architect.entity.custom.TimeShadeEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class TimeShadeRenderer extends EntityRenderer<TimeShadeEntity, TimeShadeRenderState> {
    private static final Identifier TEXTURE = ArchTrials.id("textures/entity/timeshade.png");
    private final TimeShadeModel model;

    public TimeShadeRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new TimeShadeModel(context.bakeLayer(ModModelLayerLocations.TIME_SHADE));
    }

    @Override
    public TimeShadeRenderState createRenderState() {
        return new TimeShadeRenderState();
    }

    @Override
    public void submit(TimeShadeRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {

        poseStack.pushPose();
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        submitNodeCollector.submitModel(
                this.model,
                state,
                poseStack,
                RenderTypes.entityTranslucent(TEXTURE),
                state.lightCoords,
                OverlayTexture.NO_OVERLAY,
                state.outlineColor
        );

        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }


}
