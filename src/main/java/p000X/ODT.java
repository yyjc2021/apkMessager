package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class ODT implements Runnable {
    public static final String __redex_internal_original_name = "AccountLoginSplashFragment$6";
    public final /* synthetic */ C0M4 A00;
    public final /* synthetic */ C46178Lso A01;
    public final /* synthetic */ C4LW A02;

    public ODT(C0M4 c0m4, C46178Lso c46178Lso, C4LW c4lw) {
        this.A01 = c46178Lso;
        this.A00 = c0m4;
        this.A02 = c4lw;
    }

    @Override // java.lang.Runnable
    public void run() {
        N24 n24 = (N24) this.A00.get();
        C46178Lso c46178Lso = this.A01;
        C28051Cd c28051Cd = C46178Lso.A0W;
        FbUserSession fbUserSession = c46178Lso.A00;
        AnonymousClass066.A00(fbUserSession);
        C2AC c2acA00 = n24.A00(fbUserSession);
        C1E6.A0C(c46178Lso.A0H, this.A02, c2acA00);
    }
}
