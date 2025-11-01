package com.facebook.distribgw.rtc.holder.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C1RM;
import p000X.C44895LAt;
import p000X.InterfaceC881448s;

/* loaded from: classes9.dex */
public class DgwAuth {
    public static InterfaceC881448s CONVERTER = new C44895LAt(0);
    public static long sMcfTypeId;
    public final String authToken;
    public final int authType;
    public final String uuid;

    public DgwAuth(int i, String str, String str2) {
        C1RM.A00(Integer.valueOf(i));
        C1RM.A00(str);
        C1RM.A00(str2);
        this.authType = i;
        this.authToken = str;
        this.uuid = str2;
    }

    public static native DgwAuth createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DgwAuth) {
                DgwAuth dgwAuth = (DgwAuth) obj;
                if (this.authType != dgwAuth.authType || !this.authToken.equals(dgwAuth.authToken) || !this.uuid.equals(dgwAuth.uuid)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.uuid, AnonymousClass001.A04(this.authToken, (527 + this.authType) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DgwAuth{authType=");
        sbA0k.append(this.authType);
        sbA0k.append(",authToken=");
        sbA0k.append(this.authToken);
        sbA0k.append(",uuid=");
        return AbstractC165647oU.A0b(this.uuid, sbA0k);
    }
}
