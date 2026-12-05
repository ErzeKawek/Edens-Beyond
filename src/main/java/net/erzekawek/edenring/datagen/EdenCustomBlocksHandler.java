package net.erzekawek.edenring.datagen;

import com.mojang.math.Quadrant;
import net.erzekawek.edenring.EdenRing;
import net.erzekawek.edenring.blocks.BalloonMushroomStemBlock;
import net.erzekawek.edenring.blocks.BranchBlock;
import net.erzekawek.edenring.blocks.EdenBlockProperties.*;
import net.erzekawek.edenring.blocks.complex.Wood;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.veyl.datagen.DatagenHelpers;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import java.util.Optional;

import static net.erzekawek.edenring.EdenRing.MOD_ID;

public class EdenCustomBlocksHandler {

    private EdenCustomBlocksHandler() {}

    private static final TextureSlot SIDE = TextureSlot.create("side");
    private static final TextureSlot TOP = TextureSlot.create("top");

    public static void createMycoticLanternModel(BlockModelGenerators gen, Block lantern) {
        ModelTemplate template = new ModelTemplate(
                Optional.of(EdenRing.of("block/mycotic_lantern")),
                Optional.empty(),
                SIDE, TOP);

        TextureMapping textures = new TextureMapping()
                .put(SIDE, new Material(ModelLocationUtils.getModelLocation(lantern, "_side")))
                .put(TOP, new Material(ModelLocationUtils.getModelLocation(lantern, "_top")));

        Identifier model = template.create(lantern, textures, gen.modelOutput);

        gen.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(
                lantern, BlockModelGenerators.plainVariant(model)));

        gen.registerSimpleItemModel(lantern, model);
    }

    public static void createBranch(BlockModelGenerators gen, Block branch) {
        ModelTemplate center = new ModelTemplate(
                Optional.of(EdenRing.of("block/branch_center")),
                Optional.empty(), TextureSlot.TEXTURE);
        ModelTemplate side = new ModelTemplate(
                Optional.of(EdenRing.of("block/branch_side")),
                Optional.of("_side"), TextureSlot.TEXTURE);

        TextureMapping textures = TextureMapping.defaultTexture(branch);

        Identifier centerModel = center.create(branch, textures, gen.modelOutput);
        Identifier sideModel = side.create(branch, textures, gen.modelOutput);

        MultiPartGenerator blockState = MultiPartGenerator.multiPart(branch)
                .with(BlockModelGenerators.plainVariant(centerModel));

        for (Direction dir : Direction.values()) {
            BooleanProperty property = BranchBlock.DIRECTIONS[dir.get3DDataValue()];

            MultiVariant arm = BlockModelGenerators.plainVariant(sideModel);
            VariantMutator rotation = rotationFor(dir);
            if (rotation != null) {
                arm = arm.with(rotation);
            }
            blockState.with(BlockModelGenerators.condition().term(property, true), arm);
        }

        gen.blockStateOutput.accept(blockState);
        gen.registerSimpleItemModel(branch, centerModel);
    }

    public static void createBalloonStemState(BlockModelGenerators gen, Block stem) {
        Identifier stemModel = EdenRing.of("block/balloon_mushroom_stem");
        Identifier thinModel = EdenRing.of("block/balloon_mushroom_stem_thin");
        Identifier topModel = EdenRing.of("block/balloon_mushroom_stem_top");
        Identifier furModel = EdenRing.of("block/balloon_mushroom_fur");

        MultiPartGenerator state = MultiPartGenerator.multiPart(stem);

        addBalloonStem(state, BalloonMushroomStemState.UP, BlockModelGenerators.plainVariant(stemModel));
        addBalloonStem(state, BalloonMushroomStemState.NORTH_SOUTH, BlockModelGenerators.plainVariant(stemModel)
                .with(xRot(Quadrant.R90)));
        addBalloonStem(state, BalloonMushroomStemState.EAST_WEST, BlockModelGenerators.plainVariant(stemModel)
                .with(xRot(Quadrant.R90).then(yRot(Quadrant.R90))));

        addBalloonStem(state, BalloonMushroomStemState.THIN, BlockModelGenerators.plainVariant(thinModel));
        addBalloonStem(state, BalloonMushroomStemState.THIN_TOP, BlockModelGenerators.plainVariant(topModel));
        addBalloonStem(state, BalloonMushroomStemState.FUR, BlockModelGenerators.plainVariant(furModel));

        gen.blockStateOutput.accept(state);
        gen.registerSimpleItemModel(stem, stemModel);
    }
    private static void addBalloonStem(MultiPartGenerator state, BalloonMushroomStemState value, MultiVariant variant) {
        state.with(BlockModelGenerators.condition().term(BalloonMushroomStemBlock.BALLOON_MUSHROOM_STEM, value), variant);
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
        DatagenHelpers.createChest(gen, wood.chest, wood.planks, MOD_ID, wood.baseName + "_chest");
        DatagenHelpers.createLadder(gen, wood.ladder);
        createBookshelf(gen, wood.bookshelf, wood.planks);
    }

    public static void createBookshelf(BlockModelGenerators gen, Block bookshelf, Block planks) {
        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.SIDE, new Material(ModelLocationUtils.getModelLocation(bookshelf)))
                .put(TextureSlot.END, new Material(ModelLocationUtils.getModelLocation(planks)));

        Identifier model = ModelTemplates.CUBE_COLUMN.create(bookshelf, textures, gen.modelOutput);

        gen.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(
                bookshelf, BlockModelGenerators.plainVariant(model)));
        gen.registerSimpleItemModel(bookshelf, model);
    }

    public static void generateBalloonMushroomSet(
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
        DatagenHelpers.createChest(gen, wood.chest, wood.planks, MOD_ID, wood.baseName + "_chest");
        DatagenHelpers.createLadder(gen, wood.ladder);
        createBookshelf(gen, wood.bookshelf, wood.planks);
    }

    private static VariantMutator xRot(Quadrant q) {
        return VariantMutator.X_ROT.withValue(q);
    }
    private static VariantMutator yRot(Quadrant q) {
        return VariantMutator.Y_ROT.withValue(q);
    }

    private static VariantMutator rotationFor(Direction dir) {
        return switch (dir) {
            case UP -> null;
            case DOWN -> xRot(Quadrant.R180);
            case NORTH -> xRot(Quadrant.R90);
            case SOUTH -> xRot(Quadrant.R90).then(yRot(Quadrant.R180));
            case EAST -> xRot(Quadrant.R90).then(yRot(Quadrant.R90));
            case WEST -> xRot(Quadrant.R90).then(yRot(Quadrant.R270));
        };
    }
}
