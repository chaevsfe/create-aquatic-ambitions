package net.davio.aquaticambitions.registry;

import net.createmod.catnip.gui.element.ScreenElement;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

@Environment(EnvType.CLIENT)
public final class CAAEffectIcons {

    public static final ScreenElement
            I_CONDUIT_POWER = of(MobEffects.CONDUIT_POWER),
            I_FIRE_RES = of(MobEffects.FIRE_RESISTANCE);

    private CAAEffectIcons() {
    }

    private static ScreenElement of(MobEffect effect) {
        return (graphics, x, y) -> graphics.blit(x, y, 0, 16, 16, Minecraft.getInstance().getMobEffectTextures().get(effect));
    }
}
