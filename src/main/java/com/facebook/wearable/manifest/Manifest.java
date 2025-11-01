package com.facebook.wearable.manifest;

import com.facebook.jni.HybridData;
import com.facebook.wearable.airshield.security.Hash;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import java.util.List;
import p000X.AbstractC061004r;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C40467JFm;
import p000X.EnumC39888IwX;
import p000X.EnumC39903Iwm;
import p000X.QTD;

/* loaded from: classes8.dex */
public final class Manifest {
    public static final C40467JFm Companion = new C40467JFm();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
        C20050pB.loadLibrary("manifest_jni");
    }

    private final native ManifestApp[] apps();

    private final native int appsSize();

    private final native byte[] deriveSourceKey(byte[] bArr);

    private final native int devicesSize();

    private final native int findPeer(byte[] bArr);

    private final native byte[] getAuthorityPublicKey();

    private final native byte[] getConstellationGroupId();

    private final native ManifestDevice getDeviceNative(byte[] bArr);

    private final native HybridData initHybrid();

    private final native byte[] keyTag(byte[] bArr);

    private final native ManifestDevice[] listDevices();

    private final native int load(byte[] bArr);

    private final native int loadApps(byte[] bArr, int i);

    private final native int loadAppsBySymmetricKey(byte[] bArr);

    private final native int loadDevices(byte[] bArr, int i);

    private final native int loadDevicesBySymmetricKey(byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setup(byte[] bArr);

    private final native int verify(byte[] bArr);

    private final native int version();

    public final ManifestDevice getDevice(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        return getDeviceNative(bArr);
    }

    public final List getDevicesList() {
        return AbstractC061004r.A0D(listDevices());
    }

    public final int getDevicesSize() {
        return devicesSize();
    }

    public final int getVersion() {
        return version();
    }

    public final Hash keyTag(PublicKey publicKey) {
        C24750yX.A0G(publicKey, 0);
        byte[] bArrKeyTag = keyTag(publicKey.serialize());
        QTD qtd = Hash.Companion;
        return QTD.A00(bArrKeyTag);
    }

    public final EnumC39903Iwm loadData(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        int iLoad = load(bArr);
        for (EnumC39903Iwm enumC39903Iwm : EnumC39903Iwm.A00) {
            if (enumC39903Iwm.value == iLoad) {
                return enumC39903Iwm;
            }
        }
        return EnumC39903Iwm.A09;
    }

    public final EnumC39903Iwm loadDevices(PrivateKey privateKey, EnumC39888IwX enumC39888IwX) {
        C24750yX.A0G(enumC39888IwX, 1);
        int iLoadDevices = loadDevices(privateKey.serialize(), enumC39888IwX.value);
        for (EnumC39903Iwm enumC39903Iwm : EnumC39903Iwm.A00) {
            if (enumC39903Iwm.value == iLoadDevices) {
                return enumC39903Iwm;
            }
        }
        return EnumC39903Iwm.A09;
    }
}
