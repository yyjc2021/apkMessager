package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.Fhz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33021Fhz {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            case 1:
                return "THREAD_CACHE";
            case 2:
                return "THREAD_DB";
            case 3:
                return "LOCAL";
            default:
                return "SERVER";
        }
    }
}
