package com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C47110McW;

/* loaded from: classes9.dex */
public final class XplatRemoteModelVersionFetchCompletionCallback {
    public static final C47110McW Companion = new C47110McW();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-remote-model-fetch-callback");
    }

    public XplatRemoteModelVersionFetchCompletionCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public final native void onFailure(String str);

    public final native void onSuccess(XplatModelVersionResponse xplatModelVersionResponse);
}
