package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.1CW, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1CW {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int A00(String str) {
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -1995555389:
                if (str.equals("NEUTER")) {
                    return 3;
                }
                break;
            case 2358797:
                if (str.equals("MALE")) {
                    return 2;
                }
                break;
            case 433141802:
                if (str.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                    return 0;
                }
                break;
            case 2070122316:
                if (str.equals("FEMALE")) {
                    return 1;
                }
                break;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Unrecognized gender '", str, '\''));
    }

    public static final String A01(int i) {
        if (i == 0) {
            return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        if (i == 1) {
            return "FEMALE";
        }
        if (i == 2) {
            return "MALE";
        }
        if (i == 3) {
            return "NEUTER";
        }
        throw AbstractC10760Rg.A03("Out of bounds gender ", i);
    }
}
