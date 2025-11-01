package com.facebook.mobileconfig;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public class MobileConfigOrderGeneration {
    public final HybridData mHybridData;

    public MobileConfigOrderGeneration() {
        C20050pB.loadLibrary("mobileconfig-stub-funcs");
        this.mHybridData = initHybrid();
    }

    public static native HybridData initHybrid();

    public native void collectAccessOrder(long j);
}
