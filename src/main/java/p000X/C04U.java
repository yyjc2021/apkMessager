package p000X;

/* renamed from: X.04U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04U implements InterfaceC20260pW {
    public static C04U A03;
    public int A00 = -1;
    public InterfaceC20260pW A01;
    public final C0v3 A02;

    public static void A00(int i) {
        C04U c04u = A03;
        if (c04u != null) {
            c04u.CMY(i);
        }
    }

    @Override // p000X.InterfaceC20260pW
    public void CMY(int i) {
        InterfaceC20260pW interfaceC20260pW = this.A01;
        if (interfaceC20260pW != null) {
            interfaceC20260pW.CMY(i);
        }
        this.A00 = i;
        C0v3 c0v3 = this.A02;
        C20430po c20430poA01 = c0v3.A03;
        if (c20430poA01 == null) {
            c20430poA01 = c0v3.A01();
        }
        c20430poA01.A07(i);
    }

    public C04U(InterfaceC20260pW interfaceC20260pW, C0v3 c0v3) {
        this.A02 = c0v3;
        this.A01 = interfaceC20260pW;
    }
}
