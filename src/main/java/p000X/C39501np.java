package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;

/* renamed from: X.1np */
/* loaded from: classes2.dex */
public final class C39501np {
    public final C273418w A01 = C273518x.A00(16684);
    public final C273418w A00 = C273518x.A00(67322);

    public static final void A00(FbUserSession fbUserSession, boolean z) {
        C3OF c3of = (C3OF) AbstractC272018e.A05(131467);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        String str2 = z ? "login_inbox_local_auth_refresh" : "inbox_loading_dbl_local_auth_opt_in";
        String strA02 = ((C59362mL) C273418w.A0D(c3of.A01)).A02();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("account_id", str);
        bundleA0G.putString("machine_id", strA02);
        bundleA0G.putString("flow", str2);
        C1ER c1erA01 = C1EO.A01(bundleA0G, fbUserSession, C3OF.A02, (BlueServiceOperationFactory) C273418w.A0D(c3of.A00), "get_dbl_nonce", 0, -1079338451);
        C24750yX.A0C(c1erA01);
        C1ER.A00(c1erA01, true);
    }
}
