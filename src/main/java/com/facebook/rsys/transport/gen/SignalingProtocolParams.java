package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AAP;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class SignalingProtocolParams {
    public static InterfaceC881448s CONVERTER = new AAP(1);
    public static long sMcfTypeId;
    public final UllcParams ullc;

    public SignalingProtocolParams(UllcParams ullcParams) {
        this.ullc = ullcParams;
    }

    public static native SignalingProtocolParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SignalingProtocolParams) {
                UllcParams ullcParams = this.ullc;
                UllcParams ullcParams2 = ((SignalingProtocolParams) obj).ullc;
                if (ullcParams != null ? !ullcParams.equals(ullcParams2) : ullcParams2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + AnonymousClass001.A00(this.ullc);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SignalingProtocolParams{ullc=");
        sbA0k.append(this.ullc);
        return C18O.A0n(sbA0k);
    }
}
