package p000X;

/* renamed from: X.R2c */
/* loaded from: classes10.dex */
public final class C54355R2c implements InterfaceC55857RrA {
    public final /* synthetic */ RBR A00;

    public C54355R2c(RBR rbr) {
        this.A00 = rbr;
    }

    @Override // p000X.InterfaceC55857RrA
    public void CE7(long j) {
        QGL qgl = this.A00.A0K;
        if (qgl == null || j <= 0) {
            return;
        }
        C54094Qom c54094Qom = qgl.A00;
        c54094Qom.A0C += j;
        c54094Qom.A03++;
    }

    @Override // p000X.InterfaceC55857RrA
    public void CEA() {
        RBR rbr = this.A00;
        if (rbr.A0S) {
            RBR.A01(rbr);
        }
    }

    @Override // p000X.InterfaceC55857RrA
    public void CEC() {
        RBR rbr = this.A00;
        if (rbr.A0S) {
            return;
        }
        RBR.A01(rbr);
    }
}
