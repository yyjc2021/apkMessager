package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* loaded from: classes9.dex */
public final class MXN {
    public InterfaceC76673fl A00;
    public N2D A01;
    public C47307Mfu A02;

    public Intent A00(Context context, FbUserSession fbUserSession, PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) {
        String str;
        if (this.A01.A01(fbUserSession)) {
            return null;
        }
        Bundle bundleA0G = C18N.A0G();
        if (paymentItemType != null && (str = paymentItemType.mValue) != null) {
            bundleA0G.putString("payment_type", str);
        }
        C48205Mvu c48205Mvu = new C48205Mvu(EnumC46577MGe.A06);
        c48205Mvu.A09 = paymentsLoggingSessionData;
        c48205Mvu.A0A = paymentItemType;
        c48205Mvu.A0F = false;
        c48205Mvu.A02 = bundleA0G;
        c48205Mvu.A0B = "CREATE_PIN_FROM_PAYMENT";
        return AbstractC44812L6r.A08(context, c48205Mvu);
    }
}
