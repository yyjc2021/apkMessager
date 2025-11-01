package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZ4 implements InterfaceC56215RyJ, InterfaceC56213RyH {
    public QMo A00;

    @Override // p000X.InterfaceC56213RyH
    public void A5z(InterfaceC55845Rqs interfaceC55845Rqs) {
        C24750yX.A0G(interfaceC55845Rqs, 0);
        this.A00.A00(interfaceC55845Rqs);
    }

    @Override // p000X.InterfaceC56215RyJ
    public /* bridge */ /* synthetic */ InterfaceC56215RyJ AKE() {
        QMo qMo = new QMo();
        RZ4 rz4 = new RZ4();
        rz4.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rz4;
    }

    @Override // p000X.InterfaceC56215RyJ
    public QMo AXb() {
        return this.A00;
    }
}
