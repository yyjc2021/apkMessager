package com.facebook.jsi.module;

import java.io.Closeable;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public abstract class JsiInstrumentation implements Closeable {
    static {
        C20050pB.loadLibrary("jsimodulejni");
    }

    public static native void collectGarbage(long j);

    public static native void createSnapshotToFile(long j, String str);

    public static native void dumpProfilerSymbolsToFile(long j, String str);

    public static native String flushAndDisableBridgeTrafficTrace(long j);

    public static native String getDescription(long j);

    public static native void getHeapInfo(long j, boolean z, JsiHeapInfo jsiHeapInfo);

    public static native void writeBasicBlockProfileTrace(long j, String str);
}
