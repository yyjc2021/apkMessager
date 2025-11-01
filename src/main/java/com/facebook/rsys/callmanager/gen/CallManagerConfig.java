package com.facebook.rsys.callmanager.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallManagerConfig {
    public static InterfaceC881448s CONVERTER = new C187028r1(26);
    public static long sMcfTypeId;
    public final boolean allowMultipleActiveCalls;
    public final boolean allowSigSdk;

    public CallManagerConfig(boolean z, boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null || (boolValueOf = Boolean.valueOf(z2)) == null) {
            C1RM.A00(boolValueOf);
            throw C0RU.createAndThrow();
        }
        this.allowMultipleActiveCalls = z;
        this.allowSigSdk = z2;
    }

    public static native CallManagerConfig createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallManagerConfig) {
                CallManagerConfig callManagerConfig = (CallManagerConfig) obj;
                if (this.allowMultipleActiveCalls != callManagerConfig.allowMultipleActiveCalls || this.allowSigSdk != callManagerConfig.allowSigSdk) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + (this.allowMultipleActiveCalls ? 1 : 0)) * 31) + (this.allowSigSdk ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallManagerConfig{allowMultipleActiveCalls=");
        sbA0k.append(this.allowMultipleActiveCalls);
        sbA0k.append(",allowSigSdk=");
        return AbstractC165647oU.A0c(sbA0k, this.allowSigSdk);
    }
}
