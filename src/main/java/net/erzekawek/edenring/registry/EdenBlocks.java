package net.erzekawek.edenring.registry;

import net.erzekawek.edenring.blocks.EdenPortalBlock;
import net.erzekawek.edenring.blocks.EdenPortalCenterBlock;
import net.erzekawek.edenring.blocks.complex.Wood.WoodSet;
import net.erzekawek.veyl.blocks.VeylDoublePlantBlock;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.SoundType;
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

    public static final WoodSet AURITIS_MATERIAL = new WoodSet("auritis", MapColor.COLOR_BROWN, MapColor.COLOR_YELLOW);

    public static final Block PORTAL_BLOCK = UnifiedRegistry.registerBlock(MOD_ID, "portal_block", EdenPortalBlock::new);
    public static final Block PORTAL_CENTER = UnifiedRegistry.registerBlock(MOD_ID,"portal_center", EdenPortalCenterBlock::new);

    public static void init() {
    }
}
