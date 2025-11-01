package com.facebook.mobileconfig;

import com.facebook.jni.HybridData;
import dalvik.annotation.optimization.NeverInline;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MobileConfigCoreParams {
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    @NeverInline
    public MobileConfigCoreParams() {
    }

    public static native HybridData initHybrid();

    public native boolean isMCListEnabled();

    public native void setMCListEnabled(boolean z);

    public native void setSkipBufferVerification(boolean z);

    public native boolean skipBufferVerification();
}
