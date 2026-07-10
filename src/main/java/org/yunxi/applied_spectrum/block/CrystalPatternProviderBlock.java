package org.yunxi.applied_spectrum.block;

import appeng.block.crafting.PatternProviderBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import org.yunxi.applied_spectrum.blockentity.CrystalPatternProviderBlockEntity;
import org.yunxi.applied_spectrum.registration.BlockEntityRegisters;

public class CrystalPatternProviderBlock extends PatternProviderBlock {

    public CrystalPatternProviderBlock() {
        super(Properties.of()
                .strength(2.2f, 11.0f)
                .sound(SoundType.METAL)
                .requiresCorrectToolForDrops());
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CrystalPatternProviderBlockEntity(
                BlockEntityRegisters.CRYSTAL_PATTERN_PROVIDER.get(),
                pos, state);
    }

    @Override
    protected InteractionResult useItemOn(
            ItemStack stack, BlockState state, Level level,
            BlockPos pos, Player player, InteractionHand hand,
            BlockHitResult hitResult) {

        // Allow dyeing the Crystal Pattern Provider
        if (!stack.isEmpty()) {
            DyeColor dyeColor = getDyeColorFromStack(stack);
            if (dyeColor != null && level.getBlockEntity(pos) instanceof CrystalPatternProviderBlockEntity be) {
                if (be.getColor() != dyeColor) {
                    if (!level.isClientSide()) {
                        be.setColor(dyeColor);
                        if (!player.isCreative()) {
                            stack.shrink(1);
                        }
                    }
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    /**
     * Extracts DyeColor from an item stack, if the item is a dye.
     */
    @Nullable
    private static DyeColor getDyeColorFromStack(ItemStack stack) {
        // Check common dye tags
        for (DyeColor dye : DyeColor.values()) {
            String tagName = "c:dyes/" + dye.getSerializedName();
            if (stack.is(net.minecraft.tags.ItemTags.create(
                    net.minecraft.resources.ResourceLocation.parse(tagName)))) {
                return dye;
            }
        }
        return null;
    }
}
