package org.yunxi.applied_spectrum.ae2.stacks;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import org.yunxi.applied_spectrum.AppliedSpectrum;

import java.util.Objects;

public class AEInkTypes extends AEKeyType {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(AppliedSpectrum.MODID, "ink_color");
    public static final AEInkTypes INSTANCE = new AEInkTypes();

    private AEInkTypes() {
        super(ID, AEInkKey.class, Component.translatable("applied_spectrum.ink_color.type"));
    }

    @Override
    public int getAmountPerOperation() {
        return 8000;
    }

    @Override
    public MapCodec<? extends AEKey> codec() {
        return AEInkKey.MAP_CODEC;
    }

    @Override
    public @Nullable AEKey readFromPacket(RegistryFriendlyByteBuf input) {
        Objects.requireNonNull(input);
        return AEInkKey.fromPacket(input);
    }

    @Override
    public int getAmountPerByte() {
        return 8000;
    }

}
