package com.facebook.msys.mci;

import p000X.C1HP;
import p000X.C20050pB;
import p000X.C3FM;

/* loaded from: classes2.dex */
public class JsonSerialization {
    public static boolean sInitialized;

    static {
        synchronized (C3FM.class) {
            if (!C3FM.A00) {
                C20050pB.loadLibrary("msysjniinfrajsonserialization");
                C3FM.A00 = true;
            }
        }
    }

    public static boolean isMCPEnabledForJsonSerialization() {
        return C1HP.A00(12);
    }

    public static native void nativeInitialize();
}
