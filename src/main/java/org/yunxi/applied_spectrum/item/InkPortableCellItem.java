package org.yunxi.applied_spectrum.item;

import appeng.items.storage.StorageTier;
import appeng.items.tools.powered.PortableCellItem;
import net.minecraft.world.inventory.MenuType;
import org.yunxi.applied_spectrum.ae2.stacks.AEInkTypes;

public class InkPortableCellItem extends PortableCellItem {
    public InkPortableCellItem( MenuType<?> menuType, StorageTier tier, Properties props, int defaultColor) {
        super(AEInkTypes.INSTANCE, 16, menuType, tier, props, defaultColor);
    }
}
