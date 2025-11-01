package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass002;

/* loaded from: classes10.dex */
public class CoplayMatchCreatedAction {
    public final long gameAppId;
    public final long matchId;

    public CoplayMatchCreatedAction(long j, long j2) {
        AbstractC165647oU.A0m(j, j2);
        this.matchId = j;
        this.gameAppId = j2;
    }

    public static native CoplayMatchCreatedAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayMatchCreatedAction) {
                CoplayMatchCreatedAction coplayMatchCreatedAction = (CoplayMatchCreatedAction) obj;
                if (this.matchId != coplayMatchCreatedAction.matchId || this.gameAppId != coplayMatchCreatedAction.gameAppId) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.gameAppId, AnonymousClass002.A01(this.matchId, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A0w("CoplayMatchCreatedAction{matchId=", ",gameAppId=", "}", this.matchId, this.gameAppId);
    }
}
