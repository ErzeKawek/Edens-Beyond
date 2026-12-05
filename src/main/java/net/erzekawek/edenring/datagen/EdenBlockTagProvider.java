package net.erzekawek.edenring.datagen;

import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.edenring.registry.EdenTags;
import net.erzekawek.veyl.blocks.types.SimpleWood;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class EdenBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {

    protected EdenBlockTagProvider(
            FabricPackOutput output, CompletableFuture<HolderLookup.Provider> future
    ) {
        super(output, future);
    }

    @Override
    protected void addTags(HolderLookup.Provider lookup) {

        builder(EdenTags.EDEN_NATIVE)
                .add(
                        EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow()
                );

        builder(EdenTags.AQUATUS_PLACEABLE)
                .add(
                        EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow(),
                        Blocks.SAND.properties().blockIdOrThrow(),
                        Blocks.GRAVEL.properties().blockIdOrThrow(),
                        Blocks.SUSPICIOUS_GRAVEL.properties().blockIdOrThrow(),
                        Blocks.SUSPICIOUS_SAND.properties().blockIdOrThrow(),
                        Blocks.GRASS_BLOCK.properties().blockIdOrThrow(),
                        Blocks.PODZOL.properties().blockIdOrThrow(),
                        Blocks.DIRT.properties().blockIdOrThrow(),
                        Blocks.COARSE_DIRT.properties().blockIdOrThrow()

                );

        builder(BlockTags.ENCHANTMENT_POWER_PROVIDER)
                .add(
                        EdenBlocks.AURITIS_MATERIAL_EXTRAS.bookshelf.properties().blockIdOrThrow()
                );

        builder(BlockTags.SUPPORTS_VEGETATION).add(
                EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow()
        );

        for (SimpleWood.SimpleWoodset wood : Arrays.asList(
                EdenBlocks.AURITIS_MATERIAL
        )) {
            for (Block block : wood.blocks) {
                builder(BlockTags.MINEABLE_WITH_AXE).add(block.properties().blockIdOrThrow());
            }
            builder(BlockTags.MINEABLE_WITH_AXE).add(
                    wood.wallSign.properties().blockIdOrThrow(),
                    wood.wallHangingSign.properties().blockIdOrThrow()
            );
            builder(BlockTags.PLANKS).add(wood.planks.properties().blockIdOrThrow());
            builder(BlockTags.WOODEN_BUTTONS).add(wood.button.properties().blockIdOrThrow());
            builder(BlockTags.WOODEN_DOORS).add(wood.door.properties().blockIdOrThrow());
            builder(BlockTags.WOODEN_STAIRS).add(wood.stairs.properties().blockIdOrThrow());
            builder(BlockTags.WOODEN_SLABS).add(wood.slab.properties().blockIdOrThrow());
            builder(BlockTags.WOODEN_FENCES).add(wood.fence.properties().blockIdOrThrow());
            builder(BlockTags.FENCE_GATES).add(wood.gate.properties().blockIdOrThrow());
            builder(BlockTags.WOODEN_PRESSURE_PLATES).add(
                    wood.pressurePlate.properties().blockIdOrThrow()
            );
            builder(BlockItemTags.LOGS_THAT_BURN.block()).add(
                    wood.log.properties().blockIdOrThrow(),
                    wood.strippedLog.properties().blockIdOrThrow(),
                    wood.wood.properties().blockIdOrThrow(),
                    wood.strippedWood.properties().blockIdOrThrow()
            );  // this also adds them to #minecraft:logs
            builder(BlockTags.WOODEN_TRAPDOORS).add(wood.trapdoor.properties().blockIdOrThrow());
            builder(BlockTags.STANDING_SIGNS).add(wood.sign.properties().blockIdOrThrow());
            builder(BlockTags.WALL_SIGNS).add(wood.wallSign.properties().blockIdOrThrow());
            builder(BlockTags.CEILING_HANGING_SIGNS).add(wood.hangingSign.properties().blockIdOrThrow());
            builder(BlockTags.WALL_HANGING_SIGNS).add(wood.wallHangingSign.properties().blockIdOrThrow());
            builder(BlockTags.WOODEN_SHELVES).add(wood.shelf.properties().blockIdOrThrow());
        }

        builder(BlockTags.CLIMBABLE).add(EdenBlocks.AURITIS_MATERIAL_EXTRAS.ladder.properties().blockIdOrThrow());

        builder(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(
                        EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow()
                );

        builder(BlockTags.ENDERMAN_HOLDABLE).add(
                EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow()
        );

        builder(BlockTags.ANIMALS_SPAWNABLE_ON).add(
                EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow()
        );
        builder(BlockTags.REPLACEABLE_BY_TREES).add(
                EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow()
        );
        builder(BlockTags.SCULK_REPLACEABLE).add(
                EdenBlocks.EDEN_GRASS_BLOCK.properties().blockIdOrThrow()
        );
    }
}
