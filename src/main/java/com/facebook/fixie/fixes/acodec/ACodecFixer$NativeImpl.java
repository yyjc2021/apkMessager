package com.facebook.fixie.fixes.acodec;

import p000X.C20050pB;

/* loaded from: classes4.dex */
public class ACodecFixer$NativeImpl {
    static {
        C20050pB.loadLibrary("acodechooks_jni");
    }

    public static native boolean install(boolean z);
}
