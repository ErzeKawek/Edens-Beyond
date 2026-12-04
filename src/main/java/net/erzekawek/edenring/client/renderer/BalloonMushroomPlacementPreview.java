package net.erzekawek.edenring.client.renderer;

import net.erzekawek.edenring.item.BalloonMushroomBlockItem;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.BlockHitResult;

public final class BalloonMushroomPlacementPreview {
    private static final int PINK = 0xFFFF69B4; // ARGB

    private BalloonMushroomPlacementPreview() {

    }

    public static void init() {
        LevelExtractionEvents.END_EXTRACTION.register(context -> {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            if (player == null || mc.level == null) return;

            for (InteractionHand hand : InteractionHand.values()) {
                ItemStack stack = player.getItemInHand(hand);
                if (!(stack.getItem() instanceof BalloonMushroomBlockItem)) continue;

                BlockHitResult hit = BalloonMushroomBlockItem.findTarget(mc.level, player);
                if (hit == null) return;

                BlockPlaceContext placeContext = new BlockPlaceContext(player, hand, stack, hit);
                if (!placeContext.canPlace()) return;

                Gizmos.cuboid(placeContext.getClickedPos(), GizmoStyle.stroke(PINK));
                return;
            }
        });
    }
}
