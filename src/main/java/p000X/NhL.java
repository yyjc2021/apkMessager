package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;

/* loaded from: classes9.dex */
public final class NhL implements OW3 {
    public Context A00;
    public C1Ae A01;

    @Override // p000X.OW3
    public String Auo() {
        return "paymentsChargeRequst";
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        C24750yX.A0G(businessExtensionJSBridgeCall, 0);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.instantexperiences.payment.ACTION_CHARGE_REQUEST_RETURN");
        intentA08.putExtra("paymentID", (String) businessExtensionJSBridgeCall.A04("paymentId"));
        intentA08.putExtra("status", (String) businessExtensionJSBridgeCall.A04("chargeResult"));
        intentA08.putExtra("errorMessage", (String) businessExtensionJSBridgeCall.A04("errorMessage"));
        this.A00.sendBroadcast(intentA08);
    }
}
