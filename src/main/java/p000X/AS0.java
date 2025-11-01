package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AS0 implements Runnable {
    public static final String __redex_internal_original_name = "MultiwayCallLobbyModeManager$maybeEndCallIfAlone$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C8CF A01;

    @NeverInline
    public AS0(FbUserSession fbUserSession, C8CF c8cf) {
        this.A01 = c8cf;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8CF c8cf = this.A01;
        ((C8BY) AbstractC165617oR.A0m(c8cf.A03, this.A00, 66419)).A0e(1, "User is alone in group call");
        c8cf.A01 = null;
    }
}
