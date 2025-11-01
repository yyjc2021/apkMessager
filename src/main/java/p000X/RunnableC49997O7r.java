package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.O7r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49997O7r implements Runnable {
    public static final String __redex_internal_original_name = "FbAvatarEditorBloksBackgroundFragment$afterOnCreate$1";
    public final /* synthetic */ LTS A00;

    public RunnableC49997O7r(LTS lts) {
        this.A00 = lts;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LTS lts = this.A00;
        ((MXA) C273418w.A0D(lts.A0A)).A00((FbUserSession) lts.A0D.getValue(), lts, (C42028Ju8) C273418w.A0D(lts.A09), lts.A01, lts.A02, lts.A03, lts.A04);
    }
}
