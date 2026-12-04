package net.erzekawek.edenring.client;

import net.erzekawek.edenring.client.renderer.BalloonMushroomPlacementPreview;
import net.erzekawek.edenring.client.renderer.BlockEntitiesRenderer;
import net.erzekawek.edenring.client.tint.EdenColoredBlocks;
import net.erzekawek.edenring.registry.EdenBlockEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.ChestRenderer;

public class EdenRingClient implements ClientModInitializer {

    public void onInitializeClient() {
        EdenColoredBlocks.register();
        BlockEntitiesRenderer.initialize();
        BalloonMushroomPlacementPreview.init();

        BlockEntityRenderers.register(EdenBlockEntities.CHEST, ChestRenderer::new);
    }
}
