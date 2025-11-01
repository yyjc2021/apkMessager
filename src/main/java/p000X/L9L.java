package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* loaded from: classes9.dex */
public final class L9L implements C4G0, CallerContextable {
    public static final CallerContext A03 = CallerContext.A09(L9L.class, "MAGIC_LOGOUT_TAG");
    public static final String __redex_internal_original_name = "PreviouslyAuthenticatedNonceServiceHandler";
    public final C0M4 A00 = C271818c.A00(67732);
    public final C0M4 A01 = C271918d.A00(131619);
    public final Context A02;

    public L9L(Context context) {
        this.A02 = context;
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        Bundle bundle = c1nl.A00;
        if (!"msgr_set_previously_authenticated_nonce".equals(str)) {
            return OperationResult.A02(EnumC37701k2.API_ERROR);
        }
        String string = bundle.getString("account_id", "");
        String string2 = bundle.getString("machine_id", "");
        if (string2.isEmpty() && (string2 = AbstractC44812L6r.A11(this.A00)) == null) {
            string2 = "";
        }
        L9M l9m = new L9M(string2, string);
        return OperationResult.A05(AbstractC44810L6p.A0c(A03, AbstractC44810L6p.A0F(this.A01), AbstractC44812L6r.A0W(), l9m));
    }
}
