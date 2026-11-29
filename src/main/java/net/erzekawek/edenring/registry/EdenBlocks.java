package net.erzekawek.edenring.registry;

import net.erzekawek.edenring.blocks.AquatusRootsBlock;
import net.erzekawek.edenring.blocks.EdenPortalBlock;
import net.erzekawek.edenring.blocks.EdenPortalCenterBlock;
import net.erzekawek.edenring.blocks.complex.Wood.WoodSet;
import net.erzekawek.veyl.blocks.VeylDoublePlantBlock;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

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
    public static final WoodSet AURITIS_MATERIAL = new WoodSet("auritis", MapColor.COLOR_BROWN, MapColor.COLOR_YELLOW);

    public static final Block PORTAL_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "portal_block", EdenPortalBlock::new);
    public static final Block PORTAL_CENTER = UnifiedRegistry.registerBlock(MOD_ID,"portal_center", EdenPortalCenterBlock::new);

    public static void init() {
    }
}
