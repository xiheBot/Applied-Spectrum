package org.yunxi.applied_spectrum.compat.jei;

import de.dafuqs.spectrum.api.energy.color.InkColor;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.IIngredientRenderer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.List;


@JeiPlugin
public class InkColorRenderer implements IIngredientRenderer<InkColor> {
    @Override
    public void render(GuiGraphics guiGraphics, InkColor ink) {
        int color = ink.getColorInt() | 0xFF000000;
        guiGraphics.fill(0, 0, 16, 16, 0x44FFFFFF);
        guiGraphics.fill(1, 1, 15, 15, color);
    }

    @Override
    public List<Component> getTooltip(InkColor ink, TooltipFlag flag) {
        return List.of(ink.getColoredName());
    }
}
