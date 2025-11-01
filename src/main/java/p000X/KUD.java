package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dialtone.ZeroToggleStickyModeManager;

/* loaded from: classes8.dex */
public final class KUD implements Runnable {
    public static final String __redex_internal_original_name = "ZeroToggleStickyModeManager$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ZeroToggleStickyModeManager A01;

    public KUD(FbUserSession fbUserSession, ZeroToggleStickyModeManager zeroToggleStickyModeManager) {
        this.A01 = zeroToggleStickyModeManager;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C0M4 c0m4 = this.A01.A00;
        AbstractC93734aB.A0S(c0m4).A0M(null, "server_dialtone_sticky");
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "dialtone_sticky_to_free_impression");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("carrier_id", AbstractC93734aB.A0S(c0m4).A0E());
            c62112rgA0A.Beo();
        }
    }
}
