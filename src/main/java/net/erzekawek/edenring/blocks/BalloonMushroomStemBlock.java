package net.erzekawek.edenring.blocks;

import com.google.common.collect.Maps;
import net.erzekawek.edenring.EdenRing;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.erzekawek.edenring.blocks.EdenBlockProperties.*;

import java.util.Map;

public class BalloonMushroomStemBlock extends Block {
    public static final EnumProperty<BalloonMushroomStemState> BALLOON_MUSHROOM_STEM = EdenBlockProperties.BALLOON_MUSHROOM_STEM;
    private static final Map<BalloonMushroomStemState, Identifier> MODELS = Maps.newEnumMap(BalloonMushroomStemState.class);
    private static final Map<BalloonMushroomStemState, VoxelShape> SHAPES = Maps.newEnumMap(BalloonMushroomStemState.class);

    public BalloonMushroomStemBlock(Properties settings) {
        super(BlockBehaviour.Properties.ofFullCopy(Blocks.MUSHROOM_STEM).noOcclusion().isSuffocating(Blocks::never).isViewBlocking((state, level, pos, pos2) -> false).setId(settings.blockId()));
        registerDefaultState(stateDefinition.any().setValue(BALLOON_MUSHROOM_STEM, BalloonMushroomStemState.UP));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateManager) {
        stateManager.add(BALLOON_MUSHROOM_STEM);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState blockState = this.defaultBlockState();

        Direction.Axis axis = ctx.getClickedFace().getAxis();
        switch (axis) {
            case X: return blockState.setValue(BALLOON_MUSHROOM_STEM, BalloonMushroomStemState.EAST_WEST);
            case Z: return blockState.setValue(BALLOON_MUSHROOM_STEM, BalloonMushroomStemState.NORTH_SOUTH);
            case Y: return blockState.setValue(BALLOON_MUSHROOM_STEM, BalloonMushroomStemState.UP);
        }

        return blockState;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter view, BlockPos pos, CollisionContext ePos) {
        VoxelShape shape = SHAPES.get(state.getValue(BALLOON_MUSHROOM_STEM));
        return shape == null ? Shapes.block() : shape;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        BalloonMushroomStemState shape = blockState.getValue(BALLOON_MUSHROOM_STEM);
        if (shape == BalloonMushroomStemState.UP || shape == BalloonMushroomStemState.NORTH_SOUTH || shape == BalloonMushroomStemState.EAST_WEST) {
            return SHAPES.get(shape);
        }
        return Shapes.empty();
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        BalloonMushroomStemState stem = state.getValue(BALLOON_MUSHROOM_STEM);
        if (stem == BalloonMushroomStemState.FUR) {
            BlockPos sidePos = pos.above();
            return world.getBlockState(sidePos).isFaceSturdy(world, sidePos, Direction.DOWN);
        }
        if (stem == BalloonMushroomStemState.THIN || stem == BalloonMushroomStemState.THIN_TOP) {
            BlockPos below = pos.below();
            BlockState belowState = world.getBlockState(below);
            if (belowState.is(this) || belowState.getBlock() instanceof MycoticLanternBlock || belowState.isFaceSturdy(world, below, Direction.UP)) {
                below = pos.above();
                belowState = world.getBlockState(below);
                if (belowState.is(this) || belowState.isFaceSturdy(world, below, Direction.DOWN)) {
                    return true;
                }
            }
            return false;
        }
        return true;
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
        if (!canSurvive(state, level, pos)) {
            if (level instanceof LevelAccessor accessor
                    && level.getBlockState(pos.above()).is(EdenBlocks.BALLOON_MUSHROOM_BLOCK)
                    && !level.getBlockState(pos.above(2)).is(EdenBlocks.BALLOON_MUSHROOM_BLOCK)) {
                accessor.removeBlock(pos.above(), true);
            }
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }

    @Override
    public boolean propagatesSkylightDown(BlockState blockState) {
        return blockState.getFluidState().isEmpty();
    }

    static {
        SHAPES.put(BalloonMushroomStemState.UP, Block.box(4, 0, 4, 12, 16, 12));
        SHAPES.put(BalloonMushroomStemState.NORTH_SOUTH, Block.box(4, 4, 0, 12, 12, 16));
        SHAPES.put(BalloonMushroomStemState.EAST_WEST, Block.box(0, 4, 4, 16, 12, 12));
        SHAPES.put(BalloonMushroomStemState.THIN, Block.box(7, 0, 7, 9, 16, 9));
        SHAPES.put(BalloonMushroomStemState.THIN_TOP, Block.box(2, 0, 2, 14, 16, 14));
        SHAPES.put(BalloonMushroomStemState.FUR, Block.box(0, 7, 0, 16, 16, 16));

        MODELS.put(BalloonMushroomStemState.UP, EdenRing.of("block/balloon_mushroom_stem"));
        MODELS.put(BalloonMushroomStemState.NORTH_SOUTH, EdenRing.of("block/balloon_mushroom_stem"));
        MODELS.put(BalloonMushroomStemState.EAST_WEST, EdenRing.of("block/balloon_mushroom_stem"));
        MODELS.put(BalloonMushroomStemState.THIN, EdenRing.of("block/balloon_mushroom_stem_thin"));
        MODELS.put(BalloonMushroomStemState.THIN_TOP, EdenRing.of("block/balloon_mushroom_stem_top"));
        MODELS.put(BalloonMushroomStemState.FUR, EdenRing.of("block/balloon_mushroom_fur"));
    }
}
