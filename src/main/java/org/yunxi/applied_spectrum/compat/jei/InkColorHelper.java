package org.yunxi.applied_spectrum.compat.jei;

import de.dafuqs.spectrum.api.energy.color.InkColor;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientType;
import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

@SuppressWarnings("removal")
@JeiPlugin
public class InkColorHelper implements IIngredientHelper<InkColor> {
    @Override
    public IIngredientType<InkColor> getIngredientType() {
        return new InkColorIngredientType();
    }

    @Override
    public String getDisplayName(InkColor ingredient) {
        return ingredient.toString();
    }

    @Override
    public String getUniqueId(InkColor ingredient, UidContext context) {
        return getResourceLocation(ingredient).toString();
    }


    @Override
    public ResourceLocation getResourceLocation(InkColor ingredient) {
        return ingredient.getID();
    }

    @Override
    public InkColor copyIngredient(InkColor ingredient) {
        return ingredient;
    }

    @Override
    public String getErrorInfo(@Nullable InkColor ingredient) {
        if (ingredient == null) {
            return "null";
        }
        return "InkColor{id=" + ingredient.getID() + "}";
    }


}
