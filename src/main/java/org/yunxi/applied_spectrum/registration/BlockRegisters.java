package org.yunxi.applied_spectrum.registration;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.yunxi.applied_spectrum.AppliedSpectrum;
import org.yunxi.applied_spectrum.block.CrystalPatternProviderBlock;

public class BlockRegisters {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AppliedSpectrum.MODID);
    public static final DeferredRegister.Items BLOCK_ITEMS = DeferredRegister.createItems(AppliedSpectrum.MODID);

    // CMY Shard Pattern Provider (existing concept, now registered)
    public static final DeferredBlock<Block> CMY_SHARD_PATTERN_PROVIDER = BLOCKS.register(
            "cmy_shard_pattern_provider",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(2.2f, 11.0f)
                    .pushReaction(PushReaction.BLOCK)
                    .requiresCorrectToolForDrops())
    );

    // Crystal Pattern Provider
    public static final DeferredBlock<CrystalPatternProviderBlock> CRYSTAL_PATTERN_PROVIDER = BLOCKS.register(
            "crystal_pattern_provider",
            CrystalPatternProviderBlock::new
    );

    // Block items
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AppliedSpectrum.MODID);

    public static final var CRYSTAL_PATTERN_PROVIDER_ITEM = ITEMS.register(
            "crystal_pattern_provider",
            () -> new BlockItem(CRYSTAL_PATTERN_PROVIDER.get(), new Item.Properties())
    );

    public static void init(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }
}
