package com.facebook.profilo.provider.systemcounters;

import android.os.Debug;
import android.os.Process;
import com.facebook.jni.HybridData;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.systemcounters.SystemCounterThread;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import p000X.AbstractC08780Gy;
import p000X.AbstractC24870yj;
import p000X.C00r;
import p000X.C08750Gv;
import p000X.C08760Gw;
import p000X.C0DX;
import p000X.C24890yl;

/* loaded from: classes.dex */
public final class SystemCounterThread extends AbstractC24870yj {
    public static final int PROVIDER_HIGH_FREQ_THREAD_COUNTERS;
    public static final int PROVIDER_SYSTEM_COUNTERS;
    public boolean mAllThreadsMode;
    public final C00r mCounterCollector;
    public boolean mEnabled;
    public volatile boolean mHighFrequencyMode;
    public HybridData mHybridData;
    public boolean mLogAllocationStats;
    public C08750Gv mSystemCounterLogger;
    public C08760Gw mSystemCounterTrigger;

    private native HybridData initHybrid(MultiBufferLogger multiBufferLogger);

    public static native void nativeAddToWhitelist(int i);

    public static native void nativeRemoveFromWhitelist(int i);

    @Override // p000X.AbstractC24870yj
    public synchronized void disable() {
        C08750Gv c08750Gv;
        int iA03 = C0DX.A03(493192633);
        if (this.mEnabled && this.mSystemCounterTrigger != null) {
            if (this.mLogAllocationStats && (c08750Gv = this.mSystemCounterLogger) != null) {
                c08750Gv.A02();
            }
            if (this.mAllThreadsMode) {
                logCounters();
                logExpensiveCounters();
            }
            if (this.mHighFrequencyMode) {
                logHighFrequencyThreadCounters();
                logTraceAnnotations();
            }
        }
        C08760Gw c08760Gw = this.mSystemCounterTrigger;
        if (c08760Gw != null) {
            synchronized (c08760Gw.A03) {
                c08760Gw.A00 = false;
                c08760Gw.A02.quit();
            }
            this.mSystemCounterTrigger = null;
        } else {
            stopNativeThreadScheduler(this.mAllThreadsMode);
        }
        this.mEnabled = false;
        this.mAllThreadsMode = false;
        this.mHighFrequencyMode = false;
        nativeSetHighFrequencyMode(false);
        HybridData hybridData = this.mHybridData;
        if (hybridData != null) {
            hybridData.resetNative();
            this.mHybridData = null;
        }
        if (this.mLogAllocationStats) {
            Debug.stopAllocCounting();
        }
        C0DX.A09(1054018765, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void enable() {
        int iA00;
        int iA002;
        int iA03 = C0DX.A03(-158531286);
        TraceContext traceContext = this.mEnablingContext;
        if (traceContext != null) {
            boolean z = traceContext.A08.A02("provider.system_counters.log_allocation_stats", true);
            this.mLogAllocationStats = z;
            if (z && this.mSystemCounterLogger == null) {
                this.mSystemCounterLogger = new C08750Gv(getLogger());
            }
            this.mHybridData = initHybrid(getLogger());
            this.mEnabled = true;
            if (traceContext == null || !traceContext.A08.A02("provider.system_counters.use_native_thread_scheduler", false)) {
                this.mSystemCounterTrigger = new C08760Gw(this);
            } else {
                this.mSystemCounterTrigger = null;
                initNativeThreadScheduler();
            }
            int iA003 = -1;
            if (TraceEvents.isEnabled(PROVIDER_SYSTEM_COUNTERS)) {
                this.mHighFrequencyMode = false;
                nativeSetHighFrequencyMode(false);
                this.mAllThreadsMode = true;
                if (this.mLogAllocationStats) {
                    Debug.startAllocCounting();
                    C08750Gv c08750Gv = this.mSystemCounterLogger;
                    if (c08750Gv != null) {
                        c08750Gv.A00 = 0L;
                        c08750Gv.A01 = 0L;
                        c08750Gv.A04 = 0L;
                        c08750Gv.A05 = 0L;
                        c08750Gv.A02 = 0L;
                        c08750Gv.A03 = 0L;
                        c08750Gv.A06 = 0L;
                        c08750Gv.A07 = 0L;
                        c08750Gv.A08 = 0L;
                        c08750Gv.A09 = 0L;
                    }
                }
                iA00 = traceContext != null ? traceContext.A08.A00("provider.system_counters.sampling_rate_ms", 50) : 50;
                iA002 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                if (traceContext != null) {
                    iA002 = traceContext.A08.A00("provider.system_counters.expensive_sampling_rate_ms", SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                }
                C08760Gw c08760Gw = this.mSystemCounterTrigger;
                if (c08760Gw != null) {
                    c08760Gw.A01.obtainMessage(1, iA00, 0).sendToTarget();
                    this.mSystemCounterTrigger.A01.obtainMessage(3, iA002, 0).sendToTarget();
                }
            } else {
                iA00 = -1;
                iA002 = -1;
            }
            if (TraceEvents.isEnabled(PROVIDER_HIGH_FREQ_THREAD_COUNTERS)) {
                AbstractC08780Gy.A00(Process.myPid());
                this.mHighFrequencyMode = true;
                nativeSetHighFrequencyMode(true);
                iA003 = traceContext != null ? traceContext.A08.A00("provider.high_freq_main_thread_counters.sampling_rate_ms", 7) : 7;
                C08760Gw c08760Gw2 = this.mSystemCounterTrigger;
                if (c08760Gw2 != null) {
                    c08760Gw2.A01.obtainMessage(2, iA00, 0).sendToTarget();
                }
            }
            if (this.mSystemCounterTrigger == null) {
                triggerSystemCounterCollection(iA00, iA002, iA003);
            }
            C0DX.A09(-1242989419, iA03);
        }
    }

    public native void initNativeThreadScheduler();

    public native void logCounters();

    public native void logExpensiveCounters();

    public native void logHighFrequencyThreadCounters();

    public native void logTraceAnnotations();

    public native void nativeSetHighFrequencyMode(boolean z);

    public native void stopNativeThreadScheduler(boolean z);

    public native void triggerSystemCounterCollection(int i, int i2, int i3);

    static {
        C24890yl c24890yl = ProvidersRegistry.A00;
        PROVIDER_SYSTEM_COUNTERS = c24890yl.A02("system_counters");
        PROVIDER_HIGH_FREQ_THREAD_COUNTERS = c24890yl.A02("high_freq_main_thread_counters");
    }

    public SystemCounterThread(C00r c00r) {
        super("profilo_systemcounters", new Runnable() { // from class: X.00t
            public static final String __redex_internal_original_name = "SystemCounterThread$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = SystemCounterThread.PROVIDER_SYSTEM_COUNTERS;
                C20050pB.loadLibrary("profilo_systemcounters");
            }
        });
        this.mCounterCollector = c00r;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_SYSTEM_COUNTERS | PROVIDER_HIGH_FREQ_THREAD_COUNTERS;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        if (!this.mEnabled) {
            return 0;
        }
        int i = this.mAllThreadsMode ? 0 | PROVIDER_SYSTEM_COUNTERS : 0;
        return this.mHighFrequencyMode ? i | PROVIDER_HIGH_FREQ_THREAD_COUNTERS : i;
    }

    public SystemCounterThread() {
        this(null);
    }
}
