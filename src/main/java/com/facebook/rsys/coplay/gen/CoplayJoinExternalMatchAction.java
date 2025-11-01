package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass002;

/* loaded from: classes10.dex */
public class CoplayJoinExternalMatchAction {
    public final long gameId;
    public final long matchId;

    public CoplayJoinExternalMatchAction(long j, long j2) {
        AbstractC165647oU.A0m(j, j2);
        this.matchId = j;
        this.gameId = j2;
    }

    public static native CoplayJoinExternalMatchAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayJoinExternalMatchAction) {
                CoplayJoinExternalMatchAction coplayJoinExternalMatchAction = (CoplayJoinExternalMatchAction) obj;
                if (this.matchId != coplayJoinExternalMatchAction.matchId || this.gameId != coplayJoinExternalMatchAction.gameId) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.gameId, AnonymousClass002.A01(this.matchId, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A0w("CoplayJoinExternalMatchAction{matchId=", ",gameId=", "}", this.matchId, this.gameId);
    }
}
