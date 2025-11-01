package com.facebook.mobileconfig;

import p000X.C20050pB;

/* loaded from: classes2.dex */
public class MobileConfigNativeFileRepository {
    public static String TAG = "MobileConfigNativeFileRepository";
    public static boolean isNativeBridgeInitialized;

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    public static synchronized void registerFileRepository() {
        if (!isNativeBridgeInitialized) {
            registerNativeBridge();
            isNativeBridgeInitialized = true;
        }
    }

    public static native void registerNativeBridge();
}
