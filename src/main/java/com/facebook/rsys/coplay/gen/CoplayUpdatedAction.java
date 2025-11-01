package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;

/* loaded from: classes10.dex */
public class CoplayUpdatedAction {
    public final CoplayOutputState currentState;

    public CoplayUpdatedAction(CoplayOutputState coplayOutputState) {
        C1RM.A00(coplayOutputState);
        this.currentState = coplayOutputState;
    }

    public static native CoplayUpdatedAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoplayUpdatedAction) {
            return this.currentState.equals(((CoplayUpdatedAction) obj).currentState);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.currentState, 527);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayUpdatedAction{currentState=");
        return AbstractC165637oT.A0v(this.currentState, sbA0k);
    }
}
