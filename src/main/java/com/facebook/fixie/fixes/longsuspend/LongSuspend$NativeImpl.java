package com.facebook.fixie.fixes.longsuspend;

import p000X.C20050pB;

/* loaded from: classes5.dex */
public final class LongSuspend$NativeImpl {
    public static final LongSuspend$NativeImpl INSTANCE = new LongSuspend$NativeImpl();

    static {
        C20050pB.loadLibrary("longsuspend");
    }

    public static final native void nativeInstall();
}
