package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZ2 implements InterfaceC56215RyJ, InterfaceC56210RyE {
    public QMo A00;

    @Override // p000X.InterfaceC56210RyE
    public void A5y(InterfaceC55845Rqs interfaceC55845Rqs) {
        C24750yX.A0G(interfaceC55845Rqs, 0);
        this.A00.A00(interfaceC55845Rqs);
    }

    @Override // p000X.InterfaceC56215RyJ
    public /* bridge */ /* synthetic */ InterfaceC56215RyJ AKE() {
        QMo qMo = new QMo();
        RZ2 rz2 = new RZ2();
        rz2.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rz2;
    }

    @Override // p000X.InterfaceC56216RyK
    public void AMX(Integer num) {
        AbstractC53811Qbl.A00(num, this);
    }

    @Override // p000X.InterfaceC56215RyJ
    public QMo AXb() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56216RyK
    public void BkZ(Integer num) {
        AbstractC53811Qbl.A01(num, this);
    }

    @Override // p000X.InterfaceC56216RyK
    public void DMn(Integer num) {
        AbstractC53811Qbl.A02(num, this);
    }
}
