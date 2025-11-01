package p000X;

/* renamed from: X.1Kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29781Kt {
    public C1M9 A00;
    public C1M9 A01;
    public C1M9 A02;
    public C1M9 A03;
    public C1M9 A04;
    public C1M9 A05;
    public C1KU A06;
    public final C1KS A07;

    public C29781Kt(C1KU c1ku, C1KS c1ks) {
        this.A07 = c1ks;
        this.A06 = c1ku;
    }

    public static void A00(C29781Kt c29781Kt, C1M9 c1m9, Short sh) {
        if (c1m9 != null) {
            try {
                C1KS c1ks = c29781Kt.A07;
                c1m9.A00(sh == null ? (short) 2 : sh.shortValue());
                c1ks.Bfi(c1m9);
            } catch (Exception e) {
                c29781Kt.A06.A00.softReport("MobileBoost", "TrackingError", e);
            }
        }
    }
}
