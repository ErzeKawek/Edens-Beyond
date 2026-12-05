package net.erzekawek.edenring.registry;

import net.erzekawek.edenring.EdenRing;
import net.erzekawek.veyl.blocks.types.SimpleWood;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class EdenTags {

    public static final TagKey<Block> EDEN_NATIVE = TagKey.create(
            Registries.BLOCK,
            EdenRing.of("eden_native")
    );

    public static final TagKey<Block> AQUATUS_PLACEABLE = TagKey.create(
            Registries.BLOCK,
            EdenRing.of("aquatus_soils")
    );

    public static final Map<String, TagKey<Item>> LOG_TAGS = new HashMap<>();
    public static final Map<String, TagKey<Item>> STRIPPED_LOG_TAGS = new HashMap<>();

    public static void init() {

        for (SimpleWood.SimpleWoodset wood : Arrays.asList(
                EdenBlocks.AURITIS_MATERIAL
        )) {
            LOG_TAGS.put(
                    wood.baseName,
                    TagKey.create(Registries.ITEM, EdenRing.of(wood.baseName + "_logs"))
            );
            STRIPPED_LOG_TAGS.put(
                    wood.baseName,
                    TagKey.create(Registries.ITEM, EdenRing.of("stripped_" + wood.baseName + "_logs"))
            );
        }
    }
}
