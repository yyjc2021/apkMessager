package com.facebook.spherical.photo.metadata.parser;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public class NativeSphericalProcessing {
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("fbsphericalprocessing");
    }

    public static native HybridData initHybrid(String str);

    public native boolean nativeTryDeriveSphericalMetadata(String str, String str2, String str3, int i, int i2, String str4, int i3, NativeSphericalPhotoMetadata nativeSphericalPhotoMetadata);

    public native boolean nativeTryDeriveSphericalMetadataWithFov(int i, int i2, int i3, double d, NativeSphericalPhotoMetadata nativeSphericalPhotoMetadata);
}
