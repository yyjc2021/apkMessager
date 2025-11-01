package com.facebook.cameracore.ardelivery.effectasyncassetfetcher.listener;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47102McK;

/* loaded from: classes9.dex */
public abstract class OnAsyncAssetFetchCompletedListener {
    public static final C47102McK Companion = new C47102McK();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-android-async-asset-fetcher-listener");
    }

    public OnAsyncAssetFetchCompletedListener(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public abstract void onAsyncAssetFetchCompleted(String str, String str2);
}
