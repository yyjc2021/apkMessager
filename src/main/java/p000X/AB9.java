package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AB9 implements L0J {
    public static final String __redex_internal_original_name = "MessengerAudioMessageZeroClickHandler$onClick$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C9W1 A01;
    public final /* synthetic */ C8tG A02;

    public AB9(FbUserSession fbUserSession, C9W1 c9w1, C8tG c8tG) {
        this.A02 = c8tG;
        this.A00 = fbUserSession;
        this.A01 = c9w1;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C8tG c8tG = this.A02;
        if (c8tG != null) {
            c8tG.A08(this.A00);
            return;
        }
        C9W1 c9w1 = this.A01;
        if (c9w1 != null) {
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 0);
            C6BA c6ba = c9w1.A02;
            if (c9w1.A0D || c6ba == null) {
                return;
            }
            C9W1.A00(fbUserSession, c9w1).A05(fbUserSession, c6ba, false);
        }
    }
}
