package org.yunxi.applied_spectrum.ae2;

import appeng.api.stacks.AEKeyType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.yunxi.applied_spectrum.AppliedSpectrum;
import org.yunxi.applied_spectrum.ae2.stacks.AEInkTypes;


@EventBusSubscriber(modid = AppliedSpectrum.MODID)
public class AE2KeyRegister {
    private AE2KeyRegister() {}

    @SubscribeEvent
    public static void onRegister(RegisterEvent event) {
        event.register(AEKeyType.REGISTRY_KEY, AEInkTypes.ID, () -> AEInkTypes.INSTANCE);

    }
}
