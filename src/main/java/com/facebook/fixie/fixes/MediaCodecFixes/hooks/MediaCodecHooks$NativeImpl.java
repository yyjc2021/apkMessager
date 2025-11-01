package com.facebook.fixie.fixes.MediaCodecFixes.hooks;

import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MediaCodecHooks$NativeImpl {
    static {
        C20050pB.loadLibrary("mediacodechooks_jni");
    }

    public static native boolean install(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7);
}
