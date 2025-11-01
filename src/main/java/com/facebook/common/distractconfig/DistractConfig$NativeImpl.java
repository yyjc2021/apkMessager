package com.facebook.common.distractconfig;

import p000X.C20050pB;

/* loaded from: classes.dex */
public final class DistractConfig$NativeImpl {
    public static final DistractConfig$NativeImpl INSTANCE = new DistractConfig$NativeImpl();

    public static final native void configureDistractBlockingNative(String str, String str2);

    static {
        C20050pB.loadLibrary("distract-config");
    }
}
