package com.facebook.rsys.callcontext.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallContext {
    public static InterfaceC881448s CONVERTER = new C187028r1(18);
    public static long sMcfTypeId;
    public final McfReference appContext;
    public final int roomType;
    public final String selfActorId;
    public final String selfId;

    public CallContext(String str, String str2, int i, McfReference mcfReference) {
        if (str != null) {
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf == null) {
                C1RM.A00(numValueOf);
            } else {
                if (mcfReference != null) {
                    this.selfId = str;
                    this.selfActorId = str2;
                    this.roomType = i;
                    this.appContext = mcfReference;
                    return;
                }
                C1RM.A00(mcfReference);
            }
        } else {
            C1RM.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    public static native CallContext createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallContext) {
                CallContext callContext = (CallContext) obj;
                if (this.selfId.equals(callContext.selfId)) {
                    String str = this.selfActorId;
                    String str2 = callContext.selfActorId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.roomType != callContext.roomType || !this.appContext.equals(callContext.appContext)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.appContext, (((AnonymousClass001.A04(this.selfId, 527) + C18P.A05(this.selfActorId)) * 31) + this.roomType) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallContext{selfId=");
        sbA0k.append(this.selfId);
        sbA0k.append(",selfActorId=");
        sbA0k.append(this.selfActorId);
        sbA0k.append(",roomType=");
        sbA0k.append(this.roomType);
        sbA0k.append(",appContext=");
        return AbstractC165637oT.A0v(this.appContext, sbA0k);
    }
}
