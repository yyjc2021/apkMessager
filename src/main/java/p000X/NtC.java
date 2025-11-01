package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NtC implements OWX {

    /* renamed from: $t */
    public final int f2934$t;
    public final Object A00;
    public final Object A01;

    public NtC(int i) {
        this.f2934$t = i;
        switch (i) {
            case 0:
                NtE ntE = new NtE();
                ntE.A00 = 4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = ntE;
                this.A01 = new NtA();
                break;
            case 1:
            default:
                NtF ntF = new NtF();
                ntF.A00 = 128;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = ntF;
                this.A01 = new Nt8();
                break;
            case 2:
                this.A00 = new NtH();
                this.A01 = new NtB();
                break;
        }
    }

    @Override // p000X.OWX
    public InterfaceC50839Of9 AtN() {
        switch (this.f2934$t) {
            case 0:
                return (InterfaceC50839Of9) this.A00;
            case 1:
                return (NtG) this.A00;
            case 2:
                return (NtH) this.A00;
            case 3:
                return (NtF) this.A00;
            default:
                return null;
        }
    }

    @Override // p000X.OWX
    public /* bridge */ /* synthetic */ OU1 B3p() {
        switch (this.f2934$t) {
            case 0:
                return (NtA) this.A01;
            case 1:
                return (Nt9) this.A01;
            case 2:
                return (NtB) this.A01;
            case 3:
                return (Nt8) this.A01;
            default:
                return null;
        }
    }

    public NtC(OYN oyn) {
        this.f2934$t = 1;
        InterfaceC50836Of6 interfaceC50836Of6BMN = oyn.BMN();
        int iB4D = interfaceC50836Of6BMN.B4D();
        long jB4F = interfaceC50836Of6BMN.B4F();
        NtG ntG = new NtG();
        ntG.A00 = iB4D;
        ntG.A01 = jB4F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ntG;
        this.A01 = new Nt9();
    }
}
