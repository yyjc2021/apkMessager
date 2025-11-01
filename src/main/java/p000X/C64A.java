package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.64A */
/* loaded from: classes4.dex */
public final class C64A {
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public final C273418w A00;
    public final C1Ae A01;

    static {
        C28061Ce c28061CeA02 = C28081Cg.A02(AbstractC28041Cc.A0B, "storiestab");
        A05 = c28061CeA02;
        A04 = c28061CeA02.A06("last_badge_cleared_timestamp_ms");
        A02 = c28061CeA02.A06("badge_cleared_count");
        A03 = c28061CeA02.A06("badge_cleared_count_timestamp");
    }

    public C64A(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = C273318u.A03(c1Ae.A00.A00, 132831);
    }

    public final long A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return C64B.A00((C64B) this.A00.A00.get()).AxM(C64B.A01(fbUserSession, A04), 0L);
    }
}
