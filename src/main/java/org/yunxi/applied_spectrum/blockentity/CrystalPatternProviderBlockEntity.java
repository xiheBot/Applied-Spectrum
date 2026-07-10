package org.yunxi.applied_spectrum.blockentity;

import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.helpers.patternprovider.PatternProviderLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.yunxi.applied_spectrum.helpers.patternprovider.ShardPatternProviderLogic;

public class CrystalPatternProviderBlockEntity extends PatternProviderBlockEntity {

    private static final String TAG_COLOR = "crystal_color";
    private static final String TAG_LEVEL = "crystal_level";

    @Nullable
    private DyeColor color;
    private int level;
    private ShardPatternProviderLogic shardLogic;

    public CrystalPatternProviderBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
        this.color = null;
        this.level = 1;
    }

    public void setColor(@Nullable DyeColor color) {
        this.color = color;
        this.shardLogic = null;
        setChanged();
    }

    @Nullable
    public DyeColor getColor() {
        return color;
    }

    public void setLevel(int level) {
        this.level = Math.max(1, level);
        this.shardLogic = null;
        setChanged();
    }

    public int getLevel() {
        return level;
    }

    @Override
    public PatternProviderLogic getLogic() {
        if (shardLogic == null) {
            shardLogic = new ShardPatternProviderLogic(getMainNode(), this, color, level);
        }
        return shardLogic;
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (color != null) {
            tag.putInt(TAG_COLOR, color.getId());
        }
        tag.putInt(TAG_LEVEL, level);
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains(TAG_COLOR)) {
            this.color = DyeColor.byId(tag.getInt(TAG_COLOR));
        } else {
            this.color = null;
        }
        this.level = tag.getInt(TAG_LEVEL);
        if (this.level < 1) this.level = 1;
        this.shardLogic = null;
    }
}
