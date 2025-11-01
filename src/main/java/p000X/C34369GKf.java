package p000X;

/* renamed from: X.GKf */
/* loaded from: classes7.dex */
public final class C34369GKf {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final EnumC32513FNp A00(CLQ clq) {
        int iOrdinal = clq.ordinal();
        return iOrdinal != 14 ? iOrdinal != 13 ? EnumC32513FNp.MORE_TAB : EnumC32513FNp.OMNIPICKER : EnumC32513FNp.INBOX_QP_UPSELL;
    }

    public final void A01(CLQ clq) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1664));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            C30540ERt c30540ERt = new C30540ERt();
            c30540ERt.A01(A00(clq), "entrypoint");
            c62112rgA0A.A7h(c30540ERt, "event_data");
            c62112rgA0A.Beo();
        }
    }

    public final void A02(CLQ clq) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1665));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            C30541ERu c30541ERu = new C30541ERu();
            c30541ERu.A01(A00(clq), "entrypoint");
            c62112rgA0A.A7h(c30541ERu, "event_data");
            c62112rgA0A.Beo();
        }
    }
}
