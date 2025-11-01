package com.facebook.rsys.appinfo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AppInfo {
    public static InterfaceC881448s CONVERTER = new C187028r1(0);
    public static long sMcfTypeId;
    public final String appId;
    public final String deviceId;

    public AppInfo(String str, String str2) {
        if (str == null) {
            C1RM.A00(str);
        } else {
            if (str2 != null) {
                this.appId = str;
                this.deviceId = str2;
                return;
            }
            C1RM.A00(str2);
        }
        throw C0RU.createAndThrow();
    }

    public static native AppInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) obj;
                if (!this.appId.equals(appInfo.appId) || !this.deviceId.equals(appInfo.deviceId)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.deviceId, AnonymousClass001.A04(this.appId, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A12("AppInfo{appId=", this.appId, ",deviceId=", this.deviceId, "}");
    }
}
