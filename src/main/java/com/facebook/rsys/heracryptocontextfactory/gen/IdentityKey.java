package com.facebook.rsys.heracryptocontextfactory.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class IdentityKey {
    public static InterfaceC881448s CONVERTER = S1J.A00(42);
    public static long sMcfTypeId;
    public final PublicKeyHolder privateKey;
    public final PublicKeyHolder publicKey;

    public IdentityKey(PublicKeyHolder publicKeyHolder, PublicKeyHolder publicKeyHolder2) {
        C1RM.A00(publicKeyHolder);
        C1RM.A00(publicKeyHolder2);
        this.publicKey = publicKeyHolder;
        this.privateKey = publicKeyHolder2;
    }

    public static native IdentityKey createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IdentityKey) {
                IdentityKey identityKey = (IdentityKey) obj;
                if (!this.publicKey.equals(identityKey.publicKey) || !this.privateKey.equals(identityKey.privateKey)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.privateKey, AnonymousClass002.A03(this.publicKey, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IdentityKey{publicKey=");
        sbA0k.append(this.publicKey);
        sbA0k.append(",privateKey=");
        return AbstractC165637oT.A0v(this.privateKey, sbA0k);
    }
}
