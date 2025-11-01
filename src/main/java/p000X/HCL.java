package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HCL implements Runnable {
    public static final String __redex_internal_original_name = "MontageListItemView$presenceListener$1$onStateChanged$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FFc A01;

    public HCL(FbUserSession fbUserSession, FFc fFc) {
        this.A01 = fFc;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FFc.A00(this.A01);
    }
}
