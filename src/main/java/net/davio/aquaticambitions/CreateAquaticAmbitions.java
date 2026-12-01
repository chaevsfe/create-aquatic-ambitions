package net.davio.aquaticambitions;

import com.simibubi.create.foundation.data.CreateRegistrate;
import net.createmod.catnip.lang.LangBuilder;
import net.davio.aquaticambitions.content.logistics.CAAItemAttributes;
import net.davio.aquaticambitions.infrastructure.config.CAAConfigs;
import net.davio.aquaticambitions.infrastructure.loot.CAALootModifiers;
import net.davio.aquaticambitions.registry.*;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;

public class CreateAquaticAmbitions implements ModInitializer {
    public static final String MODID = "create_aquatic_ambitions";

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(CreateAquaticAmbitions.MODID);

    @Override
    public void onInitialize() {
        CAAConfigs.register();

        registerEntries();
        REGISTRATE.register();

        CAAFanProcessingTypes.init();
    }

    private void registerEntries() {
        CAAItems.register();
        CAABlocks.register();
        CAABlockEntityTypes.register();
        CAATags.init();
        CAARecipeTypes.register();
        CAAItemAttributes.register();
        CAALootModifiers.register();
        CAACreativeTab.register();
    }

    public static LangBuilder lang() {
        return new LangBuilder(MODID);
    }

    public static ResourceLocation asResource(String path) {
        return new ResourceLocation(MODID,path);
    }
}
