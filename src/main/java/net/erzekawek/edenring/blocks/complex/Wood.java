package net.erzekawek.edenring.blocks.complex;

import java.util.Arrays;
import java.util.List;

import net.erzekawek.edenring.EdenRing;
import net.erzekawek.edenring.blocks.bases.*;
import net.erzekawek.veyl.utils.registry.UnifiedRegistry;
import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import static net.erzekawek.edenring.EdenRing.MOD_ID;

public class Wood {

    public static class WoodSet {

        public final String baseName;
        public final WoodType woodType;
        public final Block log;
        public final Block strippedLog;
        public final Block wood;
        public final Block strippedWood;
        public final Block planks;
        public final Block slab;
        public final Block stairs;
        public final Block door;
        public final Block trapdoor;
        public final Block fence;
        public final Block gate;
        public final Block button;
        public final Block pressurePlate;
        public final Block ladder;
        public final Block sign;
        public final Block wallSign;
        public final Block hangingSign;
        public final Block wallHangingSign;
        public final Block shelf;
        public final Block chest;
        public final Block craftingTable;
        public final Block barrel;
        public final Block composter;
        public final Block bookshelf;
        // public final Block barStool;
        // public final Block taburet;
        // public final Block chair;
        public final List<Block> blocks;
        private final MapColor woodColor;
        private final SoundType logSounds;

