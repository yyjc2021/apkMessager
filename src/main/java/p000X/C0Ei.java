package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.0Ei, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0Ei {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "DISABLED";
            case 2:
                return "LOCAL";
            case 3:
                return "REMOTE";
            case 4:
                return "DOWNLOADING";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }
}
