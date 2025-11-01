package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHM implements InterfaceC56198Rxz, InterfaceC56197Rxy {
    public long A00;
    public InterfaceC56197Rxy A01;
    public InterfaceC56198Rxz A02;

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public boolean AID(C52822Pu1 c52822Pu1) {
        InterfaceC56198Rxz interfaceC56198Rxz = this.A02;
        long j = c52822Pu1.A02;
        float f = c52822Pu1.A00;
        long j2 = c52822Pu1.A01;
        long j3 = j - this.A00;
        C52822Pu1 c52822Pu12 = new C52822Pu1();
        c52822Pu12.A02 = j3;
        c52822Pu12.A00 = f;
        c52822Pu12.A01 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return interfaceC56198Rxz.AID(c52822Pu12);
    }

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public long B20() {
        long jB20 = this.A02.B20();
        if (jB20 != Long.MIN_VALUE) {
            return this.A00 + jB20;
        }
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC56198Rxz
    public C53748QaF BKg() {
        return this.A02.BKg();
    }

    @Override // p000X.InterfaceC56198Rxz
    public void Bjj() {
        this.A02.Bjj();
    }

    @Override // p000X.InterfaceC55768Rp3
    public /* bridge */ /* synthetic */ void ByK() {
        InterfaceC56197Rxy interfaceC56197Rxy = this.A01;
        AbstractC116205dI.A01(interfaceC56197Rxy);
        interfaceC56197Rxy.ByK();
    }

    @Override // p000X.InterfaceC56197Rxy
    public void CM3(InterfaceC56198Rxz interfaceC56198Rxz) {
        InterfaceC56197Rxy interfaceC56197Rxy = this.A01;
        AbstractC116205dI.A01(interfaceC56197Rxy);
        interfaceC56197Rxy.CM3(this);
    }

    @Override // p000X.InterfaceC56198Rxz
    public void CiU(InterfaceC56197Rxy interfaceC56197Rxy, long j) {
        this.A01 = interfaceC56197Rxy;
        this.A02.CiU(this, j - this.A00);
    }
}
