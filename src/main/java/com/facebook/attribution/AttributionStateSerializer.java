package com.facebook.attribution;

import p000X.AbstractC10760Rg;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C28051Cd;
import p000X.C48c;

/* loaded from: classes4.dex */
public final class AttributionStateSerializer {
    public final C0M4 A00 = AbstractC93744aC.A0F();

    public static C28051Cd A00(String str) {
        return (C28051Cd) new C28051Cd("Lat").A06(str);
    }

    public static void A01(AttributionStateSerializer attributionStateSerializer, int i) {
        C0M4 c0m4 = attributionStateSerializer.A00;
        C48c c48cA0V = C18P.A0V(c0m4);
        C28051Cd c28051CdA00 = A00(AbstractC10760Rg.A0V("ErrorCode", i));
        if (C18N.A0Q(c0m4).BRj(c28051CdA00)) {
            c48cA0V.Co4(c28051CdA00);
            c48cA0V.commit();
        }
    }

    public void A02(AttributionState attributionState) {
        C0M4 c0m4 = this.A00;
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.CkF(A00("AttributionId"), attributionState.A03);
        c48cA0V.CkB(A00("UserId"), attributionState.A01);
        c48cA0V.CkB(A00("Timestamp"), attributionState.A00);
        c48cA0V.putBoolean(A00("ExposeAndroidId"), attributionState.A05);
        String str = attributionState.A04;
        if (str != null) {
            c48cA0V.CkF(A00("PreviousAdvertisingId"), str);
        }
        C28051Cd c28051CdA00 = A00("IsTrackingEnabled");
        Boolean bool = attributionState.A02;
        if (bool != null) {
            c48cA0V.putBoolean(c28051CdA00, bool.booleanValue());
        } else if (C18N.A0Q(c0m4).BRj(c28051CdA00)) {
            c48cA0V.Co4(c28051CdA00);
        }
        c48cA0V.commit();
    }
}
