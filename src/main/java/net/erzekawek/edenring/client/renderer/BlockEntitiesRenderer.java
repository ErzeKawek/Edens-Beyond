package net.erzekawek.edenring.client.renderer;

import net.erzekawek.edenring.registry.EdenBlockEntities;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.ShelfRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;

public class BlockEntitiesRenderer {

    public static void initialize() {
        BlockEntityRenderers.register(
                EdenBlockEntities.SIGN,
                StandingSignRenderer::new
        );
        BlockEntityRenderers.register(
                EdenBlockEntities.HANGING_SIGN,
                HangingSignRenderer::new
        );
        BlockEntityRenderers.register(
                EdenBlockEntities.SHELF,
                ShelfRenderer::new
        );
    }
}
