package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.Cc2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26350Cc2 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SIDECHATS_SETTING";
            case 2:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            default:
                return "THREAD_VIEW";
        }
    }
}
