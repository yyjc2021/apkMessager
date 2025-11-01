package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C1RM;

/* loaded from: classes5.dex */
public class CoplayUpdateDisclaimerOptOutStatusAction {
    public final int optOutStatus;

    public CoplayUpdateDisclaimerOptOutStatusAction(int i) {
        C1RM.A00(Integer.valueOf(i));
        this.optOutStatus = i;
    }

    public static native CoplayUpdateDisclaimerOptOutStatusAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CoplayUpdateDisclaimerOptOutStatusAction) && this.optOutStatus == ((CoplayUpdateDisclaimerOptOutStatusAction) obj).optOutStatus);
    }

    public int hashCode() {
        return 527 + this.optOutStatus;
    }

    public String toString() {
        return AbstractC10760Rg.A0i("CoplayUpdateDisclaimerOptOutStatusAction{optOutStatus=", "}", this.optOutStatus);
    }
}
