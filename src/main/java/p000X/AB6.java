package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AB6 implements L0J {
    public static final String __redex_internal_original_name = "ThreadViewAudioAttachmentView$attemptToPlayAudioClip$zeroDialogListener$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C1924195i A01;

    public AB6(FbUserSession fbUserSession, C1924195i c1924195i) {
        this.A01 = c1924195i;
        this.A00 = fbUserSession;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C1924195i c1924195i = this.A01;
        C40691qE c40691qE = c1924195i.A0R;
        FbUserSession fbUserSession = this.A00;
        c40691qE.A01("play_audio_interstitial");
        C1924195i.A02(fbUserSession, c1924195i);
    }
}
