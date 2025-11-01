package com.facebook.rsys.livevideo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class LiveVideoCreationParameters {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(16);
    public static long sMcfTypeId;
    public final int audience;
    public final boolean autoStart;
    public final ArrayList friendsList;
    public final String funnelSessionId;
    public final ArrayList shareSurfaces;
    public final int target;
    public final String targetId;
    public final String title;

    public LiveVideoCreationParameters(int i, int i2, String str, ArrayList arrayList, String str2, String str3, boolean z, ArrayList arrayList2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        C1RM.A00(str);
        AbstractC165627oS.A1S(str3, z);
        this.audience = i;
        this.target = i2;
        this.targetId = str;
        this.friendsList = arrayList;
        this.title = str2;
        this.funnelSessionId = str3;
        this.autoStart = z;
        this.shareSurfaces = arrayList2;
    }

    public static native LiveVideoCreationParameters createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LiveVideoCreationParameters) {
                LiveVideoCreationParameters liveVideoCreationParameters = (LiveVideoCreationParameters) obj;
                if (this.audience == liveVideoCreationParameters.audience && this.target == liveVideoCreationParameters.target && this.targetId.equals(liveVideoCreationParameters.targetId)) {
                    ArrayList arrayList = this.friendsList;
                    ArrayList arrayList2 = liveVideoCreationParameters.friendsList;
                    if (arrayList != null ? arrayList.equals(arrayList2) : arrayList2 == null) {
                        String str = this.title;
                        String str2 = liveVideoCreationParameters.title;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                        if (this.funnelSessionId.equals(liveVideoCreationParameters.funnelSessionId) && this.autoStart == liveVideoCreationParameters.autoStart) {
                            ArrayList arrayList3 = this.shareSurfaces;
                            ArrayList arrayList4 = liveVideoCreationParameters.shareSurfaces;
                            if (arrayList3 == null) {
                                if (arrayList4 != null) {
                                    return false;
                                }
                            } else if (arrayList3.equals(arrayList4)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.funnelSessionId, (((AnonymousClass001.A04(this.targetId, (((527 + this.audience) * 31) + this.target) * 31) + AnonymousClass001.A00(this.friendsList)) * 31) + C18P.A05(this.title)) * 31) + (this.autoStart ? 1 : 0)) * 31) + AbstractC93734aB.A02(this.shareSurfaces);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LiveVideoCreationParameters{audience=");
        sbA0k.append(this.audience);
        sbA0k.append(",target=");
        sbA0k.append(this.target);
        sbA0k.append(",targetId=");
        sbA0k.append(this.targetId);
        sbA0k.append(",friendsList=");
        sbA0k.append(this.friendsList);
        sbA0k.append(",title=");
        sbA0k.append(this.title);
        sbA0k.append(",funnelSessionId=");
        sbA0k.append(this.funnelSessionId);
        sbA0k.append(",autoStart=");
        sbA0k.append(this.autoStart);
        sbA0k.append(",shareSurfaces=");
        return AbstractC165637oT.A0v(this.shareSurfaces, sbA0k);
    }
}
