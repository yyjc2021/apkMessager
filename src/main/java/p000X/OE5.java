package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OE5 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$joinQueue$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C48738NPt A02;

    public OE5(FbUserSession fbUserSession, C48738NPt c48738NPt, int i) {
        this.A02 = c48738NPt;
        this.A01 = fbUserSession;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48738NPt c48738NPt = this.A02;
        C47841MpC c47841MpC = (C47841MpC) C273418w.A0D(c48738NPt.A06);
        FbUserSession fbUserSession = this.A01;
        C48215Mw4 c48215Mw4 = c48738NPt.A09.A09;
        String str = c48215Mw4 != null ? c48215Mw4.A0f : null;
        String str2 = c48738NPt.A0H;
        C48057Msr c48057Msr = new C48057Msr(fbUserSession, c48738NPt, this.A00);
        C24750yX.A0G(fbUserSession, 0);
        ECH.A0d(c47841MpC.A00).A08(LWn.A00(c48057Msr, 28), "poll_queue_method_tag", new Kb4(fbUserSession, str2, str, 4));
    }
}
