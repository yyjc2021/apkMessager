package com.facebook.systrace;

import android.util.Log;
import com.facebook.common.util.TriState;
import java.io.FileOutputStream;
import java.io.IOException;
import p000X.AbstractC12590aM;
import p000X.AbstractC20550q5;
import p000X.AbstractC23620vY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C17950lL;
import p000X.C20150pL;
import p000X.C20680qL;
import p000X.InterfaceC22430tL;

/* loaded from: classes.dex */
public class TraceDirect {
    public static volatile int sPrevSoLoaderSourcesVersion = -1;
    public static final boolean sForceJavaImpl = "true".equals(AbstractC12590aM.A02("debug.fbsystrace.force_java"));
    public static final boolean sTraceLoad = "true".equals(AbstractC12590aM.A02("debug.fbsystrace.trace_load"));
    public static volatile TriState sNativeAvailable = TriState.UNSET;

    public static native void nativeAsyncTraceBegin(String str, int i, long j);

    public static native void nativeAsyncTraceCancel(String str, int i);

    public static native void nativeAsyncTraceEnd(String str, int i, long j);

    public static native void nativeAsyncTraceRename(String str, String str2, int i);

    public static native void nativeAsyncTraceStageBegin(String str, int i, long j, String str2);

    public static native void nativeBeginSection(String str);

    public static native void nativeBeginSectionWithArgs(String str, String[] strArr, int i);

    public static native void nativeEndAsyncFlow(String str, int i);

    public static native void nativeEndSection();

    public static native void nativeEndSectionWithArgs(String[] strArr, int i);

    public static native void nativeSetDefaultTags(long j);

    public static native void nativeSetEnabledTags(long j);

    public static native void nativeStartAsyncFlow(String str, int i);

    public static native void nativeStepAsyncFlow(String str, int i);

    public static native void nativeTraceCounter(String str, int i);

    public static native void nativeTraceInstant(String str, String str2, char c);

    public static native void nativeTraceMetadata(String str, String str2, int i);

    public static boolean checkNative() {
        int iBEf;
        InterfaceC22430tL interfaceC22430tL;
        if (sNativeAvailable == TriState.UNSET) {
            if (sForceJavaImpl) {
                sNativeAvailable = TriState.NO;
            } else {
                if (C17950lL.A01()) {
                    synchronized (C17950lL.class) {
                        interfaceC22430tL = C17950lL.A00;
                        if (interfaceC22430tL == null) {
                            throw AnonymousClass001.A0P("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
                        }
                    }
                    iBEf = interfaceC22430tL.BEf();
                } else {
                    iBEf = -1;
                }
                if (iBEf != sPrevSoLoaderSourcesVersion) {
                    sPrevSoLoaderSourcesVersion = iBEf;
                    try {
                        C17950lL.loadLibrary("fbsystrace");
                        C20150pL c20150pL = AbstractC23620vY.A00;
                        nativeSetEnabledTags(AbstractC12590aM.A00("debug.fbsystrace.tags", 0L));
                        nativeBeginSection("fbsystrace.so loaded");
                        nativeEndSection();
                        sNativeAvailable = TriState.YES;
                    } catch (UnsatisfiedLinkError unused) {
                        sNativeAvailable = TriState.NO;
                        Log.w("TraceDirect", "fbsystrace.so could not be loaded - switching to Java implementation.");
                    }
                }
            }
        }
        return sNativeAvailable == TriState.YES;
    }

    public static void asyncTraceBegin(String str, int i, long j) throws IOException {
        if (checkNative()) {
            nativeAsyncTraceBegin(str, i, j);
            return;
        }
        FileOutputStream fileOutputStream = AbstractC20550q5.A00;
        C20680qL c20680qLA00 = C20680qL.A00(str, 'S');
        c20680qLA00.A02("<0>");
        AnonymousClass002.A0E(c20680qLA00, (j > 0L ? 1 : (j == 0L ? 0 : -1)), j);
        c20680qLA00.A01(i);
        AnonymousClass001.A1A(c20680qLA00);
    }
}
