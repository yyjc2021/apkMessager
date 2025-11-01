package com.facebook.rsys.livevideo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class LiveStreamOptInInfo {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(14);
    public static long sMcfTypeId;
    public final int audience;
    public final String hostId;
    public final int target;
    public final String targetName;

    public LiveStreamOptInInfo(int i, int i2, String str, String str2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        this.audience = i;
        this.target = i2;
        this.targetName = str;
        this.hostId = str2;
    }

    public static native LiveStreamOptInInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveStreamOptInInfo) {
                LiveStreamOptInInfo liveStreamOptInInfo = (LiveStreamOptInInfo) obj;
                if (this.audience == liveStreamOptInInfo.audience && this.target == liveStreamOptInInfo.target) {
                    String str = this.targetName;
                    String str2 = liveStreamOptInInfo.targetName;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.hostId;
                        String str4 = liveStreamOptInInfo.hostId;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + this.audience) * 31) + this.target) * 31) + C18P.A05(this.targetName)) * 31) + AbstractC93734aB.A04(this.hostId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LiveStreamOptInInfo{audience=");
        sbA0k.append(this.audience);
        sbA0k.append(",target=");
        sbA0k.append(this.target);
        sbA0k.append(",targetName=");
        sbA0k.append(this.targetName);
        sbA0k.append(",hostId=");
        return AbstractC165647oU.A0b(this.hostId, sbA0k);
    }
}
