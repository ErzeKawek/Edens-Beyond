package net.erzekawek.edenring.blocks;

import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.veyl.utils.AllPurposeUtility;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Collections;
import java.util.List;

public class AquatusOuterLeavesBlock extends Block {

    private static final VoxelShape TOP_SHAPE = box(1, 8, 1, 15, 16, 15);

    public AquatusOuterLeavesBlock(Properties props) {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION).randomTicks().setId(props.blockId()));
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader world,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction directionToNeighbour,
            BlockPos neighbourPos,
            BlockState neighbourState,
            RandomSource random
    ) {
        BlockPos above = pos.above();
        if (!world.getBlockState(above).isFaceSturdy(world, above, Direction.DOWN)) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        return AllPurposeUtility.RANDOM.nextInt(4) == 0 ? Collections.singletonList(new ItemStack(EdenBlocks.AQUATUS_SAPLING)) : Collections.EMPTY_LIST;
    }

    @Override
    @SuppressWarnings("deprecation")
    public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext ePos) {
        return TOP_SHAPE;
    }

    private boolean canReplace(BlockState state) {
        return state.is(Blocks.DIRT) || state.getBlock() instanceof GrassBlock;
    }
}
