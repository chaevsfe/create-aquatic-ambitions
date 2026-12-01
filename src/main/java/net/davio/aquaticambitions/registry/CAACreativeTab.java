package net.davio.aquaticambitions.registry;

import net.davio.aquaticambitions.CreateAquaticAmbitions;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

public class CAACreativeTab {
        public static final ResourceKey<CreativeModeTab> CREATIVE_TAB =
                ResourceKey.create(Registries.CREATIVE_MODE_TAB, CreateAquaticAmbitions.asResource("base"));

        public CAACreativeTab() {}

        public static void register() {
        }

        static {
            Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CREATIVE_TAB, FabricItemGroup.builder()
                    .title(Component.translatableWithFallback("itemGroup.create_aquatic_ambitions", "Create: Aquatic Ambitions"))
                    .icon(() -> CAAItems.PRISMARINE_ALLOY.asStack())
                    .displayItems((params,output)-> {
                        output.accept(CAAItems.PRISMARINE_ALLOY);
                        output.accept(CAABlocks.PRISMARINE_ALLOY_BLOCK);
                        output.accept(CAAItems.PRISMARINE_ALLOY_ROD);
                        output.accept(CAABlocks.MECHANICAL_CONDUIT);
                        output.accept(CAAItems.SUSPICIOUS_ROCK);
                        output.accept(CAAItems.SPIKY_SHELL);
                        output.accept(CAAItems.CALCIUM_RICH_POWDER);
                    }).build());
        }

}
