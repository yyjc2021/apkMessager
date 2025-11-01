package com.facebook.cameracore.mediapipeline.services.networking.implementation;

import com.facebook.cameracore.mediapipeline.services.networking.interfaces.NetworkClient;
import com.facebook.jni.HybridData;
import com.facebook.native_bridge.NativeDataPromise;
import p000X.C49189Niw;
import p000X.L9u;

/* loaded from: classes9.dex */
public class NetworkClientImpl extends NetworkClient {
    public final C49189Niw mWorker;

    public NetworkClientImpl(C49189Niw c49189Niw) {
        this.mWorker = c49189Niw;
        this.mHybridData = initHybrid();
    }

    private native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.services.networking.interfaces.NetworkClient
    public void sendRequest(NativeDataPromise nativeDataPromise, String str, String str2, String str3, String[] strArr, String[] strArr2, boolean z) {
        try {
            this.mWorker.A00(L9u.A00(nativeDataPromise, this, 9), str, str2, str3, new HTTPClientResponseHandler(), strArr, strArr2, z);
        } catch (Exception e) {
            nativeDataPromise.setException(e.toString());
        }
    }
}
