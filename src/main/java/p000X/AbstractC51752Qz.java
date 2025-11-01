package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;

/* renamed from: X.2Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC51752Qz {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "SUCCESS";
            case 1:
                return "FAILURE";
            case 2:
                return MessageAvailabilityResponseId$Companion.NOT_AVAILABLE;
            default:
                return "NOT_APPLICABLE";
        }
    }
}
