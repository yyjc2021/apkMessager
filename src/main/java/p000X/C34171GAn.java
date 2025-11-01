package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GAn */
/* loaded from: classes7.dex */
public final class C34171GAn {
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C37501jc A03;

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A04, "notifications/");
        A06 = c28051CdA0K;
        A05 = C18O.A0K(c28051CdA0K, "last_regular_notification_shown_time");
        A04 = C18O.A0K(c28051CdA0K, "friend_request_notification_setting");
    }

    public final void A00(long j) {
        C48c c48cA0A = C273418w.A0A(this.A02);
        c48cA0A.CkB(A05, j);
        c48cA0A.commit();
    }
}