        public WoodSet(String name, MapColor barkColor, MapColor woodColor) {
            this.baseName = name;
            this.woodColor = woodColor;

            this.woodType = createWoodType(baseName);
            this.logSounds = createWoodSoundGroup(baseName + "_log");

            log = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_log",
                    settings -> new RotatedPillarBlock(
                            applyLogSettings(
                                    settings.mapColor(
                                            state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y
                                                    ? woodColor
                                                    : barkColor
                                    )
                            )
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            strippedLog = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_stripped_log",
                    settings -> new RotatedPillarBlock(
                            applyLogSettings(settings.mapColor(woodColor))
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            wood = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_wood",
                    settings -> new RotatedPillarBlock(
                            applyLogSettings(settings.mapColor(barkColor))
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            strippedWood = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_stripped_wood",
                    settings -> new RotatedPillarBlock(
                            applyLogSettings(settings.mapColor(woodColor))
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );

            BlockTransformerHelper.registerStripping(log, strippedLog);
            BlockTransformerHelper.registerStripping(wood, strippedWood);

            planks = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_planks",
                    settings -> new Block(applyPlankSettings(settings)),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            slab = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_slab",
                    settings -> new SlabBlock(applyPlankSettings(settings)),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)
                    )
            );
            stairs = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_stairs",
                    settings -> new StairBlock(
                            planks.defaultBlockState(), applyPlankSettings(settings)
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );

            door = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_door",
                    settings -> new DoorBlock(
                            woodType.setType(),
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(3.0F)
                                    .noOcclusion()
                                    .ignitedByLava()
                                    .pushReaction(PushReaction.POPPED)
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE)
                    )

            );
            trapdoor = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_trapdoor",
                    settings -> new TrapDoorBlock(
                            woodType.setType(),
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(3.0F)
                                    .noOcclusion()
                                    .isValidSpawn(Blocks::never)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            fence = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_fence",
                    settings -> new FenceBlock(
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.0F, 3.0F)
                                    .ignitedByLava()
                                    .sound(woodType.soundType())
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            gate = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_fence_gate",
                    settings -> new FenceGateBlock(
                            woodType,
                            settings
                                    .mapColor(planks.defaultMapColor())
                                    .forceSolidOn()
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.0F, 3.0F)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            button = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_button",
                    settings -> new ButtonBlock(
                            woodType.setType(),
                            30,
                            settings.noCollision().strength(0.5F).pushReaction(PushReaction.POPPED)
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL)
                    )
            );
            pressurePlate = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_pressure_plate",
                    settings -> new PressurePlateBlock(
                            woodType.setType(),
                            settings.mapColor(planks.defaultMapColor())
                                    .forceSolidOn()
                                    .instrument(NoteBlockInstrument.BASS)
                                    .noCollision()
                                    .strength(0.5F)
                                    .ignitedByLava()
                                    .pushReaction(PushReaction.POPPED)
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            ladder = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_ladder",
                    settings -> new LadderBlock(
                            settings
                                    .strength(0.4F)
                                    .sound(SoundType.LADDER)
                                    .noOcclusion()
                                    .pushReaction(PushReaction.POPPED)
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            sign = UnifiedRegistry.registerBlock(
                    MOD_ID,
                    baseName + "_sign",
                    settings -> new Signs.EdenStandingSignBlock(
                            woodType,
                            settings.mapColor(planks.defaultMapColor())
                    ),
                    false
            );
            wallSign = UnifiedRegistry.registerBlock(
                    MOD_ID,
                    baseName + "_wall_sign",
                    settings -> new Signs.EdenWallSignBlock(
                            woodType,
                            settings
                                    .mapColor(planks.defaultMapColor())
                                    .overrideLootTable(sign.getLootTable())
                                    .overrideDescription(sign.getDescriptionId())
                    ),
                    false
            );
            UnifiedRegistry.registerItem(
                    MOD_ID,
                    baseName + "_sign",
                    settings -> new StandingAndWallBlockItem(
                            sign,
                            wallSign,
                            Direction.DOWN,
                            settings
                    ),
                    new Item.Properties()
                            .stacksTo(16).setId(
                                    ResourceKey.create(Registries.ITEM, EdenRing.of(baseName + "_sign"))
                            ).useBlockDescriptionPrefix()
                            .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE)
                            .signText()
            );
            hangingSign = UnifiedRegistry.registerBlock(
                    MOD_ID,
                    baseName + "_hanging_sign",
                    settings -> new Signs.EdenCeilingHangingSignBlock(
                            woodType,
                            settings.mapColor(planks.defaultMapColor())
                    ),
                    false
            );
            wallHangingSign = UnifiedRegistry.registerBlock(
                    MOD_ID,
                    baseName + "_wall_hanging_sign",
                    settings -> new Signs.EdenWallHangingSignBlock(
                            woodType,
                            settings
                                    .overrideLootTable(hangingSign.getLootTable())
                                    .overrideDescription(hangingSign.getDescriptionId())
                                    .mapColor(planks.defaultMapColor())
                    ),
                    false
            );
            UnifiedRegistry.registerItem(
                    MOD_ID,
                    baseName + "_hanging_sign",
                    settings -> new HangingSignItem(
                            hangingSign,
                            wallHangingSign,
                            settings
                    ),
                    new Item.Properties()
                            .stacksTo(16).setId(
                                    ResourceKey.create(Registries.ITEM, EdenRing.of(baseName + "_hanging_sign"))
                            ).useBlockDescriptionPrefix()
                            .cookingFuel(ContextIntProviders.COOKING_TIME_HANGING_SIGNS)
                            .signText()
            );
            shelf = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_shelf",
                    settings -> new Shelf(
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .sound(SoundType.SHELF)
                                    .ignitedByLava()
                                    .strength(2.0F, 3.0F)
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            chest = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_chest",
                    settings -> new Chest(
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            craftingTable = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_crafting_table",
                    settings -> new CraftingTable(
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            barrel = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_barrel",
                    settings -> new Barrel(
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );
            composter = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_composter",
                    settings -> new ComposterBlock(
                            settings.mapColor(planks.defaultMapColor())
                                    .strength(0.6F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );

            bookshelf = UnifiedRegistry.registerSpecialBlockItem(
                    MOD_ID,
                    baseName + "_bookshelf",
                    settings -> new Block(
                            settings.mapColor(planks.defaultMapColor())
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(1.5F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava()
                    ),
                    (block, id) -> new BlockItem(
                            block,
                            new Item.Properties()
                                    .setId(id.item())
                                    .useBlockDescriptionPrefix()
                                    .requiredFeatures(block.requiredFeatures())
                                    .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)
                    )
            );

            for (Block block : Arrays.asList(log, strippedLog, wood, strippedWood)) {
                FlammableBlockRegistry.getDefaultInstance().add(block, 5, 5);
            }
            for (Block block : Arrays.asList(planks, slab, stairs, fence, gate)) {
                FlammableBlockRegistry.getDefaultInstance().add(block, 5, 20);
            }
            FlammableBlockRegistry.getDefaultInstance().add(shelf, 30, 20);
            FlammableBlockRegistry.getDefaultInstance().add(bookshelf, 30, 20);

            blocks = Arrays.asList(
                    log,
                    strippedLog,
                    wood,
                    strippedWood,
                    planks,
                    slab,
                    stairs,
                    door,
                    trapdoor,
                    fence,
                    gate,
                    button,
                    pressurePlate,
                    ladder,
                    sign,
                    hangingSign,
                    shelf,
                    chest,
                    craftingTable,
                    barrel,
                    composter,
                    bookshelf
            );
        }

        public Properties applyLogSettings(Properties settings) {
            return settings
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(this.logSounds)
                    .strength(2.0F)
                    .ignitedByLava();
        }

        public Properties applyPlankSettings(Properties settings) {
            return settings
                    .mapColor(this.woodColor)
                    .instrument(NoteBlockInstrument.BASS)
                    .sound(this.woodType.soundType())
                    .strength(2.0F, 3.0F)
                    .ignitedByLava();
        }
    }

    public static WoodType createWoodType(String name) {
        SoundType soundGroup = createWoodSoundGroup(name);

        return (new WoodTypeBuilder())
                .soundType(soundGroup)
                .hangingSignSoundType(createWoodSoundGroup(name + "_hanging_sign"))
                .fenceGateCloseSound(UnifiedRegistry.registerSound(MOD_ID, "block." + name + "_fence_gate.close"))
                .fenceGateOpenSound(UnifiedRegistry.registerSound(MOD_ID,"block." + name + "_fence_gate.open"))
                .register(EdenRing.of(name), createWoodSetType(name, soundGroup));
    }

    private static BlockSetType createWoodSetType(String name, SoundType soundGroup) {
        return (new BlockSetTypeBuilder())
                .openableByHand(true)
                .openableByWindCharge(true)
                .buttonActivatedByArrows(true)
                .pressurePlateActivationRule(BlockSetType.PressurePlateSensitivity.EVERYTHING)
                .soundType(soundGroup)
                .doorCloseSound(UnifiedRegistry.registerSound(MOD_ID,"block." + name + "_door.close"))
                .doorOpenSound(UnifiedRegistry.registerSound(MOD_ID,"block." + name + "_door.open"))
                .trapdoorCloseSound(UnifiedRegistry.registerSound(MOD_ID,"block." + name + "_trapdoor.close"))
                .trapdoorCloseSound(UnifiedRegistry.registerSound(MOD_ID,"block." + name + "_trapdoor.open"))
                .pressurePlateClickOffSound(
                        UnifiedRegistry.registerSound(MOD_ID,"block." + name + "_pressure_plate.click_off")
                ).pressurePlateClickOnSound(
                        UnifiedRegistry.registerSound(MOD_ID,"block." + name + "_pressure_plate.click_on")
                ).register(EdenRing.of(name));

    }

    private static SoundType createWoodSoundGroup(String name) {
        return new SoundType(
                1.0F,
                1.0F,
                UnifiedRegistry.registerSound(MOD_ID,"block." + name + ".break"),
                UnifiedRegistry.registerSound(MOD_ID,"block." + name + ".step"),
                UnifiedRegistry.registerSound(MOD_ID,"block." + name + ".place"),
                UnifiedRegistry.registerSound(MOD_ID,"block." + name + ".hit"),
                UnifiedRegistry.registerSound(MOD_ID,"block." + name + ".fall")
        );
    }

}
