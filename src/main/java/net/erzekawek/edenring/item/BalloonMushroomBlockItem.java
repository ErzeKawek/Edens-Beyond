package net.erzekawek.edenring.item;

import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipBlockStateContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class BalloonMushroomBlockItem extends BlockItem {
    public BalloonMushroomBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    public static BlockHitResult findTarget(Level level, Player player) {
        Vec3 vec = new Vec3(0, 0, 1)
                .xRot(-player.getXRot() * Mth.DEG_TO_RAD)
                .yRot(-player.getYHeadRot() * Mth.DEG_TO_RAD);
        BlockHitResult hit = level.isBlockInLine(new ClipBlockStateContext(
                player.getEyePosition(),
                player.getEyePosition().add(vec.scale(4.9)),
                state -> state.isAir()
        ));
        return hit.getType() == HitResult.Type.MISS ? null : hit;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        BlockHitResult hit = findTarget(level, player);
        if (hit == null) {
            return InteractionResult.PASS;
        }

        ItemStack stack = player.getItemInHand(hand);
        return this.place(new BlockPlaceContext(player, hand, stack, hit));
    }
}
