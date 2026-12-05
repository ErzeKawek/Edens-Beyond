package net.erzekawek.edenring.datagen;

import com.mojang.math.Quadrant;
import net.erzekawek.edenring.EdenRing;
import net.erzekawek.edenring.blocks.BalloonMushroomStemBlock;
import net.erzekawek.edenring.blocks.BranchBlock;
import net.erzekawek.edenring.blocks.EdenBlockProperties.*;
import net.erzekawek.edenring.blocks.complex.Wood;
import net.erzekawek.veyl.datagen.DatagenHelpers;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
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
            VariantMutator rotation = branchRotation(dir);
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

    public static void generateWoodModels(
            BlockModelGenerators gen,
            Wood.WoodSet wood
    ) {
        gen.woodProvider(wood.log).log(wood.log).wood(wood.wood);
        gen.woodProvider(wood.strippedLog).log(wood.strippedLog)
                .wood(wood.strippedWood);
        gen.family(wood.planks).stairs(wood.stairs)
                .slab(wood.slab).fence(wood.fence).fenceGate(wood.gate).button(wood.button)
                .pressurePlate(wood.pressurePlate);

        createStanding(gen, wood.sign, wood.wallSign, wood.strippedLog);
        createHanging(gen, wood.hangingSign, wood.wallHangingSign, wood.strippedLog);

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

    public static void generateBalloonMushroomModels(
            BlockModelGenerators gen,
            Wood.WoodSet wood
    ) {

        gen.woodProvider(wood.log).wood(wood.wood);
        gen.woodProvider(wood.strippedLog).wood(wood.strippedWood);

        balloonMushroomLogModel(gen, wood.log, 4);

        balloonMushroomLogModel(gen, wood.strippedLog, 4);

        gen.family(wood.planks).stairs(wood.stairs)
                .slab(wood.slab).fence(wood.fence).fenceGate(wood.gate).button(wood.button)
                .pressurePlate(wood.pressurePlate);

        createStanding(gen, wood.sign, wood.wallSign, wood.strippedLog);
        createHanging(gen, wood.hangingSign, wood.wallHangingSign, wood.strippedLog);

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

    public static void createStanding(BlockModelGenerators gen, Block sign, Block wallSign, Block particleBlock) {
        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.ALL, TextureMapping.getBlockTexture(sign))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particleBlock));

        MultiVariant rot0 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_0.create(
                ModelLocationUtils.getModelLocation(sign, "_rot_0"), mapping, gen.modelOutput));
        MultiVariant rot1 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_1.create(
                ModelLocationUtils.getModelLocation(sign, "_rot_1"), mapping, gen.modelOutput));
        MultiVariant rot2 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_2.create(
                ModelLocationUtils.getModelLocation(sign, "_rot_2"), mapping, gen.modelOutput));
        MultiVariant rot3 = BlockModelGenerators.plainVariant(ModelTemplates.SIGN_ROT_3.create(
                ModelLocationUtils.getModelLocation(sign, "_rot_3"), mapping, gen.modelOutput));
        gen.blockStateOutput.accept(BlockModelGenerators.createSign(sign, rot0, rot1, rot2, rot3));

        MultiVariant wallModel = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_SIGN.create(wallSign, mapping, gen.modelOutput));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(wallSign, wallModel)
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT));

        gen.registerSimpleFlatItemModel(sign.asItem());
    }

    public static void createHanging(BlockModelGenerators gen, Block hangingSign, Block wallHangingSign, Block particleBlock) {
        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.ALL, TextureMapping.getBlockTexture(hangingSign))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particleBlock));

        MultiVariant rot0 = hangingModel(gen, ModelTemplates.HANGING_SIGN_ROT_0, hangingSign, "_rot_0", mapping);
        MultiVariant rot1 = hangingModel(gen, ModelTemplates.HANGING_SIGN_ROT_1, hangingSign, "_rot_1", mapping);
        MultiVariant rot2 = hangingModel(gen, ModelTemplates.HANGING_SIGN_ROT_2, hangingSign, "_rot_2", mapping);
        MultiVariant rot3 = hangingModel(gen, ModelTemplates.HANGING_SIGN_ROT_3, hangingSign, "_rot_3", mapping);
        MultiVariant att0 = hangingModel(gen, ModelTemplates.ATTACHED_HANGING_SIGN_ROT_0, hangingSign, "_attached_rot_0", mapping);
        MultiVariant att1 = hangingModel(gen, ModelTemplates.ATTACHED_HANGING_SIGN_ROT_1, hangingSign, "_attached_rot_1", mapping);
        MultiVariant att2 = hangingModel(gen, ModelTemplates.ATTACHED_HANGING_SIGN_ROT_2, hangingSign, "_attached_rot_2", mapping);
        MultiVariant att3 = hangingModel(gen, ModelTemplates.ATTACHED_HANGING_SIGN_ROT_3, hangingSign, "_attached_rot_3", mapping);

        gen.blockStateOutput.accept(BlockModelGenerators.createHangingSign(
                hangingSign, rot0, rot1, rot2, rot3, att0, att1, att2, att3));

        MultiVariant wallModel = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_HANGING_SIGN.create(wallHangingSign, mapping, gen.modelOutput));
        gen.blockStateOutput.accept(MultiVariantGenerator.dispatch(wallHangingSign, wallModel)
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT));

        gen.registerSimpleFlatItemModel(hangingSign.asItem());
    }

    private static MultiVariant hangingModel(
            BlockModelGenerators gen,
            ModelTemplate template,
            Block block,
            String suffix,
            TextureMapping mapping
    ) {
        return BlockModelGenerators.plainVariant(template.create(ModelLocationUtils.getModelLocation(block, suffix), mapping, gen.modelOutput));
    }

    public static void balloonMushroomLogModel(BlockModelGenerators gen, Block pillar, int sideVariants) {
        Material end = new Material(ModelLocationUtils.getModelLocation(pillar, "_top"));

        Identifier[] models = new Identifier[sideVariants];
        for (int i = 0; i < sideVariants; i++) {
            TextureMapping textures = new TextureMapping()
                    .put(TextureSlot.SIDE, new Material(ModelLocationUtils.getModelLocation(pillar, "_side_" + i)))
                    .put(TextureSlot.END, end);
            models[i] = ModelTemplates.CUBE_COLUMN.create(
                    ModelLocationUtils.getModelLocation(pillar, "_" + i), textures, gen.modelOutput);
        }

        MultiPartGenerator state = MultiPartGenerator.multiPart(pillar);
        for (Direction.Axis axis : Direction.Axis.values()) {
            WeightedList.Builder<Variant> variants = WeightedList.builder();
            for (Identifier model : models) {
                Variant variant = BlockModelGenerators.plainModel(model);
                VariantMutator rotation = logRot(axis);
                if (rotation != null) {
                    variant = rotation.apply(variant);
                }
                variants.add(variant); // weight 1 each = equal chance
            }
            state.with(BlockModelGenerators.condition().term(RotatedPillarBlock.AXIS, axis),
                    new MultiVariant(variants.build()));
        }
        gen.blockStateOutput.accept(state);

        gen.registerSimpleItemModel(pillar, models[0]);
    }

    private static VariantMutator xRot(Quadrant q) {
        return VariantMutator.X_ROT.withValue(q);
    }
    private static VariantMutator yRot(Quadrant q) {
        return VariantMutator.Y_ROT.withValue(q);
    }

    private static VariantMutator branchRotation(Direction dir) {
        return switch (dir) {
            case UP -> null;
            case DOWN -> xRot(Quadrant.R180);
            case NORTH -> xRot(Quadrant.R90);
            case SOUTH -> xRot(Quadrant.R90).then(yRot(Quadrant.R180));
            case EAST -> xRot(Quadrant.R90).then(yRot(Quadrant.R90));
            case WEST -> xRot(Quadrant.R90).then(yRot(Quadrant.R270));
        };
    }

    private static VariantMutator logRot(Direction.Axis axis) {
        VariantMutator x90 = VariantMutator.X_ROT.withValue(Quadrant.R90);
        VariantMutator y90 = VariantMutator.Y_ROT.withValue(Quadrant.R90);
        return switch (axis) {
            case Y -> null;
            case Z -> x90;
            case X -> x90.then(y90);
        };
    }
}
