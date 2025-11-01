package com.facebook.privacy.e2ee;

import com.google.gson.annotations.SerializedName;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22363AkO;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C46848MSs;
import p000X.MHF;

/* loaded from: classes9.dex */
public class DevicePKEKeypair {
    public static final Companion Companion = new Companion();
    public static final int KEYPAIR_VERSION_LENGTH = 4;
    public static final int PKE_KEYPAIR_CREATION_TIME_LENGTH = 4;
    public static final int PKE_KEYPAIR_VERSION_LENGTH = 4;
    public static final int devicePKEKeypairVersion = 1;

    @SerializedName("mPrivateKey")
    public final byte[] _privateKey;

    @SerializedName("mPublicKey")
    public final byte[] _publicKey;

    @SerializedName("mCreationTimeOnDevice")
    public final int creationTimeOnDevice;

    @SerializedName("keyPairVersion")
    public final KeyPairVersion keyPairVersion;

    @SerializedName("mKeyType")
    public final PublicKeyType keyType;

    @SerializedName("mPKFingerPrint")
    public final String pkFingerPrint;

    @SerializedName("mVersion")
    public final MHF version;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DevicePKEKeypair(C46848MSs c46848MSs) {
        this(c46848MSs, null);
        C24750yX.A0G(c46848MSs, 1);
    }

    public static final DevicePKEKeypair deserializeDevicePKEKeypair(byte[] bArr) {
        return Companion.deserializeDevicePKEKeypair(bArr);
    }

    private final int serializationSize() {
        return this.keyPairVersion != null ? 84 : 80;
    }

    public static final int serializedAsByteArraySize(boolean z) {
        return z ? 84 : 80;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                DevicePKEKeypair devicePKEKeypair = (DevicePKEKeypair) obj;
                if (this.keyType != devicePKEKeypair.keyType || this.version != devicePKEKeypair.version || !Arrays.equals(this._privateKey, AbstractC44814L6t.A1a(devicePKEKeypair._privateKey)) || !Arrays.equals(this._publicKey, AbstractC44814L6t.A1a(devicePKEKeypair._publicKey)) || this.creationTimeOnDevice != devicePKEKeypair.creationTimeOnDevice || !C24750yX.areEqual(this.pkFingerPrint, devicePKEKeypair.pkFingerPrint) || !C24750yX.areEqual(this.keyPairVersion, devicePKEKeypair.keyPairVersion)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int getCreationTimeOnDevice() {
        return this.creationTimeOnDevice;
    }

    public final KeyPairVersion getKeyPairVersion() {
        return this.keyPairVersion;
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

    public final byte[] getPrivateKey() {
        return AbstractC44814L6t.A1a(this._privateKey);
    }

    public final byte[] getPublicKey() {
        return AbstractC44814L6t.A1a(this._publicKey);
    }

    public final MHF getVersion() {
        return this.version;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.pkFingerPrint, (((AnonymousClass002.A03(this.version, C18N.A06(this.keyType)) + Arrays.hashCode(this._privateKey)) * 31) + Arrays.hashCode(this._publicKey)) * 31) + this.creationTimeOnDevice) * 31) + AnonymousClass001.A03(this.keyPairVersion);
    }

    public final byte[] serializeDevicePKEKeypair() {
        byte[] bArr = new byte[serializationSize()];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putInt(1);
        byteBufferWrap.putInt(this.version.value);
        byteBufferWrap.putInt(this.keyType.getValue());
        byteBufferWrap.put(this._privateKey);
        byteBufferWrap.put(this._publicKey);
        byteBufferWrap.putInt(this.creationTimeOnDevice);
        KeyPairVersion keyPairVersion = this.keyPairVersion;
        if (keyPairVersion != null) {
            byteBufferWrap.putInt((int) keyPairVersion.versionNumber);
        }
        return bArr;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final DevicePKEKeypair deserializeDevicePKEKeypair(byte[] bArr) {
            PublicKeyType publicKeyTypeFromInteger;
            C24750yX.A0G(bArr, 0);
            if (bArr.length >= 80) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                byteBufferWrap.getInt();
                MHF mhf = byteBufferWrap.getInt() == 1 ? MHF.A03 : MHF.A02;
                if (mhf != MHF.A02 && (publicKeyTypeFromInteger = PublicKeyType.Companion.fromInteger(byteBufferWrap.getInt())) != PublicKeyType.INVALID) {
                    byte[] bArr2 = new byte[32];
                    byte[] bArr3 = new byte[32];
                    byteBufferWrap.get(bArr2);
                    byteBufferWrap.get(bArr3);
                    return new DevicePKEKeypair(mhf, publicKeyTypeFromInteger, bArr2, bArr3, byteBufferWrap.getInt(), byteBufferWrap.remaining() >= 4 ? new KeyPairVersion(byteBufferWrap.getInt() & KeyPairVersion.UINT32MAX) : null);
                }
            }
            return null;
        }

        public final int serializedAsByteArraySize(boolean z) {
            return z ? 84 : 80;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DevicePKEKeypair(C46848MSs c46848MSs, KeyPairVersion keyPairVersion) {
        this(c46848MSs.A00, PublicKeyType.FROM_RANDOM, AbstractC44814L6t.A1a(c46848MSs.A01), AbstractC44814L6t.A1a(c46848MSs.A02), (int) AnonymousClass001.A06(), keyPairVersion);
        C24750yX.A0G(c46848MSs, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DevicePKEKeypair(MHF mhf, PublicKeyType publicKeyType, byte[] bArr, byte[] bArr2, int i) {
        this(mhf, publicKeyType, bArr, bArr2, i, null);
        AbstractC22363AkO.A1U(mhf, publicKeyType, bArr, bArr2);
    }

    public DevicePKEKeypair(MHF mhf, PublicKeyType publicKeyType, byte[] bArr, byte[] bArr2, int i, KeyPairVersion keyPairVersion) {
        AbstractC22363AkO.A1U(mhf, publicKeyType, bArr, bArr2);
        this.version = mhf;
        this.keyType = publicKeyType;
        this.creationTimeOnDevice = i;
        this.keyPairVersion = keyPairVersion;
        this._privateKey = AbstractC44814L6t.A1a(bArr);
        this._publicKey = AbstractC44814L6t.A1a(bArr2);
        this.pkFingerPrint = E2EEUtil.computePKFingerPrint(bArr2, mhf, publicKeyType, i);
    }

    public /* synthetic */ DevicePKEKeypair(C46848MSs c46848MSs, KeyPairVersion keyPairVersion, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c46848MSs, (i & 2) != 0 ? null : keyPairVersion);
    }

    public /* synthetic */ DevicePKEKeypair(MHF mhf, PublicKeyType publicKeyType, byte[] bArr, byte[] bArr2, int i, KeyPairVersion keyPairVersion, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mhf, publicKeyType, bArr, bArr2, i, (i2 & 32) != 0 ? null : keyPairVersion);
    }
}
