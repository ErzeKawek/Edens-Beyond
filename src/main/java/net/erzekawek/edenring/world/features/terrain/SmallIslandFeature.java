package net.erzekawek.edenring.world.features.terrain;

import com.mojang.serialization.MapCodec;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.veyl.utils.AllPurposeUtility;
import net.erzekawek.veyl.utils.block.PlacementHelper;
import net.erzekawek.veyl.utils.feature.VeylFeatureUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

public class SmallIslandFeature implements Feature {

    public SmallIslandFeature() {
    }

    public static final MapCodec<SmallIslandFeature> CODEC = MapCodec.unit(
            SmallIslandFeature::new
    );

    @Override
    public MapCodec<SmallIslandFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(
            final WorldGenLevel level,
            final ChunkGenerator chunkGenerator,
            final RandomSource random,
            final BlockPos center
    ) {
        if (VeylFeatureUtils.getYOnSurface(level, center.getX(), center.getZ()) > 0) {
            return false;
        }

        int size = AllPurposeUtility.randRange(5, 9, random);

        BlockPos.MutableBlockPos pos = center.mutable();
        if (center.getY() == 0) {
            pos.setY(AllPurposeUtility.randRange(64, 192, random));
        }
        makeCircle(level, pos, EdenBlocks.EDEN_GRASS_BLOCK.defaultBlockState(), size - 1, random);

        pos.setY(pos.getY() - 1);
        makeCircle(level, pos, EdenBlocks.EDEN_GRASS_BLOCK.defaultBlockState(), size, random);

        pos.setY(pos.getY() - 1);
        makeCircle(level, pos, Blocks.DIRT.defaultBlockState(), size - 1, random);

        pos.setY(pos.getY() - 1);
        makeCircle(level, pos, Blocks.STONE.defaultBlockState(), size - 2, random);

        if (size > 5) {
            pos.setY(pos.getY() - 1);
            makeCircle(level, pos, Blocks.STONE.defaultBlockState(), size - 4, random);
        }

        return true;
    }

    private void makeCircle(WorldGenLevel level, BlockPos pos, BlockState state, int radius, RandomSource random) {
        BlockPos.MutableBlockPos mut = pos.mutable();
        int r2 = radius * radius;
        for (int x = -radius; x <= radius; x++) {
            int x2 = x * x;
            mut.setX(pos.getX() + x);
            for (int z = -radius; z <= radius; z++) {
                int z2 = z * z;
                mut.setZ(pos.getZ() + z);
                BlockState worldState = level.getBlockState(mut);
                if (x2 + z2 <= r2 - random.nextInt(radius)) {
                    if (worldState.isAir() || worldState.canBeReplaced()) {
                        BlockState setState = state;
                        if (state.is(EdenBlocks.EDEN_GRASS_BLOCK) && !level.getBlockState(mut.above()).isAir()) {
                            setState = Blocks.DIRT.defaultBlockState();
                        }
                        PlacementHelper.setWithoutUpdate(level, mut, setState);
                    }
                }
            }
        }
    }
}
