package net.erzekawek.edenring.registry;

import net.erzekawek.veyl.blocks.vanillabases.*;
import net.erzekawek.edenring.EdenRing;
import net.erzekawek.edenring.blocks.entities.EdenPortalBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class EdenBlockEntities {
    public static final BlockEntityType<Signs.VeylSignBlockEntity> SIGN = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            EdenRing.of("sign"),
            FabricBlockEntityTypeBuilder.create(
                    Signs.VeylSignBlockEntity::new,
                    EdenBlocks.AURITIS_MATERIAL.sign,
                    EdenBlocks.AURITIS_MATERIAL.wallSign
            ).build(null));

    public static final BlockEntityType<Signs.VeylHangingSignBlockEntity> HANGING_SIGN = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            EdenRing.of("hanging_sign"),
            FabricBlockEntityTypeBuilder.create(
                    Signs.VeylHangingSignBlockEntity::new,
                    EdenBlocks.AURITIS_MATERIAL.hangingSign,
                    EdenBlocks.AURITIS_MATERIAL.wallHangingSign
            ).build(null));

    public static final BlockEntityType<Shelf.Entity> SHELF = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            EdenRing.of("shelf"),
            FabricBlockEntityTypeBuilder.create(
                    Shelf.Entity::new,
                    EdenBlocks.AURITIS_MATERIAL.shelf
            ).build(null));

    public static final BlockEntityType<Chest.Entity> CHEST = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            EdenRing.of("chest"),
            FabricBlockEntityTypeBuilder.create(
                    Chest.Entity::new,
                    EdenBlocks.AURITIS_MATERIAL_EXTRAS.chest
            ).build(null)
    );

    public static final BlockEntityType<Barrel.Entity> BARREL = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            EdenRing.of("barrel"),
            FabricBlockEntityTypeBuilder.create(
                    Barrel.Entity::new,
                    EdenBlocks.AURITIS_MATERIAL_EXTRAS.barrel
            ).build(null)
    );

    public final static BlockEntityType<EdenPortalBlockEntity> EDEN_PORTAL = register("eden_portal", FabricBlockEntityTypeBuilder.create(EdenPortalBlockEntity::new, EdenBlocks.PORTAL_CENTER));

    private static <T extends BlockEntity> BlockEntityType<T> register(String id, FabricBlockEntityTypeBuilder<T> builder) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, EdenRing.of(id), builder.build(null));
    }

    public static void init() {

    }
}
