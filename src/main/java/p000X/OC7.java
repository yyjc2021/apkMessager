package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OC7 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$pollQueue$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48738NPt A01;

    public OC7(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        this.A01 = c48738NPt;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48738NPt c48738NPt = this.A01;
        C47841MpC c47841MpC = (C47841MpC) C273418w.A0D(c48738NPt.A06);
        FbUserSession fbUserSession = this.A00;
        String str = c48738NPt.A0J;
        C47976MrR c47976MrR = new C47976MrR(fbUserSession, c48738NPt);
        C24750yX.A0G(fbUserSession, 0);
        ECH.A0d(c47841MpC.A00).A08(LWn.A00(c47976MrR, 31), "poll_queue_method_tag", new OHQ(fbUserSession, str, 5));
    }
}
