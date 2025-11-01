package p000X;

/* renamed from: X.1kV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC37961kV {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("auth/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A00 = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("pan_last_refresh_time_in_milli_seconds");
        C24750yX.A0C(c4jcA062);
        A03 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("previously_authenticated_nonce");
        C24750yX.A0C(c4jcA063);
        A01 = (C28051Cd) c4jcA063;
        C4JC c4jcA064 = c28051Cd.A06("pan_device_id");
        C24750yX.A0C(c4jcA064);
        A02 = (C28051Cd) c4jcA064;
    }
}
