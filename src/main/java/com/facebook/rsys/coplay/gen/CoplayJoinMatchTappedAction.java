package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC56225RyY;
import p000X.C18O;

/* loaded from: classes11.dex */
public class CoplayJoinMatchTappedAction {
    public final long gameAppId;

    public CoplayJoinMatchTappedAction(long j) {
        AbstractC56225RyY.A16(j);
        this.gameAppId = j;
    }

    public static native CoplayJoinMatchTappedAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CoplayJoinMatchTappedAction) && this.gameAppId == ((CoplayJoinMatchTappedAction) obj).gameAppId);
    }

    public int hashCode() {
        return 527 + C18O.A00(this.gameAppId);
    }

    public String toString() {
        return AbstractC10760Rg.A0X("CoplayJoinMatchTappedAction{gameAppId=", this.gameAppId, "}");
    }
}
