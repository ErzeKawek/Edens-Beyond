package net.erzekawek.edenring.registry;

import net.erzekawek.edenring.EdenRing;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class EdenItemGroup {

    private static final List<Predicate<String>> GROUPS = List.of(
            p -> p.startsWith("auritis")
    );


    private static int groupOf(Identifier id) {
        String path = id.getPath();
        for (int i = 0; i < GROUPS.size(); i++) {
            if (GROUPS.get(i).test(path)) return i;
        }
        return GROUPS.size();
    }

    public static final CreativeModeTab EDEN_ITEMGROUP = register("fondest_memories_tab",
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.edenring.edenring"))
                    .icon(() -> new ItemStack(EdenBlocks.GRAVILITE_BLOCK))
                    .displayItems((displayContext, output) -> BuiltInRegistries.ITEM.keySet()
                            .stream()
                            .filter(id -> id.getNamespace().equals(EdenRing.MOD_ID))
                            .sorted(Comparator.comparingInt(EdenItemGroup::groupOf).thenComparingInt(id -> BuiltInRegistries.ITEM.getId(BuiltInRegistries.ITEM.getValue(id))))
                            .map(BuiltInRegistries.ITEM::getValue)
                            .forEach(output::accept))
                    .build());

    public static <T extends CreativeModeTab> T register(String name, T itemGroup) {
        return Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, EdenRing.of(name),
                itemGroup);
    }

    public static void initialize() {
    }
}
