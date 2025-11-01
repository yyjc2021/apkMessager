package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.5Gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC110565Gk {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "DISCHARGING";
            case 2:
                return "NOT_CHARGING";
            case 3:
                return "CHARGING_USB";
            case 4:
                return "CHARGING_AC";
            case 5:
                return "CHARGING_WIRELESS";
            case 6:
                return "FULL";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }
}
