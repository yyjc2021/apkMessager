package com.facebook.privacy.e2ee;

import java.util.Arrays;
import java.util.Comparator;
import p000X.AbstractC22360AkL;
import p000X.AbstractC44814L6t;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.MHF;
import p000X.MHG;

/* loaded from: classes9.dex */
public final class EncryptedSymmetricKey {
    public final byte[] _encryptedDEK;
    public final MHF publicKeyVersion;
    public final String receiverPKFingerPrint;
    public final MHG symmetricKeyVersion;

    public final class EncryptedSymmetricKeyComparator implements Comparator {
        @Override // java.util.Comparator
        public int compare(EncryptedSymmetricKey encryptedSymmetricKey, EncryptedSymmetricKey encryptedSymmetricKey2) {
            boolean zA0V = C24750yX.A0V(encryptedSymmetricKey, encryptedSymmetricKey2);
            int iHashCode = encryptedSymmetricKey.hashCode();
            int iHashCode2 = encryptedSymmetricKey2.hashCode();
            if (iHashCode == iHashCode2) {
                return 0;
            }
            if (iHashCode < iHashCode2) {
                return -1;
            }
            return zA0V ? 1 : 0;
        }
    }

    public EncryptedSymmetricKey(byte[] bArr, String str, MHF mhf, MHG mhg) {
        AbstractC22360AkL.A1N(bArr, mhg);
        this.receiverPKFingerPrint = str;
        this.publicKeyVersion = mhf;
        this.symmetricKeyVersion = mhg;
        this._encryptedDEK = AbstractC44814L6t.A1a(bArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                EncryptedSymmetricKey encryptedSymmetricKey = (EncryptedSymmetricKey) obj;
                if (!Arrays.equals(this._encryptedDEK, encryptedSymmetricKey._encryptedDEK) || !C24750yX.areEqual(this.receiverPKFingerPrint, encryptedSymmetricKey.receiverPKFingerPrint) || this.publicKeyVersion != encryptedSymmetricKey.publicKeyVersion || this.symmetricKeyVersion != encryptedSymmetricKey.symmetricKeyVersion) {
                }
            }
            return false;
        }
        return true;
    }

    public final byte[] getEncryptedDEK() {
        return AbstractC44814L6t.A1a(this._encryptedDEK);
    }

    public final MHF getPublicKeyVersion() {
        return this.publicKeyVersion;
    }

    public final String getReceiverPKFingerPrint() {
        return this.receiverPKFingerPrint;
    }

    public final MHG getSymmetricKeyVersion() {
        return this.symmetricKeyVersion;
    }

    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this._encryptedDEK) * 31) + C18P.A06(this.receiverPKFingerPrint)) * 31;
        MHF mhf = this.publicKeyVersion;
        return C18N.A07(this.symmetricKeyVersion, (iHashCode + (mhf != null ? mhf.hashCode() : 0)) * 31);
    }
}
