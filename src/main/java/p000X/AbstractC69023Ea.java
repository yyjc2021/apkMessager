package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.3Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69023Ea {
    public static Integer A00(String str) {
        if (str == null) {
            return C0RG.A0C;
        }
        try {
            if (str.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                return C0RG.A00;
            }
            if (str.equals("FOLLOWING")) {
                return C0RG.A01;
            }
            if (str.equals(AbstractC165597oP.A00(66))) {
                return C0RG.A0C;
            }
            throw AnonymousClass001.A0L(str);
        } catch (IllegalArgumentException e) {
            AbstractC19000nL.A04("User", "Failed to parse IGFollowStatus from db value", e);
            return C0RG.A0C;
        }
    }
}
