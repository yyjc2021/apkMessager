package com.facebook.common.threadutils;

import p000X.C20050pB;
import p000X.C27851Bg;
import p000X.C3DE;

/* loaded from: classes2.dex */
public final class ThreadUtils {
    public static final C3DE Companion = new C3DE();
    public static final ThreadUtils instance = new ThreadUtils();
    public final int maxAffinityMask = (1 << C27851Bg.A0Q.A07()) - 1;

    static {
        C20050pB.loadLibrary("threadutils-jni");
    }

    public static final native void nativeSetThreadAffinityMask(int i, int i2);
}
