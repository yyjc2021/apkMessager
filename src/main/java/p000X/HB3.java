package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HB3 implements Runnable {
    public static final String __redex_internal_original_name = "MessengerMeLithoPreferenceFragment$6";
    public final /* synthetic */ C30605EVv A00;

    public HB3(C30605EVv c30605EVv) {
        this.A00 = c30605EVv;
    }

    @Override // java.lang.Runnable
    public void run() {
        C30605EVv c30605EVv = this.A00;
        C42301tT c42301tT = c30605EVv.A06;
        FbUserSession fbUserSession = c30605EVv.A02;
        AnonymousClass066.A00(fbUserSession);
        c42301tT.A04(fbUserSession, c30605EVv.A0J);
    }
}
