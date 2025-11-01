package com.facebook.cameracore.ardelivery.xplat.sparkvision;

import com.facebook.cameracore.ardelivery.sparkvision.SparkVisionMetadataResponse;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C47113McZ;

/* loaded from: classes9.dex */
public final class SparkVisionMetadataCallback {
    public static final C47113McZ Companion = new C47113McZ();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-spark-vision-downloader");
    }

    public SparkVisionMetadataCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public final native void onFailure(String str);

    public final native void onSuccess(SparkVisionMetadataResponse sparkVisionMetadataResponse);
}
