package com.facebook.mobileconfig;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MobileConfigFetcherHandler {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    public MobileConfigFetcherHandler(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private native void onCompletion(boolean z, String str);
}
