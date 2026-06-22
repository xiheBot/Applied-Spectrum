package org.yunxi.applied_spectrum.compat.jei;

import de.dafuqs.spectrum.api.energy.color.InkColor;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.IIngredientType;
import org.jetbrains.annotations.Nullable;
import org.yunxi.applied_spectrum.AppliedSpectrum;

import java.util.Optional;

@JeiPlugin
public class SpectrumInkJEIType implements IIngredientType<InkColor> {
    @Override
    public Class<? extends InkColor> getIngredientClass() {
        return InkColor.class;
    }

    @Override
    public Optional<InkColor> castIngredient(@Nullable Object ingredient) {
        return IIngredientType.super.castIngredient(ingredient);

    }
}
