package p000X;

/* renamed from: X.GBo */
/* loaded from: classes7.dex */
public final class C34187GBo {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(String str) {
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1082));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("flow_id", str);
            c62112rgA0A.A0D("is_blocking_flow");
            c62112rgA0A.A0D("is_logged_in_flow");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(String str, boolean z) {
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1083));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("flow_id", str);
            c62112rgA0A.A0D("is_blocking_flow");
            c62112rgA0A.A0D("is_logged_in_flow");
            c62112rgA0A.A5N("is_native_flow", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
    }
}
