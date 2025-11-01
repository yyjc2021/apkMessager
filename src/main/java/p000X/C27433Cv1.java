package p000X;

/* renamed from: X.Cv1 */
/* loaded from: classes6.dex */
public final class C27433Cv1 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(EnumC81693qi enumC81693qi, boolean z, boolean z2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1738));
        if (c62112rgA0A.isSampled()) {
            B13 b13 = new B13();
            b13.A01(C2KN.A0P, "major_surface");
            b13.A01(C2KO.A0w, "minor_surface");
            B14 b14 = new B14();
            b14.A01(enumC81693qi, "type");
            B15 b15 = new B15();
            AbstractC22355AkG.A18(C2KS.A06, b15, b14);
            long jA07 = AbstractC93754aD.A07(z ? 1 : 0);
            long j = z2 ? 1L : 0L;
            c62112rgA0A.A0C();
            C62112rg.A01(b13, b15, c62112rgA0A);
            c62112rgA0A.A6X("default_share_to_feed", Long.valueOf(jA07));
            c62112rgA0A.A6X(AbstractC44809L6o.A00(546), Long.valueOf(j));
            c62112rgA0A.Beo();
        }
    }
}
