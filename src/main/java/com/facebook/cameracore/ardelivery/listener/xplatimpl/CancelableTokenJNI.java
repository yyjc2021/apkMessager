package com.facebook.cameracore.ardelivery.listener.xplatimpl;

import com.facebook.cameracore.ardelivery.listener.CancelableToken;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C47104McM;
import p000X.OTU;

/* loaded from: classes9.dex */
public final class CancelableTokenJNI implements OTU, CancelableToken {
    public static final C47104McM Companion = new C47104McM();
    public static final String TAG = "CancelableTokenJNI";
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-android-listener");
    }

    public CancelableTokenJNI(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private final native void nativeCancel();

    @Override // p000X.OTU
    public boolean cancel() {
        nativeCancel();
        return true;
    }

    public void setPrefetch(boolean z) {
    }
}
