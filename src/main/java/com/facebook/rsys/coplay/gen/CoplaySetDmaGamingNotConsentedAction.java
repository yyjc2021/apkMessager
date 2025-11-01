package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;

/* loaded from: classes5.dex */
public class CoplaySetDmaGamingNotConsentedAction {
    public final boolean dmaGamingNotConsented;

    public CoplaySetDmaGamingNotConsentedAction(boolean z) {
        AbstractC165607oQ.A1W(z);
        this.dmaGamingNotConsented = z;
    }

    public static native CoplaySetDmaGamingNotConsentedAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CoplaySetDmaGamingNotConsentedAction) && this.dmaGamingNotConsented == ((CoplaySetDmaGamingNotConsentedAction) obj).dmaGamingNotConsented);
    }

    public int hashCode() {
        return 527 + (this.dmaGamingNotConsented ? 1 : 0);
    }

    public String toString() {
        return AbstractC10760Rg.A19("CoplaySetDmaGamingNotConsentedAction{dmaGamingNotConsented=", "}", this.dmaGamingNotConsented);
    }
}
