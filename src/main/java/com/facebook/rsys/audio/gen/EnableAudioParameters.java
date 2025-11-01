package com.facebook.rsys.audio.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class EnableAudioParameters {
    public static InterfaceC881448s CONVERTER = new C187028r1(11);
    public static long sMcfTypeId;
    public final boolean enable;
    public final int streamType;
    public final String userID;

    public EnableAudioParameters(String str, int i, boolean z) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.userID = str;
        this.streamType = i;
        this.enable = z;
    }

    public static native EnableAudioParameters createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EnableAudioParameters) {
                EnableAudioParameters enableAudioParameters = (EnableAudioParameters) obj;
                String str = this.userID;
                String str2 = enableAudioParameters.userID;
                if (str != null ? str.equals(str2) : str2 == null) {
                    if (this.streamType != enableAudioParameters.streamType || this.enable != enableAudioParameters.enable) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A05(this.userID)) * 31) + this.streamType) * 31) + (this.enable ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EnableAudioParameters{userID=");
        sbA0k.append(this.userID);
        sbA0k.append(",streamType=");
        sbA0k.append(this.streamType);
        sbA0k.append(",enable=");
        return AbstractC165647oU.A0c(sbA0k, this.enable);
    }
}
