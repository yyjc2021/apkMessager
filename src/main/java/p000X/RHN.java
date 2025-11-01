package p000X;

/* loaded from: classes10.dex */
public final class RHN implements InterfaceC56198Rxz, InterfaceC56197Rxy {
    public long A00;
    public C52135Pcj A01;
    public InterfaceC56197Rxy A02;
    public InterfaceC56198Rxz A03;

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public boolean AID(C52822Pu1 c52822Pu1) {
        return this.A03.AID(c52822Pu1);
    }

    @Override // p000X.InterfaceC56198Rxz, p000X.InterfaceC55839Rqm
    public long B20() {
        long jB20 = this.A03.B20();
        if (jB20 != Long.MIN_VALUE) {
            long j = this.A00;
            if (j == Long.MIN_VALUE || jB20 < j) {
                return jB20;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC56198Rxz
    public C53748QaF BKg() {
        return this.A03.BKg();
    }

    @Override // p000X.InterfaceC56198Rxz
    public void Bjj() throws C52135Pcj {
        C52135Pcj c52135Pcj = this.A01;
        if (c52135Pcj != null) {
            throw c52135Pcj;
        }
        this.A03.Bjj();
    }

    @Override // p000X.InterfaceC55768Rp3
    public /* bridge */ /* synthetic */ void ByK() {
        InterfaceC56197Rxy interfaceC56197Rxy = this.A02;
        AbstractC116205dI.A01(interfaceC56197Rxy);
        interfaceC56197Rxy.ByK();
    }

    @Override // p000X.InterfaceC56197Rxy
    public void CM3(InterfaceC56198Rxz interfaceC56198Rxz) {
        if (this.A01 == null) {
            InterfaceC56197Rxy interfaceC56197Rxy = this.A02;
            AbstractC116205dI.A01(interfaceC56197Rxy);
            interfaceC56197Rxy.CM3(this);
        }
    }

    @Override // p000X.InterfaceC56198Rxz
    public void CiU(InterfaceC56197Rxy interfaceC56197Rxy, long j) {
        this.A02 = interfaceC56197Rxy;
        this.A03.CiU(this, j);
    }
}
