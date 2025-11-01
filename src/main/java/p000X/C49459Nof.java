package p000X;

import com.facebook.payments.auth.pin.model.PaymentPin;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nof */
/* loaded from: classes9.dex */
public final class C49459Nof implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchPaymentPinMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", "viewer(){peer_to_peer_payment_pin.disabled_status_supported(true){id, fbpay_pin_status}}"), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, "fetchPaymentPin");
        ECH.A1H(c864640tA0M, "graphql", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0G = ECG.A0h(c867842a).A0G("viewer").A0G("peer_to_peer_payment_pin");
        if (!abstractC38141kxA0G.A0d("id")) {
            return PaymentPin.A00;
        }
        long jA0A = abstractC38141kxA0G.A0G("id").A0A();
        String strA11 = abstractC38141kxA0G.A0d("fbpay_pin_status") ? ECG.A11(abstractC38141kxA0G, "fbpay_pin_status") : null;
        PaymentPin paymentPin = new PaymentPin();
        paymentPin.mPinId = Long.valueOf(jA0A);
        paymentPin.mFBPayPinStatus = strA11;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentPin;
    }
}
