package org.yunxi.applied_spectrum.registration;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.yunxi.applied_spectrum.AppliedSpectrum;
import org.yunxi.applied_spectrum.block.CrystalPatternProviderBlock;
import org.yunxi.applied_spectrum.blockentity.CMYShardPatternProviderBlockEntity;
import org.yunxi.applied_spectrum.blockentity.CrystalPatternProviderBlockEntity;

import java.util.function.Supplier;

public class BlockEntityRegisters {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, AppliedSpectrum.MODID);

    public static final Supplier<BlockEntityType<CMYShardPatternProviderBlockEntity>> CMY_SHARD_PATTERN_PROVIDER =
            BLOCK_ENTITY_TYPES.register("cmy_shard_pattern_provider",
                    () -> BlockEntityType.Builder.of(
                            CMYShardPatternProviderBlockEntity::new,
                            BlockRegisters.CMY_SHARD_PATTERN_PROVIDER.get()
                    ).build(null));

    public static final Supplier<BlockEntityType<CrystalPatternProviderBlockEntity>> CRYSTAL_PATTERN_PROVIDER =
            BLOCK_ENTITY_TYPES.register("crystal_pattern_provider",
                    () -> BlockEntityType.Builder.of(
                            CrystalPatternProviderBlockEntity::new,
                            BlockRegisters.CRYSTAL_PATTERN_PROVIDER.get()
                    ).build(null));

    public static void init(IEventBus bus) {
        BLOCK_ENTITY_TYPES.register(bus);
    }
}
