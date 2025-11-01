package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.C18P;

/* loaded from: classes10.dex */
public class CoplayStartMatchAction {
    public final long gameAppId;
    public final String gameName;
    public final int minPlayers;

    public CoplayStartMatchAction(long j, int i, String str) {
        AbstractC165627oS.A1Q(Long.valueOf(j), i);
        this.gameAppId = j;
        this.minPlayers = i;
        this.gameName = str;
    }

    public static native CoplayStartMatchAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayStartMatchAction) {
                CoplayStartMatchAction coplayStartMatchAction = (CoplayStartMatchAction) obj;
                if (this.gameAppId == coplayStartMatchAction.gameAppId && this.minPlayers == coplayStartMatchAction.minPlayers) {
                    String str = this.gameName;
                    String str2 = coplayStartMatchAction.gameName;
                    if (str != null ? !str.equals(str2) : str2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC22364AkP.A00(this.gameAppId, 527) + this.minPlayers) * 31) + C18P.A05(this.gameName);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayStartMatchAction{gameAppId=");
        sbA0k.append(this.gameAppId);
        sbA0k.append(",minPlayers=");
        sbA0k.append(this.minPlayers);
        sbA0k.append(",gameName=");
        return AbstractC165647oU.A0b(this.gameName, sbA0k);
    }
}
