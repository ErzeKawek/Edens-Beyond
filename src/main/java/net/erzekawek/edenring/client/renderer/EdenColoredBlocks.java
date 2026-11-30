package net.erzekawek.edenring.client.renderer;


import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.veyl.client.tint.GrassTintSource;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class EdenColoredBlocks {
    private EdenColoredBlocks() {}

    public static void register() {
        GrassTintSource.registerGrassTinted(
                EdenBlocks.ALAESPES,
                EdenBlocks.EDEN_GRASS_BLOCK
        );
    }
}
