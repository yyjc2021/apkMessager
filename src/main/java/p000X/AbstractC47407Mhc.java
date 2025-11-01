package p000X;

import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: X.Mhc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47407Mhc {
    public static void A00(Bundle bundle) {
        C06D.A03(bundle.getString("PAYMENT_TYPE"), "Payment type is required!!");
        String string = bundle.getString("AUTH_PURPOSE");
        C06D.A03(string, "auth purpose is required!!");
        if ("PIN_RECOVERY".equals(string)) {
            return;
        }
        C06D.A02(bundle.getString("CREDENTIAL_ID"));
        bundle.putString("AUTH_METHOD_TYPE", !TextUtils.isEmpty(bundle.getString("PAYPAL_LOGIN_URL")) ? "PAYPAL_ACCESS_TOKEN" : "CSC");
    }
}
