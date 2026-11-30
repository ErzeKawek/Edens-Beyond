package net.erzekawek.edenring.blocks;

import net.erzekawek.edenring.blocks.bases.Sapling;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;

import java.util.function.Supplier;

public class AquatusSaplingBlock extends Sapling {

    public AquatusSaplingBlock(Supplier<Feature> treeConstructor, Properties settings) {
        super(treeConstructor, settings);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter world, BlockPos pos) {
        return state.is(Blocks.SAND) || state.is(Blocks.GRAVEL) || state.is(Blocks.SUSPICIOUS_SAND) || state.is(Blocks.SUSPICIOUS_GRAVEL) || super.mayPlaceOn(state, world, pos);
    }
}
