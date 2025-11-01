package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.8MD, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8MD {
    public static String A00(Integer num) {
        if (num == null) {
            return StrictModeDI.empty;
        }
        switch (num.intValue()) {
            case 1:
                return "MESSENGER";
            case 2:
                return "UNAUTHENTICATED_GUEST";
            case 3:
                return "INSTAGRAM";
            default:
                return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
    }
}
