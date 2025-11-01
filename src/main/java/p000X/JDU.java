package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* loaded from: classes8.dex */
public abstract class JDU {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TEXT";
            case 2:
                return PaymentDetailChangeTypes$Companion.EMAIL;
            case 3:
                return "DATE";
            case 4:
                return "PAYMENT_CARD";
            case 5:
                return "NUMBER";
            case 6:
                return PaymentDetailChangeTypes$Companion.PHONE_NUMBER;
            default:
                return "ADDRESS";
        }
    }
}
