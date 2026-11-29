package net.erzekawek.edenring.blocks.entities;

import net.erzekawek.edenring.registry.EdenBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;

public class Signs {

    public static class EdenStandingSignBlock extends StandingSignBlock {

        public EdenStandingSignBlock(WoodType woodType, Properties properties) {
            super(
                    woodType,
                    properties
                            .forceSolidOn()
                            .instrument(NoteBlockInstrument.BASS)
                            .noCollision()
                            .strength(1.0F)
                            .ignitedByLava()
            );
        }

        @Override
        public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
            return new EdenSignBlockEntity(pos, state);
        }
    }

    public static class EdenWallSignBlock extends WallSignBlock {

        public EdenWallSignBlock(WoodType woodType, Properties properties) {
            super(
                    woodType,
                    properties
                            .forceSolidOn()
                            .instrument(NoteBlockInstrument.BASS)
                            .noCollision()
                            .strength(1.0F)
                            .ignitedByLava()
            );
        }

        @Override
        public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
            return new EdenSignBlockEntity(pos, state);
        }
    }

    public static class EdenCeilingHangingSignBlock extends CeilingHangingSignBlock {

        public EdenCeilingHangingSignBlock(WoodType woodType, Properties properties) {
            super(
                    woodType,
                    properties
                            .forceSolidOn()
                            .instrument(NoteBlockInstrument.BASS)
                            .noCollision()
                            .strength(1.0F)
                            .ignitedByLava()
            );
        }

        @Override
        public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
            return new EdenHangingSignBlockEntity(pos, state);
        }
    }

    public static class EdenWallHangingSignBlock extends WallHangingSignBlock {

        public EdenWallHangingSignBlock(WoodType woodType, Properties properties) {
            super(
                    woodType,
                    properties
                            .forceSolidOn()
                            .instrument(NoteBlockInstrument.BASS)
                            .noCollision()
                            .strength(1.0F)
                            .ignitedByLava()
            );
        }

        @Override
        public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
            return new EdenHangingSignBlockEntity(pos, state);
        }
    }

    public static class EdenSignBlockEntity extends SignBlockEntity {

        public EdenSignBlockEntity(BlockPos pos, BlockState state) {
            super(EdenBlockEntities.SIGN, pos, state);
        }
    }

    public static class EdenHangingSignBlockEntity extends HangingSignBlockEntity {

        public EdenHangingSignBlockEntity(BlockPos pos, BlockState state) {
            super(pos, state);
        }

        @Override
        public BlockEntityType<?> getType() {
            return EdenBlockEntities.HANGING_SIGN;
        }

        @Override
        public boolean isValidBlockState(BlockState blockState) {
            return this.getType().isValid(blockState);
        }
    }
}
