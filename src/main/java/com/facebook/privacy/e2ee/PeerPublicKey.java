package com.facebook.privacy.e2ee;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C24750yX;
import p000X.MHF;

/* loaded from: classes9.dex */
public final class PeerPublicKey {
    public static final String BACKUP_DEVICE_ID = "device_id_for_backup";
    public static final Companion Companion = new Companion();

    @SerializedName("mPublicKey")
    public final byte[] _publicKey;

    @SerializedName("mCreationTimeOnDevice")
    public final int creationTimeOnDevice;

    @SerializedName("mDeviceUuid")
    public final String deviceUuid;

    @SerializedName("mKeyType")
    public final PublicKeyType keyType;

    @SerializedName("mPKFingerPrint")
    public final String pkFingerPrint;

    @SerializedName("mVersion")
    public final MHF version;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PeerPublicKey(String str, byte[] bArr, MHF mhf, PublicKeyType publicKeyType) {
        this(str, bArr, mhf, publicKeyType, (int) AnonymousClass001.A06());
        AbstractC93764aE.A0k(2, bArr, mhf, publicKeyType);
    }

    public static final PeerPublicKey createPeerPublicKeyForBackup(byte[] bArr, MHF mhf, PublicKeyType publicKeyType, int i) {
        return Companion.createPeerPublicKeyForBackup(bArr, mhf, publicKeyType, i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                PeerPublicKey peerPublicKey = (PeerPublicKey) obj;
                if (!C24750yX.areEqual(this.deviceUuid, peerPublicKey.deviceUuid) || !Arrays.equals(this._publicKey, AbstractC44814L6t.A1a(peerPublicKey._publicKey)) || !C24750yX.areEqual(this.pkFingerPrint, peerPublicKey.pkFingerPrint) || this.version != peerPublicKey.version || this.keyType != peerPublicKey.keyType || this.creationTimeOnDevice != peerPublicKey.creationTimeOnDevice) {
                }
            }
            return false;
        }
        return true;
    }

    public final int getCreationTimeOnDevice() {
        return this.creationTimeOnDevice;
    }

    public final String getDeviceUuid() {
        return this.deviceUuid;
    }

    public final PublicKeyType getKeyType() {
        return this.keyType;
    }

    public final String getPKFingerPrint() {
        return this.pkFingerPrint;
    }

    public final String getPkFingerPrint() {
        return this.pkFingerPrint;
    }

    public final byte[] getPublicKey() {
        return AbstractC44814L6t.A1a(this._publicKey);
    }

    public final MHF getVersion() {
        return this.version;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.keyType, AnonymousClass002.A03(this.version, AnonymousClass001.A04(this.pkFingerPrint, ((C18P.A06(this.deviceUuid) * 31) + Arrays.hashCode(this._publicKey)) * 31))) + this.creationTimeOnDevice;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final PeerPublicKey createPeerPublicKeyForBackup(byte[] bArr, MHF mhf, PublicKeyType publicKeyType, int i) {
            AbstractC93764aE.A13(bArr, mhf, publicKeyType);
            return new PeerPublicKey(PeerPublicKey.BACKUP_DEVICE_ID, bArr, mhf, publicKeyType, i);
        }

        public Companion() {
        }
    }

    public /* synthetic */ PeerPublicKey(String str, byte[] bArr, MHF mhf, PublicKeyType publicKeyType, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bArr, mhf, publicKeyType, (i2 & 16) != 0 ? (int) AnonymousClass001.A06() : i);
    }

    public PeerPublicKey(String str, byte[] bArr, MHF mhf, PublicKeyType publicKeyType, int i) {
        AbstractC93764aE.A0k(2, bArr, mhf, publicKeyType);
        this.deviceUuid = str;
        this.version = mhf;
        this.keyType = publicKeyType;
        this.creationTimeOnDevice = i;
        this._publicKey = AbstractC44814L6t.A1a(bArr);
        this.pkFingerPrint = E2EEUtil.computePKFingerPrint(bArr, mhf, publicKeyType, i);
    }
}
