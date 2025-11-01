package com.facebook.privacy.e2ee;

import java.util.Arrays;
import java.util.Comparator;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.MHF;

/* loaded from: classes9.dex */
public final class EncryptedDEK {
    public final byte[] _encryptedDEK;
    public final String receiverDeviceUuid;
    public final String receiverPKFingerPrint;
    public final MHF version;

    public final class EncryptedDEKComparator implements Comparator {
        @Override // java.util.Comparator
        public int compare(EncryptedDEK encryptedDEK, EncryptedDEK encryptedDEK2) {
            boolean zA0V = C24750yX.A0V(encryptedDEK, encryptedDEK2);
            int iHashCode = encryptedDEK.hashCode();
            int iHashCode2 = encryptedDEK2.hashCode();
            if (iHashCode == iHashCode2) {
                return 0;
            }
            if (iHashCode < iHashCode2) {
                return -1;
            }
            return zA0V ? 1 : 0;
        }
    }

    public EncryptedDEK(String str, byte[] bArr, String str2, MHF mhf) {
        AbstractC93764aE.A0k(2, bArr, str2, mhf);
        this.receiverDeviceUuid = str;
        this.receiverPKFingerPrint = str2;
        this.version = mhf;
        this._encryptedDEK = AbstractC44814L6t.A1a(bArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                EncryptedDEK encryptedDEK = (EncryptedDEK) obj;
                if (!C24750yX.areEqual(this.receiverDeviceUuid, encryptedDEK.receiverDeviceUuid) || !Arrays.equals(this._encryptedDEK, encryptedDEK._encryptedDEK) || !C24750yX.areEqual(this.receiverPKFingerPrint, encryptedDEK.receiverPKFingerPrint) || this.version != encryptedDEK.version) {
                }
            }
            return false;
        }
        return true;
    }

    public final byte[] getEncryptedDEK() {
        return AbstractC44814L6t.A1a(this._encryptedDEK);
    }

    public final String getReceiverDeviceUuid() {
        return this.receiverDeviceUuid;
    }

    public final String getReceiverPKFingerPrint() {
        return this.receiverPKFingerPrint;
    }

    public final MHF getVersion() {
        return this.version;
    }

    public int hashCode() {
        return C18N.A07(this.version, AnonymousClass001.A04(this.receiverPKFingerPrint, ((C18P.A06(this.receiverDeviceUuid) * 31) + Arrays.hashCode(this._encryptedDEK)) * 31));
    }
}
