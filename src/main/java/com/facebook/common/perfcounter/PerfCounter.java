package com.facebook.common.perfcounter;

import com.facebook.endtoend.EndToEnd;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class PerfCounter {
    public static volatile int available = -1;
    public static int callerCount;
    public static volatile boolean libLoaded;
    public static final PerfCounter INSTANCE = new PerfCounter();
    public static final Object locK = AnonymousClass001.A0S();

    public static final native boolean nativeBegin();

    public static final native void nativeEnd();

    public static final native void nativeReport(Object obj);

    public static final void end() {
        synchronized (locK) {
            int i = callerCount;
            if (i != 0) {
                if (i == 1) {
                    nativeEnd();
                }
                callerCount--;
            }
        }
    }

    public static final boolean isEnabled() {
        if (available == -1) {
            available = (AnonymousClass001.A1V("/proc/sys/kernel/perf_event_paranoid") && (EndToEnd.A04() || AnonymousClass001.A1V("/data/local/tmp/ctscan_perfcounter_collect"))) ? 1 : 0;
        }
        return available == 1;
    }
}
