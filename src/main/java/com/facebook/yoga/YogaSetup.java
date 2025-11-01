package com.facebook.yoga;

import p000X.C20050pB;

/* loaded from: classes5.dex */
public class YogaSetup {
    static {
        C20050pB.loadLibrary("yoga_internal");
    }

    public static long getLithoConfig() {
        return 0L;
    }

    public static native void jni_enableFacebookInstrumentation();

    public static native void jni_resetCounters();
}
