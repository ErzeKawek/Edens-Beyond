package net.erzekawek.edenring.registry;

import com.google.common.collect.Maps;
import net.erzekawek.edenring.blocks.*;
import net.erzekawek.edenring.item.BalloonMushroomBlockItem;
import net.erzekawek.edenring.world.features.plants.AquatusFeature;
import net.erzekawek.veyl.blocks.CDoublePlantBlock;
import net.erzekawek.veyl.blocks.CustomCTBlock;
import net.erzekawek.veyl.blocks.types.ExtraWoodBlocks;
import net.erzekawek.veyl.blocks.types.SimpleWood;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Map;

import static net.erzekawek.edenring.EdenRing.MOD_ID;

public class EdenBlocks {

    public static Block EDEN_GRASS_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "eden_grass_block", settings -> new GrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).setId(settings.blockId())));

    public static Block ALAESPES = UnifiedRegistry.registerBlock(MOD_ID, "alaespes", settings -> new CDoublePlantBlock(BlockTags.SUPPORTS_VEGETATION,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.GRASS)
                    .replaceable()
                    .noCollision()
                    .pushReaction(PushReaction.POPPED)
                    .setId(settings.blockId())
    ));

    public static Block GRAVILITE_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "gravilite_block", settings -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK).lightLevel(bs -> 15).setId(settings.blockId())));

    public static Block AQUATUS_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "aquatus_block", settings -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).sound(SoundType.WART_BLOCK).setId(settings.blockId())));
    public static Block AQUATUS_ROOTS = UnifiedRegistry.registerBlock(MOD_ID, "aquatus_roots", AquatusRootsBlock::new);
    public static Block AQUATUS_OUTER_LEAVES = UnifiedRegistry.registerBlock(MOD_ID, "aquatus_outer_leaves", AquatusOuterLeavesBlock::new);


    public static Block AQUATUS_SAPLING = UnifiedRegistry.registerSpecialBlockItem(
            MOD_ID,
            "aquatus_sapling",
            settings -> new AquatusSaplingBlock(AquatusFeature::new, settings.mapColor(MapColor.COLOR_LIGHT_BLUE).setId(settings.blockId())),
            (block, id) -> new BlockItem(
                    block,
                    new Item.Properties()
                            .setId(id.item())
                            .useBlockDescriptionPrefix()
                            .requiredFeatures(block.requiredFeatures())
                            .compostable(ContextIntProviders.COMPOSTABLE_LOW)
            )
    );

    public static Block POTTED_AQUATUS_SAPLING = UnifiedRegistry.registerBlock(
            MOD_ID,
            "potted_aquatus_sapling",
            settings -> new FlowerPotBlock(AQUATUS_SAPLING, applyFlowerPotSettings(settings.setId(settings.blockId()))),
            false
    );
    public static final SimpleWood.SimpleWoodset AURITIS_MATERIAL = new SimpleWood.SimpleWoodset(MOD_ID, "auritis", MapColor.COLOR_BROWN, MapColor.COLOR_YELLOW);
    public static final ExtraWoodBlocks.Extras AURITIS_MATERIAL_EXTRAS = new ExtraWoodBlocks.Extras(MOD_ID, "auritis", MapColor.COLOR_YELLOW);
    public static Block AURITIS_LEAVES = UnifiedRegistry.registerSpecialBlockItem(
            MOD_ID,
            "auritis_leaves",
            settings -> new TintedParticleLeavesBlock(
                    0.01F,
                    applyLeafSettings(settings.mapColor(MapColor.COLOR_YELLOW))
            ),
            (block, id) -> new BlockItem(
                    block,
                    new Item.Properties()
                            .setId(id.item())
                            .useBlockDescriptionPrefix()
                            .requiredFeatures(block.requiredFeatures())
                            .compostable(ContextIntProviders.COMPOSTABLE_LOW)
            )
    );

    public static Block BALLOON_MUSHROOM_BLOCK = UnifiedRegistry.registerSpecialBlockItem(
            MOD_ID, "balloon_mushroom_block",
            props -> new CustomCTBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).setId(props.blockId())),
            (block, id) -> new BalloonMushroomBlockItem(block, new Item.Properties()
                    .setId(id.item())
                    .useBlockDescriptionPrefix()
                    .requiredFeatures(block.requiredFeatures())));

    public static final Block BALLOON_MUSHROOM_STEM = UnifiedRegistry.registerBlock(MOD_ID, "balloon_mushroom_stem", BalloonMushroomStemBlock::new);
    public static final Block BALLOON_MUSHROOM_BRANCH = UnifiedRegistry.registerBlock(MOD_ID,"balloon_mushroom_branch", settings -> new BranchBlock(BALLOON_MUSHROOM_STEM.properties().setId(settings.blockId())));

    public static final Block PORTAL_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "portal_block", EdenPortalBlock::new);
    public static final Block PORTAL_CENTER = UnifiedRegistry.registerBlock(MOD_ID,"portal_center", EdenPortalCenterBlock::new);

    public static final Map<DyeColor, Block> MYCOTIC_LANTERN_COLORED = Maps.newEnumMap(DyeColor.class);
    public static final Map<DyeColor, Block> BALLOON_MUSHROOM_SPOROCARP_COLORED = Maps.newEnumMap(DyeColor.class);

    static {
        for (int i = 0; i < 16; i++) {
            DyeColor color = DyeColor.byId(i);
            Block lantern = UnifiedRegistry.registerBlock(MOD_ID,"mycotic_lantern_" + color.getName(), MycoticLanternBlock::new);
            MYCOTIC_LANTERN_COLORED.put(color, lantern);
        }

        for (int i = 0; i < 16; i++) {
            DyeColor color = DyeColor.byId(i);
            Block lantern = UnifiedRegistry.registerBlock(MOD_ID,
                    "balloon_mushroom_sporocarp_" + color.getName(),
                    settings -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.MUSHROOM_STEM).sound(SoundType.WOOL).setId(settings.blockId()))
            );
            BALLOON_MUSHROOM_SPOROCARP_COLORED.put(color, lantern);
        }
    }

    public static BlockBehaviour.Properties applyLeafSettings(BlockBehaviour.Properties settings) {
        return settings
                .strength(0.2F)
                .randomTicks()
                .sound(SoundType.GRASS)
                .noOcclusion()
                .isValidSpawn(Blocks::ocelotOrParrot)
                .isSuffocating(Blocks::never)
                .ignitedByLava()
                .pushReaction(PushReaction.POPPED)
                .isRedstoneConductor(Blocks::never)
                .setId(settings.blockId());
    }

    public static BlockBehaviour.Properties applyFlowerPotSettings(BlockBehaviour.Properties settings) {
        return settings.instabreak().noOcclusion().pushReaction(PushReaction.POPPED).setId(settings.blockId());
    }

    public static void init() {
    }
}
