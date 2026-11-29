package net.erzekawek.edenring.client;

import net.erzekawek.edenring.client.renderer.BlockEntitiesRenderer;
import net.erzekawek.edenring.client.renderer.EdenColoredBlocks;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class EdenRingClient implements ClientModInitializer {

    public void onInitializeClient() {
        EdenColoredBlocks.register();
        BlockEntitiesRenderer.initialize();
    }
}
