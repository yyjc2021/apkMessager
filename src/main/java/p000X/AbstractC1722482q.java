package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.82q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1722482q {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "BLOCK";
            case 1:
                return "DELETE";
            case 2:
                return "ACCEPT";
            case 3:
                return "REPORT";
            case 4:
                return "THREAD_CLOSED_WITHOUT_ACTION";
            case 5:
                return "SETTINGS";
            case 6:
                return AbstractC36434HSp.A00(235);
            case 7:
                return "DISMISS";
            case 8:
                return "NO_CHANGES";
            case 9:
                return "CHANGE_TO_CHATS";
            case 10:
                return "CHANGED_TO_MR";
            case 11:
                return "CHANGED_TO_NOT_RECEIVE";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }
}
