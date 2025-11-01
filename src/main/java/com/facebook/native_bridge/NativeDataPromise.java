package com.facebook.native_bridge;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class NativeDataPromise {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("native_bridge");
    }

    public NativeDataPromise(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native void setException(String str);

    public native void setValue(Object obj);
}
