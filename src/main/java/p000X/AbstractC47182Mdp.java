package p000X;

import android.os.Bundle;
import com.facebook.browserextensions.ipc.payments.CanMakePaymentJSBridgeCall;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Mdp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47182Mdp {
    public static final void A00(CanMakePaymentJSBridgeCall canMakePaymentJSBridgeCall, boolean z) {
        Bundle bundleA09 = AbstractC44814L6t.A09(canMakePaymentJSBridgeCall.AdQ());
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("canMakePayment", z);
        } catch (JSONException e) {
            C18960nH.A0Q("canMakePayment", e, "Exception serializing return params!");
        }
        AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
        canMakePaymentJSBridgeCall.AH7(bundleA09);
    }
}
