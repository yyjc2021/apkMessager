package p000X;

/* renamed from: X.NBs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48602NBs {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A00, "offlineexperiment/");
        A01 = c28051CdA0K;
        A02 = C18O.A0K(c28051CdA0K, "values/");
        A00 = C18O.A0K(c28051CdA0K, "exposed/");
    }

    public static final String A00(String str) {
        C24750yX.A0G(str, 0);
        String strA01 = A02.A06(AbstractC10760Rg.A0M(str, '/')).A06("fdid/").A06("unit_segment").A01();
        C24750yX.A0C(strA01);
        return strA01;
    }
}
