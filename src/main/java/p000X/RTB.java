package p000X;

/* loaded from: classes10.dex */
public final class RTB implements Runnable {
    public static final String __redex_internal_original_name = "BoomerangOutputFrameHandler$1";
    public final /* synthetic */ R3H A00;
    public final /* synthetic */ InterfaceC55638Rm1 A01;
    public final /* synthetic */ InterfaceC55907Rs9 A02;

    public RTB(R3H r3h, InterfaceC55638Rm1 interfaceC55638Rm1, InterfaceC55907Rs9 interfaceC55907Rs9) {
        this.A00 = r3h;
        this.A01 = interfaceC55638Rm1;
        this.A02 = interfaceC55907Rs9;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        InterfaceC55638Rm1 interfaceC55638Rm1 = this.A01;
        AnonymousClass066.A00(interfaceC55638Rm1);
        R3H r3h = this.A00;
        C8DN c8dn = r3h.A0A;
        interfaceC55638Rm1.D78(c8dn);
        try {
            C193819Cy c193819CyA08 = c8dn.A08(r3h.A07);
            r3h.A0B = c193819CyA08;
            c193819CyA08.A05();
        } catch (C55182Rc2 e) {
            R72 r72 = r3h.A09.A00;
            C9TU c9tu = new C9TU("Failed to capture frames", e);
            InterfaceC22228Ai6 interfaceC22228Ai6 = r72.A06;
            if (interfaceC22228Ai6 != null) {
                interfaceC22228Ai6.BtX(c9tu);
                r72.A06 = null;
            }
            R72.A01(r72);
            R72.A03(r72);
        }
    }
}
