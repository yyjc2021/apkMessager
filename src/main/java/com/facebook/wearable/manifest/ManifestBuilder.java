package com.facebook.wearable.manifest;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C40468JFn;

/* loaded from: classes8.dex */
public final class ManifestBuilder {
    public static final C40468JFn Companion = new C40468JFn();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
        C20050pB.loadLibrary("manifest_jni");
    }

    private final native boolean addApp(byte[] bArr, byte[] bArr2, String str);

    private final native boolean addDevice(byte[] bArr, byte[] bArr2, byte[] bArr3, String str, String str2, long j);

    private final native int appsSize();

    private final native byte[] build(byte[] bArr, byte[] bArr2);

    private final native int devicesSize();

    private final native HybridData initHybrid();

    private final native int load(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public final native byte[] randomKey();

    private final native boolean removeApp(byte[] bArr);

    private final native boolean removeDevice(byte[] bArr);

    private final native void setup(byte[] bArr);

    private final native int version();
}
