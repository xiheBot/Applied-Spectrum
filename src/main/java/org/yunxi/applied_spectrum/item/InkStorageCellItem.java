package org.yunxi.applied_spectrum.item;

import appeng.items.storage.BasicStorageCell;
import org.yunxi.applied_spectrum.ae2.stacks.AEInkTypes;

public class InkStorageCellItem extends BasicStorageCell {
    public InkStorageCellItem(Properties properties, double idleDrain, int kilobytes, int bytesPerType) {
        super(properties, idleDrain, kilobytes, bytesPerType, 16, AEInkTypes.INSTANCE);
    }
}
