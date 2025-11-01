package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C1RM;

/* loaded from: classes10.dex */
public class CoplayUpdateAppNameAction {
    public final long appId;
    public final String appName;

    public CoplayUpdateAppNameAction(long j, String str) {
        C1RM.A00(Long.valueOf(j));
        C1RM.A00(str);
        this.appId = j;
        this.appName = str;
    }

    public static native CoplayUpdateAppNameAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayUpdateAppNameAction) {
                CoplayUpdateAppNameAction coplayUpdateAppNameAction = (CoplayUpdateAppNameAction) obj;
                if (this.appId != coplayUpdateAppNameAction.appId || !this.appName.equals(coplayUpdateAppNameAction.appName)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.appName, AbstractC22364AkP.A00(this.appId, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayUpdateAppNameAction{appId=");
        sbA0k.append(this.appId);
        sbA0k.append(",appName=");
        return AbstractC165647oU.A0b(this.appName, sbA0k);
    }
}
