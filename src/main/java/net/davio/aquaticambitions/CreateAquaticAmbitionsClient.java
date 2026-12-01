package net.davio.aquaticambitions;

import net.createmod.ponder.foundation.PonderIndex;
import net.davio.aquaticambitions.ponder.CAAPonderPlugin;
import net.davio.aquaticambitions.registry.CAAPartials;
import net.fabricmc.api.ClientModInitializer;

public class CreateAquaticAmbitionsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        CAAPartials.init();
        PonderIndex.addPlugin(new CAAPonderPlugin());
    }
}
