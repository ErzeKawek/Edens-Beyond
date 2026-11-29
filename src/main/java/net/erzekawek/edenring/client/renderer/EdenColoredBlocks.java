package net.erzekawek.edenring.client.renderer;

import java.util.List;

import net.erzekawek.edenring.client.tint.GrassTintSource;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.world.level.block.Block;

@Environment(EnvType.CLIENT)
public final class EdenColoredBlocks {
    private EdenColoredBlocks() {}

    public static void register() {
        registerGrassTinted(
                EdenBlocks.ALAESPES,
                EdenBlocks.EDEN_GRASS_BLOCK
        );
    }

    private static void registerGrassTinted(Block... blocks) {
        BlockColorRegistry.register(List.of(GrassTintSource.INSTANCE), blocks);
    }
}
