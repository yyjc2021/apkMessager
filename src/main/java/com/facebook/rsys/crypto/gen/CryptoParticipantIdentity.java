package com.facebook.rsys.crypto.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Arrays;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CryptoParticipantIdentity {
    public static InterfaceC881448s CONVERTER = new C187028r1(35);
    public static long sMcfTypeId;
    public final boolean isNewIdentityKey;
    public final String participantId;
    public final byte[] publicIdentityKey;

    public CryptoParticipantIdentity(String str, byte[] bArr, boolean z) {
        if (str == null) {
            C1RM.A00(str);
        } else if (bArr != null) {
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null) {
                this.participantId = str;
                this.publicIdentityKey = bArr;
                this.isNewIdentityKey = z;
                return;
            }
            C1RM.A00(boolValueOf);
        } else {
            C1RM.A00(bArr);
        }
        throw C0RU.createAndThrow();
    }

    public static native CryptoParticipantIdentity createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CryptoParticipantIdentity) {
                CryptoParticipantIdentity cryptoParticipantIdentity = (CryptoParticipantIdentity) obj;
                if (!this.participantId.equals(cryptoParticipantIdentity.participantId) || !Arrays.equals(this.publicIdentityKey, cryptoParticipantIdentity.publicIdentityKey) || this.isNewIdentityKey != cryptoParticipantIdentity.isNewIdentityKey) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.participantId, 527) + Arrays.hashCode(this.publicIdentityKey)) * 31) + (this.isNewIdentityKey ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CryptoParticipantIdentity{participantId=");
        sbA0k.append(this.participantId);
        sbA0k.append(",publicIdentityKey=");
        sbA0k.append(this.publicIdentityKey);
        sbA0k.append(",isNewIdentityKey=");
        return AbstractC165647oU.A0c(sbA0k, this.isNewIdentityKey);
    }
}
