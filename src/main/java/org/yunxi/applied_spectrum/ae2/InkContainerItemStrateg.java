package org.yunxi.applied_spectrum.ae2;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.config.Actionable;
import appeng.api.stacks.GenericStack;
import de.dafuqs.spectrum.api.energy.InkStorageItem;
import de.dafuqs.spectrum.api.energy.color.InkColor;
import de.dafuqs.spectrum.api.energy.color.InkColors;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.yunxi.applied_spectrum.ae2.stacks.AEInkKey;

public class InkContainerItemStrateg implements ContainerItemStrategy<AEInkKey, ItemStack> {

    @Override
    public @Nullable GenericStack getContainedStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;

        if (stack.getItem() instanceof InkStorageItem<?> inkStorageItem) {
            var energyStorage = inkStorageItem.getEnergyStorage(stack);
            if (energyStorage != null) {
                for (InkColor inkColor : InkColors.all()) {
                    if (energyStorage.getEnergy(inkColor) > 0) {
                        return new GenericStack(AEInkKey.of(inkColor), energyStorage.getEnergy(inkColor));
                    }
                }
            }

        }

        return null;
    }

    @Override
    public ItemStack findCarriedContext(Player player, AbstractContainerMenu menu) {
        var carried = menu.getCarried();
        if (carried.getItem() instanceof InkStorageItem<?>) {
            return carried;
        }
        return null;
    }

    @Override
    public long extract(ItemStack context, AEInkKey what, long amount, Actionable mode) {

        var inkStorageItem = (InkStorageItem<?>) context.getItem();
        var energyStorage = inkStorageItem.getEnergyStorage(context);
        long extr = Math.min(amount, energyStorage.getEnergy(what.getInkColor()));
        if (extr > 0 && mode == Actionable.MODULATE) {
            energyStorage.addEnergy(what.getInkColor(), -extr);
            inkStorageItem.setEnergyStorage(context, energyStorage);
        }
        return extr;
    }

    @Override
    public long insert(ItemStack context, AEInkKey what, long amount, Actionable mode) {
        var item = (InkStorageItem<?>) context.getItem();
        var storage = item.getEnergyStorage(context);
        var room = storage.getRoom(what.getInkColor());
        var inserted = Math.min(room, amount);
        if (inserted > 0 && mode == Actionable.MODULATE) {
            storage.addEnergy(what.getInkColor(), inserted);
            item.setEnergyStorage(context, storage);
        }
        return inserted;
    }

    @Override
    public void playFillSound(Player player, AEInkKey what) {

    }

    @Override
    public void playEmptySound(Player player, AEInkKey what) {

    }

    @Override
    public @Nullable GenericStack getExtractableContent(ItemStack context) {
        if (context.getItem() instanceof InkStorageItem<?> item) {
            var storage = item.getEnergyStorage(context);
            for (InkColor color : InkColors.all()) {
                var energy = storage.getEnergy(color);
                if (energy > 0) {
                    return new GenericStack(AEInkKey.of(color), energy);
                }
            }
        }
        return null;
    }
}
