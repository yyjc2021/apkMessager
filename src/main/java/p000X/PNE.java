package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class PNE extends AbstractC53983QkM {
    public /* synthetic */ PNE(Pl7 pl7) {
    }

    @Override // p000X.AbstractC53983QkM
    public final void A02(Object obj, long j) {
        ((InterfaceC56207RyB) C54095Qou.A06(obj, j)).DNk();
    }

    @Override // p000X.AbstractC53983QkM
    public final void A03(Object obj, long j, Object obj2) {
        InterfaceC56207RyB interfaceC56207RyBDO2 = (InterfaceC56207RyB) C54095Qou.A06(obj, j);
        List list = (List) C54095Qou.A06(obj2, j);
        int size = interfaceC56207RyBDO2.size();
        int size2 = list.size();
        if (size > 0) {
            if (size2 > 0) {
                if (!interfaceC56207RyBDO2.DNw()) {
                    interfaceC56207RyBDO2 = interfaceC56207RyBDO2.DO2(size2 + size);
                }
                interfaceC56207RyBDO2.addAll(list);
            }
            list = interfaceC56207RyBDO2;
        }
        C54095Qou.A0J(obj, j, list);
    }

    public PNE() {
        throw null;
    }
}
