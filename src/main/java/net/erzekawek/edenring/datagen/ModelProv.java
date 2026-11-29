package net.erzekawek.edenring.datagen;

import net.erzekawek.edenring.blocks.complex.Wood;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import java.util.Arrays;

public class ModelProv extends FabricModelProvider {

    protected ModelProv(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerator) {

        generateWoodM(blockModelGenerator, EdenBlocks.AURITIS_MATERIAL);

        blockModelGenerator.createAxisAlignedPillarBlock(EdenBlocks.GRAVILITE_BLOCK, TexturedModel.COLUMN);
        blockModelGenerator.createAxisAlignedPillarBlock(EdenBlocks.AQUATUS_BLOCK, TexturedModel.COLUMN);

        blockModelGenerator.createCrossBlock(EdenBlocks.AQUATUS_BLOCK, BlockModelGenerators.PlantType.NOT_TINTED);

        Identifier normal = ModelLocationUtils.getModelLocation(EdenBlocks.EDEN_GRASS_BLOCK);
        MultiVariant variant = BlockModelGenerators.plainVariant(normal);

        blockModelGenerator.createGrassLikeBlock(EdenBlocks.EDEN_GRASS_BLOCK, variant, variant);
    }

    public static void generateWoodM(
            BlockModelGenerators blockModelGenerator,
            Wood.WoodSet wood
    ) {
        blockModelGenerator.woodProvider(wood.log).log(wood.log).wood(wood.wood);
        blockModelGenerator.woodProvider(wood.strippedLog).log(wood.strippedLog)
                .wood(wood.strippedWood);
        blockModelGenerator.family(wood.planks).stairs(wood.stairs)
                .slab(wood.slab).fence(wood.fence).fenceGate(wood.gate).button(wood.button)
                .pressurePlate(wood.pressurePlate);
        //blockModelGenerator.family(wood.strippedLog).sign(wood.sign).hangingSign(wood.hangingSign);
        blockModelGenerator.createDoor(wood.door);
        blockModelGenerator.createTrapdoor(wood.trapdoor);
        blockModelGenerator.createShelf(wood.shelf, wood.strippedLog);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator){
        for (Item item : Arrays.asList(
                EdenBlocks.ALAESPES.asItem()
        )) {
            itemModelGenerator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }

    }
}


