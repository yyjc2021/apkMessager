package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.credentials.CBLFacebookCredentials;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* loaded from: classes9.dex */
public final class L8O implements C4G0, CallerContextable {
    public static final CallerContext A02 = CallerContext.A09(L8O.class, "MAGIC_LOGOUT_TAG");
    public static final String __redex_internal_original_name = "CloudBasedLoginServiceHandler";
    public final C273418w A00;
    public final Context A01;

    public L8O(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A00 = C273318u.A00(131647);
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        C24750yX.A0G(c1nl, 0);
        String str = c1nl.A06;
        Bundle bundle = c1nl.A00;
        if (!"msgr_set_cloud_nonce".equals(str)) {
            return OperationResult.A02(EnumC37701k2.ORCA_SERVICE_UNKNOWN_OPERATION);
        }
        C24750yX.A0C(c1nl.A01);
        L8Q l8q = new L8Q(bundle.getString("machine_id"), bundle.getString("pin"), bundle.getString("nonce_to_keep"), bundle.getString("account_id"), bundle.getString("flow"));
        C1UK c1uk = (C1UK) ECG.A0q();
        return OperationResult.A01((CBLFacebookCredentials) AbstractC44810L6p.A0c(A02, (L8P) C273418w.A0D(this.A00), c1uk, l8q));
    }
}
