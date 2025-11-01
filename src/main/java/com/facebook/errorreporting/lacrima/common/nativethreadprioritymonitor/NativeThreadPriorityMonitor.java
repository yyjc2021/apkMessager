package com.facebook.errorreporting.lacrima.common.nativethreadprioritymonitor;

import p000X.C20050pB;

/* loaded from: classes.dex */
public final class NativeThreadPriorityMonitor {
    public static final NativeThreadPriorityMonitor INSTANCE = new NativeThreadPriorityMonitor();

    public static final native void registerMonitor();

    static {
        C20050pB.loadLibrary("native_threadprioritymonitor");
    }
}
