package com.facebook.rsys.coplay.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C1RM;

/* loaded from: classes10.dex */
public class CoplayGotAppInfoAction {
    public final String appIconUrl;
    public final long appId;
    public final String appName;

    public CoplayGotAppInfoAction(long j, String str, String str2) {
        C1RM.A00(Long.valueOf(j));
        C1RM.A00(str);
        C1RM.A00(str2);
        this.appId = j;
        this.appName = str;
        this.appIconUrl = str2;
    }

    public static native CoplayGotAppInfoAction createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CoplayGotAppInfoAction) {
                CoplayGotAppInfoAction coplayGotAppInfoAction = (CoplayGotAppInfoAction) obj;
                if (this.appId != coplayGotAppInfoAction.appId || !this.appName.equals(coplayGotAppInfoAction.appName) || !this.appIconUrl.equals(coplayGotAppInfoAction.appIconUrl)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.appIconUrl, AnonymousClass001.A04(this.appName, AbstractC22364AkP.A00(this.appId, 527)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayGotAppInfoAction{appId=");
        sbA0k.append(this.appId);
        sbA0k.append(",appName=");
        sbA0k.append(this.appName);
        sbA0k.append(",appIconUrl=");
        return AbstractC165647oU.A0b(this.appIconUrl, sbA0k);
    }
}
