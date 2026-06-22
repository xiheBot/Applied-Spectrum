package org.yunxi.applied_spectrum.item;

import appeng.items.parts.PartItem;
import org.yunxi.applied_spectrum.ae2.InkP2PTunnelPar;

public class InkP2PItem extends PartItem<InkP2PTunnelPar> {
    public InkP2PItem(Properties properties) {
        super(properties, InkP2PTunnelPar.class, InkP2PTunnelPar::new);
    }
}
