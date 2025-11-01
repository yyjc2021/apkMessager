package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;

/* loaded from: classes5.dex */
public class CoplayEndMatchAction {
    public final boolean escalation;

    public CoplayEndMatchAction(boolean z) {
        AbstractC165607oQ.A1W(z);
        this.escalation = z;
    }

    public static native CoplayEndMatchAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CoplayEndMatchAction) && this.escalation == ((CoplayEndMatchAction) obj).escalation);
    }

    public int hashCode() {
        return 527 + (this.escalation ? 1 : 0);
    }

    public String toString() {
        return AbstractC10760Rg.A19("CoplayEndMatchAction{escalation=", "}", this.escalation);
    }
}
