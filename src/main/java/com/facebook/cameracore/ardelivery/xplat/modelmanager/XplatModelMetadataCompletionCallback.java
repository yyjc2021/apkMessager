package com.facebook.cameracore.ardelivery.xplat.modelmanager;

import com.facebook.jni.HybridData;
import java.util.List;
import p000X.C20050pB;
import p000X.C47108McU;

/* loaded from: classes9.dex */
public final class XplatModelMetadataCompletionCallback {
    public static final C47108McU Companion = new C47108McU();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-android-model-metadata-manager");
    }

    public XplatModelMetadataCompletionCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public final native void onFailure(String str);

    public final native void onSuccess(List list);
}
