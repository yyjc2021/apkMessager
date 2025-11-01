package com.facebook.vmasaver;

import android.os.Build;
import android.os.Process;
import com.facebook.endtoend.EndToEnd;
import p000X.C19510oB;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class VmaSaver {
    public static long sArtRegionSizeInMB;
    public static volatile boolean sArtRegionSizerInited;
    public static volatile boolean sGcSemiSpaceFreed;
    public static volatile boolean sWebviewReservedFreed;

    static {
        C20050pB.loadLibrary("vmasaver");
    }

    public static void freeCompactingGcSemiSpace(long j) {
        if (sGcSemiSpaceFreed) {
            return;
        }
        synchronized (VmaSaver.class) {
            if (!sGcSemiSpaceFreed && Runtime.getRuntime().maxMemory() / 1048576 >= 512) {
                sGcSemiSpaceFreed = true;
            }
        }
    }

    public static void freeWebviewReservedMemory() {
        if (sWebviewReservedFreed) {
            return;
        }
        synchronized (VmaSaver.class) {
            if (!sWebviewReservedFreed) {
                sWebviewReservedFreed = true;
                if (nativeFreeWebviewReservedAddr(Build.VERSION.SDK_INT) == 1) {
                    C19510oB.A07("vma_webview_reserved_freed");
                }
            }
        }
    }

    public static native int nativeFreeGcSemiSpaceHeap(int i, long j);

    public static native int nativeFreeWebviewReservedAddr(int i);

    public static native long nativeGetArtRegionSpaceSize(int i);

    public static native int nativeInitArtRegionSpace(int i);

    public static native boolean nativeJemallocPurgeHeap(int i);

    public static native boolean nativeJemallocSetRetain(int i, boolean z);

    public static native int nativeLimitJemallocRetainSpace(int i, int i2);

    public static native int nativeShrinkArtRegionSpace(int i, long j);

    public static void shrinkArtRegionSpace(int i, int i2) {
        if (EndToEnd.A05() || EndToEnd.isRunningEndToEndTest()) {
            return;
        }
        synchronized (VmaSaver.class) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 <= 30 && !Process.is64Bit()) {
                if (!sArtRegionSizerInited) {
                    nativeInitArtRegionSpace(i3);
                    sArtRegionSizerInited = true;
                }
                if (sArtRegionSizerInited) {
                    long jNativeGetArtRegionSpaceSize = nativeGetArtRegionSpaceSize(i3) / 1048576;
                    sArtRegionSizeInMB = jNativeGetArtRegionSpaceSize;
                    long j = jNativeGetArtRegionSpaceSize - i;
                    if (j > 0 && j >= 512) {
                        nativeShrinkArtRegionSpace(i3, j);
                    }
                }
            }
        }
    }
}
