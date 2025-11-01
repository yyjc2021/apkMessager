package p000X;

/* loaded from: classes6.dex */
public final class D8H {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static void A00(EnumC26020CNu enumC26020CNu, CNa cNa, EnumC26021CNv enumC26021CNv, EnumC26015CNp enumC26015CNp, D8H d8h) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8h.A00), C18M.A00(1742));
        if (c62112rgA0A.isSampled()) {
            C23306B1m c23306B1m = new C23306B1m();
            c23306B1m.A01(enumC26015CNp, "type");
            if (enumC26020CNu != null) {
                AbstractC22355AkG.A19(enumC26020CNu, new C23305B1l(), c23306B1m);
            }
            C23304B1k c23304B1k = new C23304B1k();
            AbstractC22358AkJ.A15(cNa, enumC26021CNv, c23304B1k);
            c62112rgA0A.A5q(CNM.SINGLE_CLICK, "event_type");
            C62112rg.A01(c23304B1k, c23306B1m, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }

    public static void A01(CNa cNa, EnumC26021CNv enumC26021CNv, EnumC26015CNp enumC26015CNp, D8H d8h) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8h.A00), C18M.A00(1743));
        if (c62112rgA0A.isSampled()) {
            C23308B1o c23308B1o = new C23308B1o();
            AbstractC22352AkD.A1A(enumC26015CNp, c23308B1o);
            C23307B1n c23307B1n = new C23307B1n();
            AbstractC22358AkJ.A15(cNa, enumC26021CNv, c23307B1n);
            c62112rgA0A.A5q(CNM.ONE_PX_IMPRESSION, "event_type");
            C62112rg.A01(c23307B1n, c23308B1o, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }
}
