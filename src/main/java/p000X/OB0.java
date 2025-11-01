package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OB0 implements Runnable {
    public static final String __redex_internal_original_name = "ComposerSavedSessionAuthOperationsListener$onBeforeLogoutInternal$1";
    public final /* synthetic */ C48087MtP A00;
    public final /* synthetic */ FbUserSession A01;

    public OB0(C48087MtP c48087MtP, FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        this.A00 = c48087MtP;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((InterfaceC50451OTg) C273518x.A01(180224)).BrX(this.A01);
    }
}
