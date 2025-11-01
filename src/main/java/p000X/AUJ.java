package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AUJ implements Runnable {
    public static final String __redex_internal_original_name = "RtcInitializer$preWarmRtcEngine$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C8Qg A01;
    public final /* synthetic */ boolean A02;

    public AUJ(FbUserSession fbUserSession, C8Qg c8Qg, boolean z) {
        this.A01 = c8Qg;
        this.A00 = fbUserSession;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8Qg c8Qg = this.A01;
        c8Qg.A01(this.A00, c8Qg.A02, this.A02);
    }
}
