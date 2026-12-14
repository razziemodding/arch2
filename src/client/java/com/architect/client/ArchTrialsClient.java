package com.architect.client;

import com.architect.client.entity.ModModelLayerLocations;
import com.architect.client.entity.timeshade.TimeShadeModel;
import com.architect.client.entity.timeshade.TimeShadeRenderer;
import com.architect.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class ArchTrialsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.TIME_SHADE, TimeShadeModel::createBodyLayer);
		EntityRenderers.register(ModEntities.TIMESHADE, TimeShadeRenderer::new);
	}
}