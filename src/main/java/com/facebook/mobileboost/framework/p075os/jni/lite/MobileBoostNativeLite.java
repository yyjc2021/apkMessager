package com.facebook.mobileboost.framework.p075os.jni.lite;

import p000X.C20050pB;

/* loaded from: classes.dex */
public class MobileBoostNativeLite {
    public static boolean sNativeLibLoaded;

    public static native void clearMlockCache();

    public static native void mlockPages(String str, int i, int i2, int i3, boolean z);

    static {
        try {
            sNativeLibLoaded = C20050pB.loadLibrary("fb_mboost-lite");
        } catch (UnsatisfiedLinkError unused) {
            sNativeLibLoaded = false;
        }
    }
}
