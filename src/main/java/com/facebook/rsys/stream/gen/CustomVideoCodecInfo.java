package com.facebook.rsys.stream.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.HashSet;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CustomVideoCodecInfo {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(36);
    public static long sMcfTypeId;
    public final int codecName;
    public final int contentType;
    public final HashSet supportedUserIds;
    public final long version;

    public CustomVideoCodecInfo(int i, int i2, long j, HashSet hashSet) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        C1RM.A00(Long.valueOf(j));
        C1RM.A00(hashSet);
        this.codecName = i;
        this.contentType = i2;
        this.version = j;
        this.supportedUserIds = hashSet;
    }

    public static native CustomVideoCodecInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CustomVideoCodecInfo) {
                CustomVideoCodecInfo customVideoCodecInfo = (CustomVideoCodecInfo) obj;
                if (this.codecName != customVideoCodecInfo.codecName || this.contentType != customVideoCodecInfo.contentType || this.version != customVideoCodecInfo.version || !this.supportedUserIds.equals(customVideoCodecInfo.supportedUserIds)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.supportedUserIds, AbstractC22364AkP.A00(this.version, (((527 + this.codecName) * 31) + this.contentType) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CustomVideoCodecInfo{codecName=");
        sbA0k.append(this.codecName);
        sbA0k.append(",contentType=");
        sbA0k.append(this.contentType);
        sbA0k.append(",version=");
        sbA0k.append(this.version);
        sbA0k.append(",supportedUserIds=");
        return AbstractC165637oT.A0v(this.supportedUserIds, sbA0k);
    }
}
