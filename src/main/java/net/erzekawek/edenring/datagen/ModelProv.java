package net.erzekawek.edenring.datagen;

import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.veyl.datagen.ConnectedTextures;
import net.erzekawek.veyl.datagen.DatagenHelpers;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.Arrays;

import static net.erzekawek.edenring.EdenRing.MOD_ID;

public class ModelProv extends FabricModelProvider {

    protected ModelProv(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators gen) {

        gen.createTrivialCube(EdenBlocks.AURITIS_LEAVES);

        DatagenHelpers.createWoodModels(gen, EdenBlocks.AURITIS_MATERIAL);
        DatagenHelpers.createExtraWoodModels(MOD_ID, gen, EdenBlocks.AURITIS_MATERIAL, EdenBlocks.AURITIS_MATERIAL_EXTRAS);

        gen.createAxisAlignedPillarBlock(EdenBlocks.GRAVILITE_BLOCK, TexturedModel.COLUMN);
        gen.createAxisAlignedPillarBlock(EdenBlocks.AQUATUS_BLOCK, TexturedModel.COLUMN);

        gen.createCrossBlock(EdenBlocks.AQUATUS_ROOTS, BlockModelGenerators.PlantType.NOT_TINTED);
        gen.createCrossBlock(EdenBlocks.AQUATUS_OUTER_LEAVES, BlockModelGenerators.PlantType.NOT_TINTED);

        Identifier normal = ModelLocationUtils.getModelLocation(EdenBlocks.EDEN_GRASS_BLOCK);
        MultiVariant variant = BlockModelGenerators.plainVariant(normal);

        gen.createPlant(
                EdenBlocks.AQUATUS_SAPLING,
                EdenBlocks.POTTED_AQUATUS_SAPLING,
                BlockModelGenerators.PlantType.NOT_TINTED
        );

        EdenBlocks.MYCOTIC_LANTERN_COLORED.forEach((color, block) -> EdenCustomBlocksHandler.createMycoticLanternModel(gen, block));

        EdenBlocks.BALLOON_MUSHROOM_SPOROCARP_COLORED.forEach((color, block) -> gen.createTrivialCube(block));

        ConnectedTextures.create(gen, EdenBlocks.BALLOON_MUSHROOM_BLOCK, ConnectedTextures.ALL);

        EdenCustomBlocksHandler.createBranch(gen, EdenBlocks.BALLOON_MUSHROOM_BRANCH);
        EdenCustomBlocksHandler.createBalloonStemState(gen, EdenBlocks.BALLOON_MUSHROOM_STEM);

        gen.createGrassLikeBlock(EdenBlocks.EDEN_GRASS_BLOCK, variant, variant);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator){
        for (Item item : Arrays.asList(
                EdenBlocks.ALAESPES.asItem(),
                EdenBlocks.AQUATUS_SAPLING.asItem(),
                EdenBlocks.AURITIS_MATERIAL.sign.asItem(),
                EdenBlocks.AURITIS_MATERIAL.hangingSign.asItem()
        )) {
            itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }

    }
}


