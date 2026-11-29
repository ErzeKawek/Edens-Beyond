package net.erzekawek.edenring.blocks;

import net.erzekawek.veyl.utils.AllPurposeUtility;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.VoxelShape;

public class AquatusRootsBlock extends Block {

    private static final VoxelShape TOP_SHAPE = box(1, 8, 1, 15, 16, 15);
    public static final BooleanProperty UP = BlockStateProperties.UP;

    public AquatusRootsBlock(Properties props) {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.DANDELION).randomTicks());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateManager) {
        stateManager.add(UP);
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction directionToNeighbour,
            BlockPos neighbourPos,
            BlockState neighbourState,
            RandomSource random
    ) {
        BlockPos above = pos.above();
        if (state.getValue(UP)) {
            if (!level.getBlockState(above).isFaceSturdy(level, above, Direction.DOWN)) {
                return Blocks.AIR.defaultBlockState();
            }
            return state;
        }
        BlockPos below = pos.below();
        if (!level.getBlockState(above).isFaceSturdy(level, above, Direction.DOWN)
                || !level.getBlockState(below).isFaceSturdy(level, below, Direction.UP)) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource randomSource) {
        if (state.getValue(UP)) {
            return;
        }
        int px = pos.getX() + AllPurposeUtility.randRange(-4, 4, randomSource);
        int pz = pos.getZ() + AllPurposeUtility.randRange(-4, 4, randomSource);
        BlockPos repPos = new BlockPos(px, pos.getY() - 1, pz);
        if (canReplace(level.getBlockState(repPos))) {
            level.setBlockAndUpdate(repPos, randomSource.nextInt(4) == 0 ? Blocks.GRAVEL.defaultBlockState() : Blocks.SAND.defaultBlockState());
        }
    }

    private boolean canReplace(BlockState state) {
        return state.is(Blocks.DIRT) || state.getBlock() instanceof GrassBlock;
    }
}
