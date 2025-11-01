package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.7VU, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VU {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "INBOX";
            case 1:
                return "MESSAGE_REQUESTS_YMK";
            case 2:
                return "MESSAGE_REQUESTS_SPAM";
            case 3:
                return "MESSAGE_REQUESTS_SETTINGS";
            case 4:
                return "OMNIPICKER";
            case 5:
                return "PROFILE_MESSAGE_BUTTON";
            case 6:
                return "THREAD_VIEW";
            case 7:
                return "UNIVERSAL_SEARCH";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }
}
