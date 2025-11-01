package p000X;

/* loaded from: classes9.dex */
public abstract class LEY {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;

    static {
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A00, "offlineexperiment/");
        A02 = c28051CdA0S;
        A01 = C18N.A0S(c28051CdA0S, "values/");
        A00 = C18N.A0S(c28051CdA0S, "exposed/");
    }

    public static String A00(String str) {
        return A01.A06(AbstractC10760Rg.A0Z(str, "/")).A06("universe").A01();
    }
}
