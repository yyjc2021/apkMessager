package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LWG extends LWM {
    /* JADX WARN: Removed duplicated region for block: B:61:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x005e A[PHI: r4
      0x005e: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:72:0x005b, B:57:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0070  */
    @Override // p000X.C46G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bo2(Activity activity, Intent intent, int i, int i2) throws JSONException {
        String string;
        String string2;
        Bundle extras;
        Bundle extras2;
        C24750yX.A0G(activity, 0);
        if (i2 != -1) {
            return;
        }
        String string3 = null;
        if (intent == null || (extras2 = intent.getExtras()) == null) {
            string = null;
            if (intent == null) {
                string2 = null;
                if (intent != null) {
                    extras = intent.getExtras();
                    if (extras != null) {
                        string3 = extras.getString("payment_status");
                    }
                }
            }
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(activity);
            if (string == null) {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("order_id", string);
                jSONObjectA15.put("payment_product_id", "1219923672082963");
                if (string2 != null) {
                    jSONObjectA15.put("session_id", string2);
                }
                MWM mwm = NEX.A00;
                if (mwm == null) {
                    C24750yX.A0O("checkoutPaymentActionHandler");
                    throw C0RU.createAndThrow();
                }
                mwm.A00(fbUserSessionA08, OGA.A00, OGB.A00, "com.bloks.www.payment.bloks.ecp.checkout.cds.fetch_order_purchase_status", C24750yX.A03(jSONObjectA15));
                return;
            }
            if (string3 == null || string3.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("payment_product_id", "1219923672082963");
                jSONObjectA152.put("payment_status", string3);
                MWM mwm2 = NEX.A00;
                if (mwm2 == null) {
                    C24750yX.A0O("checkoutPaymentActionHandler");
                    throw C0RU.createAndThrow();
                }
                mwm2.A00(fbUserSessionA08, OGC.A00, OGD.A00, "com.bloks.www.payment.bloks.ecp.checkout.cds.finalize_payment", C24750yX.A03(jSONObjectA152));
                return;
            } catch (JSONException unused) {
                return;
            }
        }
        string = extras2.getString("invoice_id");
        Bundle extras3 = intent.getExtras();
        if (extras3 != null) {
            string2 = extras3.getString("upl_session_id");
        }
        extras = intent.getExtras();
        if (extras != null) {
        }
        FbUserSession fbUserSessionA082 = AbstractC93764aE.A08(activity);
        if (string == null) {
        }
    }
}
