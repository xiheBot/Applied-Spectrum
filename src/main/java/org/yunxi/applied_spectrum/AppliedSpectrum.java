package org.yunxi.applied_spectrum;

import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.behaviors.StackExportStrategy;
import appeng.api.behaviors.StackImportStrategy;
import appeng.api.behaviors.StackTransferContext;
import appeng.api.client.AEKeyRenderHandler;
import appeng.api.client.AEKeyRendering;
import appeng.api.config.Actionable;
import appeng.api.parts.PartModels;
import appeng.api.stacks.AEKey;
import appeng.items.parts.PartModelsHelper;
import com.mojang.blaze3d.vertex.PoseStack;
import de.dafuqs.spectrum.api.energy.InkStorageBlockEntity;
import de.dafuqs.spectrum.api.energy.color.InkColor;
import de.dafuqs.spectrum.api.energy.color.InkColors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.yunxi.applied_spectrum.ae2.InkContainerItemStrateg;
import org.yunxi.applied_spectrum.ae2.InkP2PTunnelPar;
import org.yunxi.applied_spectrum.ae2.stacks.AEInkKey;
import org.yunxi.applied_spectrum.ae2.stacks.AEInkTypes;
import org.yunxi.applied_spectrum.item.ItemRegisters;
import org.yunxi.applied_spectrum.registration.BlockEntityRegisters;
import org.yunxi.applied_spectrum.registration.BlockRegisters;

@SuppressWarnings("UnstableApiUsage")
@Mod(AppliedSpectrum.MODID)
public class AppliedSpectrum {
    public static final String MODID = "applied_spectrum";

    public AppliedSpectrum(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);

        // Register items, blocks, and block entities
        ItemRegisters.init(modEventBus);
        BlockRegisters.init(modEventBus);
        BlockEntityRegisters.init(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        PartModels.registerModels(PartModelsHelper.createModels(InkP2PTunnelPar.class));
        ContainerItemStrategy.register(AEInkTypes.INSTANCE, AEInkKey.class, new InkContainerItemStrateg());
        StackImportStrategy.register(AEInkTypes.INSTANCE, (level, pos, side) -> new StackImportStrategy() {
            @Override
            public boolean transfer(StackTransferContext context) {
                var blockEntity = level.getBlockEntity(pos);
                if (blockEntity instanceof InkStorageBlockEntity<?> picker) {
                    var storage = picker.getEnergyStorage();
                    var inventory = context.getInternalStorage().getInventory();
                    var didWork = false;
                    for (InkColor inkColor : InkColors.all()) {
                        var energy = storage.getEnergy(inkColor);
                        if (energy <= 0) continue;
                        var inserted = inventory.insert(AEInkKey.of(inkColor), energy, Actionable.MODULATE, context.getActionSource());
                        if (inserted > 0) {
                            storage.drainEnergy(inkColor, inserted);
                            blockEntity.setChanged();
                            level.sendBlockUpdated(pos, level.getBlockState(pos), level.getBlockState(pos), 3);
                            didWork = true;
                        }
                    }
                    return didWork;
                }
                return false;
            }
        });

        StackExportStrategy.register(AEInkTypes.INSTANCE, (level, pos, side) -> new StackExportStrategy() {

            @Override
            public long transfer(StackTransferContext context, AEKey what, long maxAmount) {
                var extracted = context.getInternalStorage().getInventory()
                        .extract(what, maxAmount, Actionable.MODULATE, context.getActionSource());
                if (extracted > 0) {
                    return push(what, extracted, Actionable.MODULATE);
                }
                return 0;
            }

            @Override
            public long push(AEKey what, long maxAmount, Actionable mode) {
                var blockEntity = level.getBlockEntity(pos);
                if (blockEntity instanceof InkStorageBlockEntity<?> storage) {
                    if (what instanceof AEInkKey key) {
                        var inkStorage = storage.getEnergyStorage();
                        var room = inkStorage.getRoom(key.getInkColor());
                        var toPush = Math.min(room, maxAmount);
                        if (toPush > 0 && mode == Actionable.MODULATE) {
                            inkStorage.addEnergy(key.getInkColor(), toPush);
                            blockEntity.setChanged();
                            level.sendBlockUpdated(pos, level.getBlockState(pos), level.getBlockState(pos), 3);
                        }
                        return toPush;
                    }
                }
                return 0;
            }
        });
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            AEKeyRendering.register(AEInkTypes.INSTANCE, AEInkKey.class, new AEKeyRenderHandler<>() {
                @Override
                public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, AEInkKey stack) {
                    int color = stack.getInkColor().getColorInt() | 0xFF000000;
                    guiGraphics.fill(x, y, x + 16, y + 16, 0x44FFFFFF);
                    guiGraphics.fill(x + 1, y + 1, x + 15, y + 15, color);
                }

                @Override
                public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, AEInkKey what,
                                            float scale, int combinedLight, Level level) {
                }

                @Override
                public Component getDisplayName(AEInkKey stack) {
                    return stack.getDisplayName();
                }
            });
        }
    }
}
