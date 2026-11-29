package net.erzekawek.edenring.registry;

import net.erzekawek.edenring.EdenRing;
import net.erzekawek.edenring.world.features.terrain.SmallIslandFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;

import java.util.List;

public class EdenFeatures {

    public class Configured {

        public static final ResourceKey<Feature> SMALL_ISLAND = of("small_island");

        public static void bootstrap(BootstrapContext<Feature> context) {
            HolderGetter<Feature> lookup = context.lookup(
                    Registries.FEATURE
            );
            HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);

            context.register(SMALL_ISLAND, new SmallIslandFeature());
        }

        public static void initialize() {
            Registry.register(
                    BuiltInRegistries.FEATURE_TYPE,
                    EdenRing.of("lumecorn"),
                    SmallIslandFeature.CODEC
            );
        }

        public static ResourceKey<Feature> of(String id) {
            return ResourceKey.create(Registries.FEATURE, EdenRing.of(id));
        }
    }

    public class Placed {

        public static final ResourceKey<PlacedFeature> SMALL_ISLAND = of("small_island");

        public static void bootstrap(BootstrapContext<PlacedFeature> context) {

            var configuredFeatures = context.lookup(Registries.FEATURE);

            context.register(
                    SMALL_ISLAND,
                    new PlacedFeature(
                            configuredFeatures.getOrThrow(Configured.SMALL_ISLAND),
                            List.of(
                                    RarityFilter.onAverageOnceEvery(50),
                                    InSquarePlacement.spread(),
                                    BiomeFilter.biome()
                            )
                    )
            );
        }

        public static ResourceKey<PlacedFeature> of(String id) {
            return ResourceKey.create(Registries.PLACED_FEATURE, EdenRing.of(id));
        }

    }

    public static void register() {
        Configured.initialize();

    }

    public static boolean placeInWorld(ResourceKey<Feature> key, ServerLevel level,
                                       BlockPos pos, RandomSource random) {
        return level.registryAccess().lookupOrThrow(Registries.FEATURE)
                .get(key)
                .map(holder -> holder.value()
                        .place(level, level.getChunkSource().getGenerator(), random, pos))
                .orElse(false);
    }
}
