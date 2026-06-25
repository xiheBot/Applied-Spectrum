package org.yunxi.applied_spectrum.compat.jei;

import appeng.api.networking.security.IActionSource;
import com.google.common.collect.Lists;
import de.dafuqs.spectrum.api.energy.color.InkColor;
import de.dafuqs.spectrum.api.energy.color.InkColors;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IModIngredientRegistration;
import net.minecraft.resources.ResourceLocation;
import org.yunxi.applied_spectrum.AppliedSpectrum;

import java.util.ArrayList;
import java.util.List;


@JeiPlugin
public class AppliedSpectrumJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(AppliedSpectrum.MODID, "jei_plugin");
    }

    @Override
    public void registerIngredients(IModIngredientRegistration registration) {
        List<InkColor> all = Lists.newArrayList(InkColors.all());
        registration.register(
                new InkColorIngredientType(),
                all,
                new InkColorHelper(),
                new InkColorRenderer(),
                InkColor.CODEC
        );

        IModPlugin.super.registerIngredients(registration);
    }
}
