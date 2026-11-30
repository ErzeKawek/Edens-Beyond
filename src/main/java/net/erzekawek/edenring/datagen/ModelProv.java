package net.erzekawek.edenring.datagen;

import net.erzekawek.edenring.blocks.complex.Wood;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.veyl.datagen.DatagenHelpers;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.special.ChestSpecialRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Arrays;
import java.util.Optional;

import static net.erzekawek.edenring.EdenRing.MOD_ID;

public class ModelProv extends FabricModelProvider {

    protected ModelProv(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators gen) {

        gen.createTrivialCube(EdenBlocks.AURITIS_LEAVES);

        generateWoodM(gen, EdenBlocks.AURITIS_MATERIAL);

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

        gen.createGrassLikeBlock(EdenBlocks.EDEN_GRASS_BLOCK, variant, variant);
    }

    public static void generateWoodM(
            BlockModelGenerators gen,
            Wood.WoodSet wood
    ) {
        gen.woodProvider(wood.log).log(wood.log).wood(wood.wood);
        gen.woodProvider(wood.strippedLog).log(wood.strippedLog)
                .wood(wood.strippedWood);
        gen.family(wood.planks).stairs(wood.stairs)
                .slab(wood.slab).fence(wood.fence).fenceGate(wood.gate).button(wood.button)
                .pressurePlate(wood.pressurePlate);
        //blockModelGenerator.family(wood.strippedLog).sign(wood.sign).hangingSign(wood.hangingSign);
        gen.createDoor(wood.door);
        gen.createTrapdoor(wood.trapdoor);
        gen.createShelf(wood.shelf, wood.strippedLog);
        gen.createCraftingTableLike(wood.craftingTable, wood.planks, TextureMapping::craftingTable);
        DatagenHelpers.createBarrel(gen, wood.barrel);
        DatagenHelpers.createComposter(gen, wood.composter);
        DatagenHelpers.createChest(gen, wood.chest, wood.planks, MOD_ID, wood.baseName);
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


