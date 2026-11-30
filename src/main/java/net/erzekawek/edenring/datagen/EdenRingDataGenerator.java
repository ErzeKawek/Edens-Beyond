package net.erzekawek.edenring.datagen;

import net.erzekawek.edenring.registry.EdenFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class EdenRingDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(ModelProv::new);
		pack.addProvider(EdenRegistryProvider::new);
		pack.addProvider(EdenBlockTagProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(
				Registries.FEATURE,
				EdenFeatures.Configured::bootstrap
		);
		registryBuilder.add(
				Registries.PLACED_FEATURE,
				EdenFeatures.Placed::bootstrap
		);
	}
}
