package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OBg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50068OBg implements Runnable {
    public static final String __redex_internal_original_name = "MessengerAccountManager$replaceExistingAccountWithLoggedIn$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C5H2 A01;

    public RunnableC50068OBg(FbUserSession fbUserSession, C5H2 c5h2) {
        this.A01 = c5h2;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5H2.A00(this.A01);
    }
}
