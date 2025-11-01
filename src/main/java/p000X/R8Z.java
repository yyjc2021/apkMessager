package p000X;

import android.view.Surface;

/* loaded from: classes10.dex */
public final class R8Z implements InterfaceC55809Rq3 {
    public final /* synthetic */ C51670OxN A00;
    public final /* synthetic */ InterfaceC56158Rwx A01;

    public R8Z(C51670OxN c51670OxN, InterfaceC56158Rwx interfaceC56158Rwx) {
        this.A00 = c51670OxN;
        this.A01 = interfaceC56158Rwx;
    }

    @Override // p000X.InterfaceC55809Rq3
    public void AAY(Surface surface) {
        C24750yX.A0G(surface, 0);
        C51670OxN c51670OxN = this.A00;
        C53777Qau c53777Qau = new C53777Qau(surface, false);
        c51670OxN.A02 = c53777Qau;
        c53777Qau.A0A = 2;
        C53777Qau c53777Qau2 = c51670OxN.A02;
        C24750yX.A0F(c53777Qau2);
        c53777Qau2.A08 = 1;
        InterfaceC56152Rwr interfaceC56152Rwr = c51670OxN.A00;
        C24750yX.A0F(interfaceC56152Rwr);
        C53777Qau c53777Qau3 = c51670OxN.A02;
        C24750yX.A0F(c53777Qau3);
        interfaceC56152Rwr.A7E(new C54458R6r(this.A01), c53777Qau3);
    }

    @Override // p000X.InterfaceC55809Rq3
    public void AO5() {
        C51670OxN c51670OxN = this.A00;
        if (c51670OxN.A02 != null) {
            InterfaceC56152Rwr interfaceC56152Rwr = c51670OxN.A00;
            C24750yX.A0F(interfaceC56152Rwr);
            C53777Qau c53777Qau = c51670OxN.A02;
            C24750yX.A0F(c53777Qau);
            interfaceC56152Rwr.CpK(c53777Qau);
            c51670OxN.A02 = null;
        }
    }
}
