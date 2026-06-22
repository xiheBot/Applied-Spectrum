package org.yunxi.applied_spectrum.helpers.patternprovider;

import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridService;
import appeng.api.networking.IManagedGridNode;
import appeng.helpers.patternprovider.PatternProviderLogic;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.util.inv.AppEngInternalInventory;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class ShardPatternProviderLogic extends PatternProviderLogic {

    private static final WeakHashMap<IGrid, Map<DyeColor, Map<Integer, InternalInventory>>> map = new WeakHashMap<>();//IGrid，颜色，等级，ui

    private final DyeColor color;

    private final int level;

    private final int patternInventorySize;

    public ShardPatternProviderLogic(IManagedGridNode mainNode, PatternProviderLogicHost host, @Nullable DyeColor color, int level) {
        super(mainNode, host, 20 * level);
        this.color = color;
        this.level = level;
        this.patternInventorySize = 20 * level;
    }

    @Override
    public InternalInventory getPatternInv() {
        if (color == null) return super.getPatternInv();

        var grid = this.getGrid();
        if(grid == null) return super.getPatternInv();

        return map.computeIfAbsent(grid, g -> new HashMap<>())
                .computeIfAbsent(color, c -> new HashMap<>())
                .computeIfAbsent(level, i -> new AppEngInternalInventory(this, patternInventorySize));
    }
}
