package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC56225RyY;
import p000X.C18O;

/* loaded from: classes11.dex */
public class CoplayJoinMatchAction {
    public final long matchId;

    public CoplayJoinMatchAction(long j) {
        AbstractC56225RyY.A16(j);
        this.matchId = j;
    }

    public static native CoplayJoinMatchAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CoplayJoinMatchAction) && this.matchId == ((CoplayJoinMatchAction) obj).matchId);
    }

    public int hashCode() {
        return 527 + C18O.A00(this.matchId);
    }

    public String toString() {
        return AbstractC10760Rg.A0X("CoplayJoinMatchAction{matchId=", this.matchId, "}");
    }
}
