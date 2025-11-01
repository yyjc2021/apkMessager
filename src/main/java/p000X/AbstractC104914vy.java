package p000X;

/* renamed from: X.4vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC104914vy {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A05;
        C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, "profilo/");
        A05 = c28051CdA0S;
        C28051Cd c28051CdA0S2 = C18N.A0S(c28051CdA0S, "manual_tracing/");
        A01 = c28051CdA0S2;
        A02 = C18N.A0S(c28051CdA0S2, "enabled");
        C28051Cd c28051CdA0S3 = C18N.A0S(c28051Cd, "dextr/");
        A04 = c28051CdA0S3;
        A03 = C18N.A0S(c28051CdA0S3, "remaining_bytes");
        A00 = C18N.A0S(c28051CdA0S3, "last_remaining_bytes_update_time");
    }
}
