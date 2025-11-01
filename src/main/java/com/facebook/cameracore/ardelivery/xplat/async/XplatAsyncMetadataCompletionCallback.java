package com.facebook.cameracore.ardelivery.xplat.async;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.McR;

/* loaded from: classes9.dex */
public final class XplatAsyncMetadataCompletionCallback {
    public static final McR Companion = new McR();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-async-downloader");
    }

    public XplatAsyncMetadataCompletionCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public final native void onFailure(String str);

    public final native void onSuccess(XplatAsyncMetadataResponse xplatAsyncMetadataResponse);
}
