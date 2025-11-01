package p000X;

/* loaded from: classes7.dex */
public abstract class GPS {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;

    static {
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A04, "sync_params/");
        A02 = c28051CdA0S;
        A01 = C18N.A0S(c28051CdA0S, "image_dimensions/");
        A00 = C18N.A0S(c28051CdA0S, "device_params_last_success_hash_code/");
    }

    public static C28051Cd A00(Integer num) {
        return C18N.A0S(A01.A06("height/"), num.toString());
    }

    public static C28051Cd A01(Integer num) {
        return C18N.A0S(A01.A06("width/"), num.toString());
    }
}
