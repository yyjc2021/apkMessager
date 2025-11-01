package p000X;

/* renamed from: X.44U, reason: invalid class name */
/* loaded from: classes3.dex */
public class C44U {
    public InterfaceC89674Gg A00;

    public C44U(C35291fi c35291fi) {
        this.A00 = new C2RB();
        InterfaceC89674Gg interfaceC89674Gg = c35291fi.A00;
        if (interfaceC89674Gg == null) {
            C18960nH.A02(C44U.class, "Null legacy UnifiedInternalLogger injected into UnifiedEventBase#setLogger");
        } else {
            this.A00 = interfaceC89674Gg;
        }
    }

    public final void A01(InterfaceC89674Gg interfaceC89674Gg) {
        if (interfaceC89674Gg == null) {
            C18960nH.A02(C44U.class, "Null legacy UnifiedInternalLogger injected into UnifiedEventBase#setLogger");
        } else {
            this.A00 = interfaceC89674Gg;
        }
    }

    public final void A02(C2R7 c2r7) {
        this.A00.BfS(c2r7);
    }

    public final void A03(C2R7 c2r7) {
        this.A00.Bfh(c2r7);
    }

    public C44U() {
        this.A00 = new C2RB();
    }
}
