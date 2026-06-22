package org.yunxi.applied_spectrum.ae2.stacks;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.dafuqs.spectrum.api.energy.color.InkColor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class AEInkKey extends AEKey {
    public static final MapCodec<AEInkKey> MAP_CODEC = RecordCodecBuilder.mapCodec(aeInkKeyInstance ->
            aeInkKeyInstance.group(
                    InkColor.CODEC.fieldOf("color").forGetter(AEInkKey::getInkColor)
            ).apply(aeInkKeyInstance, AEInkKey::new)
    );
    public static final Codec<AEInkKey> CODEC = MAP_CODEC.codec();

    private final InkColor inkColor;

    private AEInkKey(InkColor inkColors) {
        this.inkColor = inkColors;
    }

    public static AEInkKey of(InkColor inkColor) {
        if (inkColor == null) return null;
        return new AEInkKey(inkColor);
    }

    public InkColor getInkColor() {
        return inkColor;
    }

    @Override
    public AEKeyType getType() {
        return AEInkTypes.INSTANCE;
    }

    @Override
    public AEKey dropSecondary() {
        return this;
    }

    @Override
    public CompoundTag toTag(HolderLookup.Provider registries) {
        return (CompoundTag) CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), this).getOrThrow();
    }

    @Override
    public Object getPrimaryKey() {
        return inkColor;
    }

    @Override
    public ResourceLocation getId() {
        return inkColor.getID();
    }

    @Override
    public void writeToPacket(RegistryFriendlyByteBuf data) {
        data.writeResourceLocation(inkColor.getID());
    }

    public static AEInkKey fromPacket(RegistryFriendlyByteBuf data) {
        ResourceLocation id = data.readResourceLocation();
        return InkColor.ofId(id)
                .map(AEInkKey::new)
                .orElseThrow();
    }

    @Override
    protected Component computeDisplayName() {
        return inkColor.getName();
    }

    @Override
    public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {}

    @Override
    public boolean hasComponents() {
        return false;
    }

    @Override
    public int hashCode() {
        return inkColor.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AEInkKey other)) return false;
        return inkColor.equals(other.inkColor);
    }

    @Override
    public String toString() {
        return inkColor.toString();
    }
}
