package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;

/* loaded from: classes5.dex */
public class UpdateCustomMediaRoutingSetStateAction {
    public final boolean isCustomMediaRoutingSet;

    public UpdateCustomMediaRoutingSetStateAction(boolean z) {
        AbstractC165607oQ.A1W(z);
        this.isCustomMediaRoutingSet = z;
    }

    public static native UpdateCustomMediaRoutingSetStateAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof UpdateCustomMediaRoutingSetStateAction) && this.isCustomMediaRoutingSet == ((UpdateCustomMediaRoutingSetStateAction) obj).isCustomMediaRoutingSet);
    }

    public int hashCode() {
        return 527 + (this.isCustomMediaRoutingSet ? 1 : 0);
    }

    public String toString() {
        return AbstractC10760Rg.A19("UpdateCustomMediaRoutingSetStateAction{isCustomMediaRoutingSet=", "}", this.isCustomMediaRoutingSet);
    }
}
