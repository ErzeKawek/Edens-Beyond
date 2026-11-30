package net.erzekawek.edenring.registry;

import net.erzekawek.edenring.blocks.AquatusRootsBlock;
import net.erzekawek.edenring.blocks.AquatusSaplingBlock;
import net.erzekawek.edenring.blocks.EdenPortalBlock;
import net.erzekawek.edenring.blocks.EdenPortalCenterBlock;
import net.erzekawek.edenring.blocks.complex.Wood.WoodSet;
import net.erzekawek.edenring.blocks.AquatusOuterLeavesBlock;
import net.erzekawek.edenring.world.features.plants.AquatusFeature;
import net.erzekawek.veyl.blocks.VeylDoublePlantBlock;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import static net.erzekawek.edenring.EdenRing.MOD_ID;

public class EdenBlocks {

    public static Block EDEN_GRASS_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "eden_grass_block", settings -> new GrassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).setId(settings.blockId())));

    public static Block ALAESPES = UnifiedRegistry.registerBlock(MOD_ID, "alaespes", settings -> new VeylDoublePlantBlock(BlockTags.SUPPORTS_VEGETATION,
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
    public static final WoodSet AURITIS_MATERIAL = new WoodSet("auritis", MapColor.COLOR_BROWN, MapColor.COLOR_YELLOW);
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

    public static final Block PORTAL_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "portal_block", EdenPortalBlock::new);
    public static final Block PORTAL_CENTER = UnifiedRegistry.registerBlock(MOD_ID,"portal_center", EdenPortalCenterBlock::new);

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
