package com.facebook.rsys.coexcallcontext.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchContext {
    public static InterfaceC881448s CONVERTER = S1J.A00(9);
    public static long sMcfTypeId;
    public final String cowatchMediaId;
    public final String cowatchMediaSource;
    public final String cowatchPromoSource;
    public final boolean pauseOnStart;

    public CowatchContext(String str, String str2, String str3, boolean z) {
        C1RM.A00(str);
        C1RM.A00(str2);
        AbstractC165627oS.A1S(str3, z);
        this.cowatchMediaId = str;
        this.cowatchMediaSource = str2;
        this.cowatchPromoSource = str3;
        this.pauseOnStart = z;
    }

    public static native CowatchContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchContext) {
                CowatchContext cowatchContext = (CowatchContext) obj;
                if (!this.cowatchMediaId.equals(cowatchContext.cowatchMediaId) || !this.cowatchMediaSource.equals(cowatchContext.cowatchMediaSource) || !this.cowatchPromoSource.equals(cowatchContext.cowatchPromoSource) || this.pauseOnStart != cowatchContext.pauseOnStart) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.cowatchPromoSource, AnonymousClass001.A04(this.cowatchMediaSource, AnonymousClass001.A04(this.cowatchMediaId, 527))) + (this.pauseOnStart ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchContext{cowatchMediaId=");
        sbA0k.append(this.cowatchMediaId);
        sbA0k.append(",cowatchMediaSource=");
        sbA0k.append(this.cowatchMediaSource);
        sbA0k.append(",cowatchPromoSource=");
        sbA0k.append(this.cowatchPromoSource);
        sbA0k.append(",pauseOnStart=");
        return AbstractC165647oU.A0c(sbA0k, this.pauseOnStart);
    }
}
