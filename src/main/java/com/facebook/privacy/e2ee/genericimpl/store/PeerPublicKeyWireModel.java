package com.facebook.privacy.e2ee.genericimpl.store;

import p000X.C0RU;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class PeerPublicKeyWireModel {
    public int creationTimeOnDevice;
    public String deviceUuid;
    public String keyType;
    public byte[] publicKey;
    public String version;

    public final int getCreationTimeOnDevice() {
        return this.creationTimeOnDevice;
    }

    public final String getDeviceUuid() {
        return this.deviceUuid;
    }

    public final String getKeyType() {
        String str = this.keyType;
        if (str != null) {
            return str;
        }
        C24750yX.A0O("keyType");
        throw C0RU.createAndThrow();
    }

    public final byte[] getPublicKey() {
        byte[] bArr = this.publicKey;
        if (bArr != null) {
            return bArr;
        }
        C24750yX.A0O("publicKey");
        throw C0RU.createAndThrow();
    }

    public final String getVersion() {
        String str = this.version;
        if (str != null) {
            return str;
        }
        C24750yX.A0O(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
        throw C0RU.createAndThrow();
    }

    public final void setCreationTimeOnDevice(int i) {
        this.creationTimeOnDevice = i;
    }

    public final void setDeviceUuid(String str) {
        this.deviceUuid = str;
    }

    public final void setKeyType(String str) {
        C24750yX.A0G(str, 0);
        this.keyType = str;
    }

    public final void setPublicKey(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        this.publicKey = bArr;
    }

    public final void setVersion(String str) {
        C24750yX.A0G(str, 0);
        this.version = str;
    }
}
