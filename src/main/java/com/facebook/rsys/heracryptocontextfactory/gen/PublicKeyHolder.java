package com.facebook.rsys.heracryptocontextfactory.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Arrays;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class PublicKeyHolder {
    public static InterfaceC881448s CONVERTER = S1J.A00(43);
    public static long sMcfTypeId;
    public final byte[] data;
    public final long size;

    public PublicKeyHolder(byte[] bArr, long j) {
        C1RM.A00(bArr);
        AbstractC56225RyY.A16(j);
        this.data = bArr;
        this.size = j;
    }

    public static native PublicKeyHolder createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PublicKeyHolder) {
                PublicKeyHolder publicKeyHolder = (PublicKeyHolder) obj;
                if (!Arrays.equals(this.data, publicKeyHolder.data) || this.size != publicKeyHolder.size) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC50865Og0.A0F(this.data, 527) * 31) + C18O.A00(this.size);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PublicKeyHolder{data=");
        sbA0k.append(this.data);
        sbA0k.append(",size=");
        sbA0k.append(this.size);
        return C18O.A0n(sbA0k);
    }
}
