package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* loaded from: classes8.dex */
public abstract class JDT {
    public static final Integer A00(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equalsIgnoreCase("ADDRESS")) {
            return C0RG.A00;
        }
        if (str.equalsIgnoreCase("TEXT")) {
            return C0RG.A01;
        }
        if (str.equalsIgnoreCase(PaymentDetailChangeTypes$Companion.EMAIL)) {
            return C0RG.A0C;
        }
        if (str.equalsIgnoreCase("PAYMENT_CARD")) {
            return C0RG.A0Y;
        }
        if (str.equalsIgnoreCase("NUMBER")) {
            return C0RG.A0j;
        }
        if (str.equalsIgnoreCase(PaymentDetailChangeTypes$Companion.PHONE_NUMBER)) {
            return C0RG.A0u;
        }
        if (str.equalsIgnoreCase("DATE")) {
            return C0RG.A0N;
        }
        return null;
    }
}
