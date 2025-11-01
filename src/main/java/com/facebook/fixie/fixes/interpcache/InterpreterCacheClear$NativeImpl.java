package com.facebook.fixie.fixes.interpcache;

import p000X.C20050pB;

/* loaded from: classes5.dex */
public final class InterpreterCacheClear$NativeImpl {
    public static final InterpreterCacheClear$NativeImpl INSTANCE = new InterpreterCacheClear$NativeImpl();

    static {
        C20050pB.loadLibrary("interpcache");
    }

    public static final native void nativeInstall(boolean z, boolean z2);
}
