package org.yunxi.applied_spectrum.ae2;

import appeng.api.networking.IGridNodeListener;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import appeng.parts.p2p.P2PModels;
import appeng.parts.p2p.P2PTunnelPart;
import de.dafuqs.spectrum.api.energy.InkStorageBlockEntity;
import de.dafuqs.spectrum.api.energy.color.InkColor;
import de.dafuqs.spectrum.api.energy.color.InkColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.yunxi.applied_spectrum.AppliedSpectrum;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InkP2PTunnelPar extends P2PTunnelPart<InkP2PTunnelPar> {

    private static final P2PModels MODELS = new P2PModels(
            ResourceLocation.fromNamespaceAndPath(AppliedSpectrum.MODID, "part/p2p/p2p_tunnel_ink")
    );

    private final Map<InkColor, Long> buffer = new HashMap<>();

    @PartModels
    public static List<IPartModel> getModels() {
        return MODELS.getModels();
    }

    public InkP2PTunnelPar(IPartItem<?> partItem) {
        super(partItem);
    }

    @Override
    public IPartModel getStaticModels() {
        return MODELS.getModel(this.isPowered(), this.isActive());
    }

    @Override
    protected float getPowerDrainPerTick() {
        return 0.5f;
    }

    private void pullFromAdjacent() {
        var target = getAdjacentBlockEntity();
        if (target instanceof InkStorageBlockEntity<?> storageBE) {
            var storage = storageBE.getEnergyStorage();
            var didWork = false;
            for (InkColor color : InkColors.all()) {
                long energy = storage.getEnergy(color);
                if (energy <= 0) continue;
                long drained = storage.drainEnergy(color, energy);
                if (drained > 0) {
                    buffer.merge(color, drained, Long::sum);
                    didWork = true;
                }
            }
            if (didWork) {
                target.setChanged();
                var level = this.getBlockEntity().getLevel();
                if (level != null) {
                    var tPos = this.getBlockEntity().getBlockPos().relative(this.getSide());
                    level.sendBlockUpdated(tPos, level.getBlockState(tPos), level.getBlockState(tPos), 3);
                }
            }
        }
    }

    private void pushBufferToAdjacent() {
        var target = getAdjacentBlockEntity();
        if (target instanceof InkStorageBlockEntity<?> storageBE) {
            var storage = storageBE.getEnergyStorage();
            var didWork = false;
            for (var entry : buffer.entrySet()) {
                InkColor color = entry.getKey();
                long amount = entry.getValue();
                if (amount <= 0) continue;
                long room = storage.getRoom(color);
                long toPush = Math.min(amount, room);
                if (toPush > 0) {
                    storage.addEnergy(color, toPush);
                    entry.setValue(amount - toPush);
                    didWork = true;
                }
            }
            if (didWork) {
                target.setChanged();
                var level = this.getBlockEntity().getLevel();
                if (level != null) {
                    var tPos = this.getBlockEntity().getBlockPos().relative(this.getSide());
                    level.sendBlockUpdated(tPos, level.getBlockState(tPos), level.getBlockState(tPos), 3);
                }
            }
        }
    }

    private BlockEntity getAdjacentBlockEntity() {
        var level = this.getBlockEntity().getLevel();
        if (level == null) return null;
        var pos = this.getBlockEntity().getBlockPos().relative(this.getSide());
        return level.getBlockEntity(pos);
    }

    private void sendBufferToOutputs() {
        var validOutputs = this.getOutputs().stream()
                .filter(o -> o.getAdjacentBlockEntity() instanceof InkStorageBlockEntity<?>)
                .toList();
        if (validOutputs.isEmpty()) return;

        long n = validOutputs.size();
        var perOutput = new HashMap<InkColor, Long>();
        for (var entry : buffer.entrySet()) {
            perOutput.put(entry.getKey(), entry.getValue() / n);
        }

        for (InkP2PTunnelPar output : validOutputs) {
            output.receiveFromInput(new HashMap<>(perOutput));
        }
        this.buffer.clear();
    }

    private void receiveFromInput(Map<InkColor, Long> incoming) {
        for (var entry : incoming.entrySet()) {
            this.buffer.merge(entry.getKey(), entry.getValue(), Long::sum);
        }
        pushBufferToAdjacent();
    }

    @Override
    private boolean hasValidOutput() {
        return this.getOutputs().stream()
                .anyMatch(o -> o.getAdjacentBlockEntity() instanceof InkStorageBlockEntity<?>);
    }

    @Override
    public void onTunnelNetworkChange() {
        if (this.isOutput()) {
            pushBufferToAdjacent();
        } else if (hasValidOutput()) {
            pullFromAdjacent();
            sendBufferToOutputs();
        }
    }

    @Override
    public void onNeighborChanged(BlockGetter level, BlockPos pos, BlockPos neighbor) {
        if (this.isOutput()) {
            pushBufferToAdjacent();
        } else if (hasValidOutput()) {
            pullFromAdjacent();
            sendBufferToOutputs();
        }
    }

    @Override
    protected void onMainNodeStateChanged(IGridNodeListener.State reason) {
        super.onMainNodeStateChanged(reason);
        if (getMainNode().hasGridBooted()) {
            onTunnelNetworkChange();
        }
    }

    @Override
    public void readFromNBT(CompoundTag tag, HolderLookup.Provider registries) {
        super.readFromNBT(tag, registries);
        buffer.clear();
        var bufferTag = tag.getCompound("InkBuffer");
        for (var key : bufferTag.getAllKeys()) {
            InkColor.ofIdString(key).ifPresent(color ->
                    buffer.put(color, bufferTag.getLong(key))
            );
        }
    }

    @Override
    public void writeToNBT(CompoundTag tag, HolderLookup.Provider registries) {
        super.writeToNBT(tag, registries);
        var bufferTag = new CompoundTag();
        for (var entry : buffer.entrySet()) {
            bufferTag.putLong(entry.getKey().getID().toString(), entry.getValue());
        }
        tag.put("InkBuffer", bufferTag);
    }
}