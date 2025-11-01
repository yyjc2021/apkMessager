package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;

/* loaded from: classes9.dex */
public final class L8F implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A09(L8F.class, "MAGIC_LOGOUT_TAG");
    public static final String __redex_internal_original_name = "CloudBasedLoginRequestHelper";
    public final C273418w A01 = AbstractC165607oQ.A0K();
    public final C273418w A00 = C273318u.A00(65947);

    public final void A00(FbUserSession fbUserSession, C4LW c4lw, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("account_id", str);
        bundleA0G.putString("pin", "");
        bundleA0G.putString("nonce_to_keep", "");
        bundleA0G.putString("flow", "caa_login");
        C1ER c1erA01 = C1EO.A01(bundleA0G, fbUserSession, A02, ECH.A0A(this.A00), "msgr_set_cloud_nonce", 0, -443852528);
        C24750yX.A0C(c1erA01);
        C1EZ c1ezA0E = AbstractC44810L6p.A0E(c1erA01);
        C24750yX.A0C(c1ezA0E);
        C273418w.A0J(this.A01, c4lw, c1ezA0E);
    }
}
