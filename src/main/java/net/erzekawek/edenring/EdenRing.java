package net.erzekawek.edenring;

import net.erzekawek.edenring.registry.EdenBlockEntities;
import net.erzekawek.edenring.registry.EdenBlocks;
import net.erzekawek.edenring.registry.EdenFeatures;
import net.erzekawek.edenring.registry.EdenTags;
import net.fabricmc.api.ModInitializer;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EdenRing implements ModInitializer {
	public static final String MOD_ID = "edenring";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	public static final ResourceKey<DimensionType> EDEN_RING_TYPE_KEY = ResourceKey.create(Registries.DIMENSION_TYPE, of(MOD_ID));
	public static final ResourceKey<Level> EDEN_RING_KEY = ResourceKey.create(Registries.DIMENSION, of(MOD_ID));

	@Override
	public void onInitialize() {

		EdenBlocks.init();
		EdenBlockEntities.init();
		EdenFeatures.register();
		EdenTags.init();
		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier of(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
