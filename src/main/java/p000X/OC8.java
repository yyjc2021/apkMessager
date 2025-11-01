package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OC8 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$startOfflineMatching$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48738NPt A01;

    public OC8(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        this.A01 = c48738NPt;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48738NPt c48738NPt = this.A01;
        C47841MpC c47841MpC = (C47841MpC) C273418w.A0D(c48738NPt.A06);
        FbUserSession fbUserSession = this.A00;
        C48215Mw4 c48215Mw4 = c48738NPt.A09.A09;
        String str = c48215Mw4 != null ? c48215Mw4.A0f : null;
        String str2 = c48738NPt.A0H;
        C47977MrS c47977MrS = new C47977MrS(fbUserSession, c48738NPt);
        C24750yX.A0G(fbUserSession, 0);
        ECH.A0d(c47841MpC.A00).A08(LWn.A00(c47977MrS, 30), "offline_match_method_tag", new Kb4(fbUserSession, str2, str, 5));
    }
}
