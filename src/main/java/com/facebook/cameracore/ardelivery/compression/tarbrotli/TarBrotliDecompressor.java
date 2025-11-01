package com.facebook.cameracore.ardelivery.compression.tarbrotli;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class TarBrotliDecompressor {
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("tar-brotli-archive-native");
    }

    public static native HybridData initHybrid();

    private native int unarchiveFileNative(String str, String str2);
}
