package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RZ5 implements InterfaceC56215RyJ, InterfaceC56213RyH, InterfaceC56209RyD, InterfaceC56211RyF, InterfaceC56214RyI {
    public QMo A00;

    @Override // p000X.InterfaceC56210RyE
    public void A5y(InterfaceC55845Rqs interfaceC55845Rqs) {
        C24750yX.A0G(interfaceC55845Rqs, 1);
        this.A00.A00(interfaceC55845Rqs);
    }

    @Override // p000X.InterfaceC56213RyH
    public void A5z(InterfaceC55845Rqs interfaceC55845Rqs) {
        C24750yX.A0G(interfaceC55845Rqs, 0);
        this.A00.A00(interfaceC55845Rqs);
    }

    @Override // p000X.InterfaceC56212RyG
    public void A60(InterfaceC55845Rqs interfaceC55845Rqs) {
        C24750yX.A0G(interfaceC55845Rqs, 1);
        this.A00.A00(interfaceC55845Rqs);
    }

    @Override // p000X.InterfaceC56215RyJ
    public /* bridge */ /* synthetic */ InterfaceC56215RyJ AKE() {
        QMo qMo = new QMo();
        RZ5 rz5 = new RZ5();
        rz5.A00 = qMo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rz5;
    }

    @Override // p000X.InterfaceC56216RyK
    public void AMX(Integer num) {
        C24750yX.A0G(num, 1);
        AbstractC53811Qbl.A00(num, this);
    }

    @Override // p000X.InterfaceC56215RyJ
    public QMo AXb() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56217RyL
    public void BSg(Integer num) {
        C24750yX.A0G(num, 1);
        AbstractC53955Qjo.A00(num, this);
    }

    @Override // p000X.InterfaceC56217RyL
    public void BkO(Integer num) {
        C24750yX.A0G(num, 1);
        AbstractC53955Qjo.A01(num, this);
    }

    @Override // p000X.InterfaceC56216RyK
    public void BkZ(Integer num) {
        C24750yX.A0G(num, 1);
        AbstractC53811Qbl.A01(num, this);
    }

    @Override // p000X.InterfaceC56217RyL
    public void CuK(Integer num) {
        C24750yX.A0G(num, 1);
        AbstractC53955Qjo.A02(num, this);
    }

    @Override // p000X.InterfaceC56216RyK
    public void DMn(Integer num) {
        C24750yX.A0G(num, 1);
        AbstractC53811Qbl.A02(num, this);
    }
}
