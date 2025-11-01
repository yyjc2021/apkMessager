package p000X;

/* loaded from: classes7.dex */
public final class GQH {
    public final C0M4 A05 = C271818c.A00(16518);
    public final C0M4 A06 = C271818c.A00(67301);
    public final C0M4 A01 = C271818c.A00(132757);
    public final C0M4 A02 = C271818c.A00(16795);
    public final C0M4 A07 = C271818c.A00(101259);
    public final C0M4 A04 = C271818c.A00(16702);
    public final HTL A00 = (HTL) AbstractC272018e.A05(423);
    public final C0M4 A03 = C271818c.A00(66011);

    public static InterfaceC12540aG A00(GQH gqh) {
        return (InterfaceC12540aG) gqh.A05.get();
    }

    public static void A01(C62112rg c62112rg, GQH gqh) {
        c62112rg.A7f("view_session_id", ((EIW) C1C7.A04(((C19p) gqh.A03.get()).A02(), 100779)).A00());
        c62112rg.Beo();
    }

    public void A02(Integer num, String str) {
        C62112rg c62112rgA0A = C18O.A0A(A00(this), "mn_story_ads_non_target_click");
        if (c62112rgA0A.isSampled()) {
            ECF.A1N(c62112rgA0A, str);
            c62112rgA0A.A7f(AbstractC93724aA.A00(50), FiI.A00(num));
            c62112rgA0A.Beo();
        }
    }
}
