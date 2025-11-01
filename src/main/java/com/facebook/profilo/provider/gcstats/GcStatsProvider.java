package com.facebook.profilo.provider.gcstats;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.gcstats.GcStatsProvider;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18960nH;

/* loaded from: classes.dex */
public class GcStatsProvider extends AbstractC24870yj {
    public static final int PROVIDER_GC_STATS = ProvidersRegistry.A00.A02("gc_stats");

    public static native void nativeAddDummySystemWeakHolder();

    public static native boolean nativeInitializeProfiling(boolean z);

    public static native int nativeStartProfiling(MultiBufferLogger multiBufferLogger, boolean z, boolean z2, boolean z3, boolean z4, boolean z5);

    public static native void nativeStopProfiling();

    @Override // p000X.AbstractC24870yj
    public synchronized int getTracingProviders() {
        int i;
        i = PROVIDER_GC_STATS;
        if (!TraceEvents.isEnabled(i)) {
            i = 0;
        }
        return i;
    }

    public GcStatsProvider() {
        super("profilo_gcstats", new Runnable() { // from class: X.01K
            public static final String __redex_internal_original_name = "GcStatsProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = GcStatsProvider.PROVIDER_GC_STATS;
                C20050pB.loadLibrary("profilo_gcstats");
            }
        });
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_GC_STATS;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(-1765197055);
        nativeStopProfiling();
        C0DX.A09(349173398, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[PHI: r6
      0x0026: PHI (r6v8 boolean) = (r6v0 boolean), (r6v9 boolean) binds: [B:7:0x0019, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[PHI: r6 r7
      0x0029: PHI (r6v1 boolean) = (r6v8 boolean), (r6v9 boolean) binds: [B:11:0x0027, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0029: PHI (r7v0 boolean) = (r7v7 boolean), (r7v8 boolean) binds: [B:11:0x0027, B:9:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[PHI: r6 r7
      0x0034: PHI (r6v7 boolean) = (r6v1 boolean), (r6v8 boolean) binds: [B:13:0x0032, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r7v6 boolean) = (r7v0 boolean), (r7v7 boolean) binds: [B:13:0x0032, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[PHI: r6 r7 r8
      0x0037: PHI (r6v6 boolean) = (r6v1 boolean), (r6v7 boolean) binds: [B:13:0x0032, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r7v5 boolean) = (r7v0 boolean), (r7v6 boolean) binds: [B:13:0x0032, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r8v5 boolean) = (r8v0 boolean), (r8v6 boolean) binds: [B:13:0x0032, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042 A[PHI: r6 r7 r8
      0x0042: PHI (r6v2 boolean) = (r6v6 boolean), (r6v7 boolean) binds: [B:17:0x0040, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0042: PHI (r7v1 boolean) = (r7v5 boolean), (r7v6 boolean) binds: [B:17:0x0040, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0042: PHI (r8v1 boolean) = (r8v5 boolean), (r8v6 boolean) binds: [B:17:0x0040, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[PHI: r6 r7 r8 r9
      0x0045: PHI (r6v5 boolean) = (r6v2 boolean), (r6v6 boolean) binds: [B:19:0x0043, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r7v4 boolean) = (r7v1 boolean), (r7v5 boolean) binds: [B:19:0x0043, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r8v4 boolean) = (r8v1 boolean), (r8v5 boolean) binds: [B:19:0x0043, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r9v3 boolean) = (r9v0 boolean), (r9v4 boolean) binds: [B:19:0x0043, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050 A[PHI: r6 r7 r8 r9
      0x0050: PHI (r6v4 boolean) = (r6v2 boolean), (r6v5 boolean) binds: [B:19:0x0043, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0050: PHI (r7v3 boolean) = (r7v1 boolean), (r7v4 boolean) binds: [B:19:0x0043, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0050: PHI (r8v3 boolean) = (r8v1 boolean), (r8v4 boolean) binds: [B:19:0x0043, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0050: PHI (r9v2 boolean) = (r9v0 boolean), (r9v3 boolean) binds: [B:19:0x0043, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b A[PHI: r6
      0x001b: PHI (r6v9 boolean) = (r6v0 boolean), (r6v10 boolean) binds: [B:7:0x0019, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void enable() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int iA03 = C0DX.A03(1650720379);
        TraceContext traceContext = this.mEnablingContext;
        if (traceContext != null) {
            z = true;
            if (!traceContext.A08.A02("provider.gc_stats.suspend_threads_to_install", false)) {
                z = false;
                if (traceContext != null) {
                    z2 = true;
                    if (!traceContext.A08.A02("provider.gc_stats.log_sweep_system_weaks_details", false)) {
                        z2 = false;
                        if (traceContext != null) {
                            z3 = true;
                            if (!traceContext.A08.A02("provider.gc_stats.add_dummy_system_weak_holder", false)) {
                                z3 = false;
                                if (traceContext != null) {
                                    z4 = true;
                                    if (!traceContext.A08.A02("provider.gc_stats.use_long_suspend", false)) {
                                        z4 = false;
                                        if (traceContext != null) {
                                            z5 = traceContext.A08.A02("provider.gc_stats.log_interpreter_cache_opcodes", false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!z || nativeInitializeProfiling(true)) {
            if (z3) {
                new Thread() { // from class: X.0zJ
                    public static final String __redex_internal_original_name = "GcStatsProvider$1";

                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        GcStatsProvider.nativeAddDummySystemWeakHolder();
                    }
                }.start();
            }
            int iNativeStartProfiling = nativeStartProfiling(getLogger(), z, z2, z3, z4, z5);
            if (iNativeStartProfiling != 0) {
                C18960nH.A0O("GcStatsProvider", "Failed to start GC stats tracing: %d", AnonymousClass001.A1Z(iNativeStartProfiling));
            }
            i = -1377530007;
        } else {
            C18960nH.A0F("GcStatsProvider", "Failed to initialize GC stats tracing");
            i = -1873011227;
        }
        C0DX.A09(i, iA03);
    }
}
