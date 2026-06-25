package org.yunxi.applied_spectrum.compat.jei;

import de.dafuqs.spectrum.api.energy.color.InkColor;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.IIngredientType;

@JeiPlugin
public class InkColorIngredientType implements IIngredientType<InkColor> {
    @Override
    public Class<? extends InkColor> getIngredientClass() {
        return InkColor.class;
    }
}
