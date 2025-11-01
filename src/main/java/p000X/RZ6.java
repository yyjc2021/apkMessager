package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZ6 implements InterfaceC56215RyJ, InterfaceC56212RyG {
    public QMo A00;

    @Override // p000X.InterfaceC56212RyG
    public void A60(InterfaceC55845Rqs interfaceC55845Rqs) {
        C24750yX.A0G(interfaceC55845Rqs, 0);
        this.A00.A00(interfaceC55845Rqs);
    }

    @Override // p000X.InterfaceC56215RyJ
    public /* bridge */ /* synthetic */ InterfaceC56215RyJ AKE() {
        QMo qMo = new QMo();
        RZ6 rz6 = new RZ6();
        rz6.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rz6;
    }

    @Override // p000X.InterfaceC56215RyJ
    public QMo AXb() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56217RyL
    public void BSg(Integer num) {
        AbstractC53955Qjo.A00(num, this);
    }

    @Override // p000X.InterfaceC56217RyL
    public void BkO(Integer num) {
        AbstractC53955Qjo.A01(num, this);
    }

    @Override // p000X.InterfaceC56217RyL
    public void CuK(Integer num) {
        AbstractC53955Qjo.A02(num, this);
    }
}
