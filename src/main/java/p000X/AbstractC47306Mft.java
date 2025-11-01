package p000X;

import android.os.Bundle;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.model.PaymentItemType;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mft, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47306Mft {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Bundle A00(PaymentPinParams paymentPinParams, String str) {
        String str2;
        String str3;
        String str4 = paymentPinParams.A0B;
        Bundle bundleA0G = C18N.A0G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PaymentItemType paymentItemType = paymentPinParams.A0A;
        if (paymentItemType == null) {
            paymentItemType = PaymentItemType.A0A;
        }
        bundleA0G.putString("BUNDLE_KEY_PAYMENT_TYPE", paymentItemType.mValue);
        bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", str4);
        switch (MjT.A00[paymentPinParams.A06.ordinal()]) {
            case 1:
            case 2:
                str3 = "BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE";
                bundleA0G.putString(str3, str);
                return new Bundle(AbstractC47144Md4.A00(bundleA0G).A00);
            case 3:
                if (!"LOCKED_PIN_RECOVER_WITH_PASSWORD_TO_PAY".equals(str4) && !"LOCKED_PIN_RECOVER_WITH_PASSWORD_HUB".equals(str4)) {
                    bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "VERIFY_PIN");
                    str2 = "PIN_LOCKED";
                    bundleA0G.putString("BUNDLE_KEY_SECONDARY_FLOW_TYPE", str2);
                    str3 = "BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE";
                    bundleA0G.putString(str3, str);
                    return new Bundle(AbstractC47144Md4.A00(bundleA0G).A00);
                }
                str3 = "BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE";
                bundleA0G.putString(str3, str);
                return new Bundle(AbstractC47144Md4.A00(bundleA0G).A00);
            case 4:
                bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "VERIFY_PIN");
                str2 = "FORGOT_PIN";
                bundleA0G.putString("BUNDLE_KEY_SECONDARY_FLOW_TYPE", str2);
                str3 = "BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE";
                bundleA0G.putString(str3, str);
                return new Bundle(AbstractC47144Md4.A00(bundleA0G).A00);
            case 5:
            case 6:
            case 7:
                if ("VERIFY_BIO_TO_PAY".equals(str4) || "VERIFY_BIO_TO_DISABLE_BIO_HUB".equals(str4)) {
                    bundleA0G.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "VERIFY_BIO");
                    str2 = "USE_PIN_INSTEAD_OF_BIO";
                    bundleA0G.putString("BUNDLE_KEY_SECONDARY_FLOW_TYPE", str2);
                    str3 = "BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE";
                    bundleA0G.putString(str3, str);
                    return new Bundle(AbstractC47144Md4.A00(bundleA0G).A00);
                }
                str3 = "BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE";
                bundleA0G.putString(str3, str);
                return new Bundle(AbstractC47144Md4.A00(bundleA0G).A00);
            default:
                return null;
        }
    }
}
