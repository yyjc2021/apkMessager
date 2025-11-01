package com.facebook.rsys.netobject.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class NetObjectPeerMetadata {
    public static InterfaceC881448s CONVERTER = S1J.A00(76);
    public static long sMcfTypeId;
    public final String clientVersion;

    public NetObjectPeerMetadata(String str) {
        this.clientVersion = str;
    }

    public static native NetObjectPeerMetadata createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NetObjectPeerMetadata) {
                String str = this.clientVersion;
                String str2 = ((NetObjectPeerMetadata) obj).clientVersion;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.clientVersion);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("NetObjectPeerMetadata{clientVersion=", this.clientVersion, "}");
    }
}
