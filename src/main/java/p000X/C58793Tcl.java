package p000X;

import android.content.Context;
import android.content.IntentFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browserextensions.ipc.payments.PaymentsCheckoutJSBridgeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;

/* renamed from: X.Tcl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58793Tcl implements OW3 {
    public C1Ae A00;

    @Override // p000X.OW3
    public String Auo() {
        return AbstractC44809L6o.A00(515);
    }

    @Override // p000X.OW3
    public /* bridge */ /* synthetic */ void BQO(FbUserSession fbUserSession, BusinessExtensionJSBridgeCall businessExtensionJSBridgeCall, MOT mot) {
        PaymentsCheckoutJSBridgeCall paymentsCheckoutJSBridgeCall = (PaymentsCheckoutJSBridgeCall) businessExtensionJSBridgeCall;
        C24750yX.A0G(paymentsCheckoutJSBridgeCall, 0);
        Context context = (Context) AbstractC93744aC.A0f(this.A00, 66026);
        C24750yX.A0G(context, 1);
        C57196SiS c57196SiS = (C57196SiS) C28231Dh.A01(context, 164031);
        c57196SiS.A01 = paymentsCheckoutJSBridgeCall;
        C59165TjT.A00(paymentsCheckoutJSBridgeCall, c57196SiS.A06, c57196SiS);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.instantexperiences.payment.ACTION_SHIPPING_ADDRESS_UPDATED");
        intentFilter.addAction("com.facebook.instantexperiences.payment.ACTION_SHIPPING_OPTION_UPDATED");
        intentFilter.addAction("com.facebook.instantexperiences.payment.ACTION_CHARGE_REQUEST");
        intentFilter.addAction("intent_messenger_checkout_canceled");
        intentFilter.addAction("intent_messenger_checkout_ended");
        c57196SiS.A00.registerReceiver(c57196SiS.A02, intentFilter);
    }
}
