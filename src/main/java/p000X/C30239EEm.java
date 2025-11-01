package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.EEm */
/* loaded from: classes7.dex */
public final class C30239EEm implements HNX {
    public final Set A00 = Collections.synchronizedSet(AbstractC93744aC.A0A());

    public final void A00(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A00.add(hnx);
    }

    public final void A01(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A00.remove(hnx);
    }

    @Override // p000X.HNX
    public void BzG(EMV emv, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
        AbstractC93754aD.A1K(interfaceC36393HQs, emv);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((HNX) it.next()).BzG(emv, interfaceC36393HQs, g65, obj);
        }
    }
}
