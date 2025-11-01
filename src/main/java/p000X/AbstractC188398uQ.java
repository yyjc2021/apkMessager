package p000X;

/* renamed from: X.8uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC188398uQ {
    public static final void A00(C115585c8 c115585c8, String str, boolean z) {
        String strA19;
        C24750yX.A0G(c115585c8, 1);
        if (C24750yX.areEqual(str, "fb_shorts_viewer") && z) {
            AbstractC189078vY abstractC189078vY = AbstractC189078vY.$redex_init_class;
            return;
        }
        if (str != null) {
            if (c115585c8.A49) {
                strA19 = c115585c8.A0K;
            } else {
                strA19 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36874574900035955L);
                c115585c8.A0K = strA19;
                c115585c8.A49 = true;
            }
            ((strA19 == null || strA19.length() == 0) ? C24750yX.A07("fb_shorts_viewer") : C18O.A0w(strA19, ";", 0)).contains(str);
        }
    }
}
