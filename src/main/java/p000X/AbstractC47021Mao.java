package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.Mao, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47021Mao {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            case 1:
                return "BWP_AD";
            case 2:
                return "CACHE";
            default:
                return "NETWORK";
        }
    }
}
