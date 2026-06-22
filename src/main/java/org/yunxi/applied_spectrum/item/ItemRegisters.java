package org.yunxi.applied_spectrum.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.yunxi.applied_spectrum.AppliedSpectrum;

public class ItemRegisters {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AppliedSpectrum.MODID);

    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_1K = ITEMS.register(
            "ink_storage_cell_1k",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 0.5, 1, 8)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_4K = ITEMS.register(
            "ink_storage_cell_4k",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 1.0, 4, 32)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_16K = ITEMS.register(
            "ink_storage_cell_16k",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 1.5, 16, 128)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_64K = ITEMS.register(
            "ink_storage_cell_64k",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 2.0, 64, 512)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_256K = ITEMS.register(
            "ink_storage_cell_256k",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 2.5, 256, 2048)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_1M = ITEMS.register(
            "ink_storage_cell_1m",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 3.0, 1024, 8192)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_4M = ITEMS.register(
            "ink_storage_cell_4m",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 3.5, 4096, 32768)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_16M = ITEMS.register(
            "ink_storage_cell_16m",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 4.0, 16384, 131072)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_64M = ITEMS.register(
            "ink_storage_cell_64m",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 4.5, 65536, 524288)
    );
    public static final DeferredItem<InkStorageCellItem> INK_STORAGE_CELL_256m = ITEMS.register(
            "ink_storage_cell_256m",
            () -> new InkStorageCellItem(new Item.Properties().stacksTo(1), 5.0, 262144, 2097152)
    );

    public static final DeferredItem<InkP2PItem> INK_P2P_TUNNEL = ITEMS.register(
            "ink_p2p_tunnel",
            () -> new InkP2PItem(new Item.Properties().stacksTo(1))
    );

    public static void init(IEventBus bus) {
        ITEMS.register(bus);
    }
}
