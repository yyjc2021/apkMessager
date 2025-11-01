package p000X;

/* renamed from: X.DSb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28255DSb implements InterfaceC36401HRb {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ C27750D2l A01;
    public final /* synthetic */ InterfaceC30121E9h A02;
    public final /* synthetic */ String A03;

    public C28255DSb(C41681s6 c41681s6, C27750D2l c27750D2l, InterfaceC30121E9h interfaceC30121E9h, String str) {
        this.A01 = c27750D2l;
        this.A03 = str;
        this.A02 = interfaceC30121E9h;
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC36401HRb
    public final void CcD() {
        C27750D2l c27750D2l = this.A01;
        String str = this.A03;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27750D2l.A00), C18M.A00(1671));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            AbstractC22363AkO.A1B(new C23269B0b(), c62112rgA0A, str);
        }
        this.A02.C12(this.A00);
    }
}
