package com.facebook.profilo.provider.stacktrace;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.stacktrace.CPUProfiler;
import com.facebook.profilo.provider.stacktrace.StackFrameThread;
import java.util.Locale;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0MU;
import p000X.C24890yl;
import p000X.EnumC08700Gq;

/* loaded from: classes.dex */
public final class StackFrameThread extends AbstractC24870yj {
    public static final int PROVIDER_NATIVE_STACK_TRACE;
    public static final int PROVIDER_STACK_FRAME;
    public static final int PROVIDER_WALL_TIME_STACK_TRACE;
    public final Context mContext;
    public volatile boolean mEnabled;
    public Thread mProfilerThread;
    public TraceContext mSavedTraceContext;
    public int mSystemClockTimeIntervalMs;

    public static native int nativeCpuClockResolutionMicros();

    static {
        C24890yl c24890yl = ProvidersRegistry.A00;
        PROVIDER_STACK_FRAME = c24890yl.A02("stack_trace");
        PROVIDER_WALL_TIME_STACK_TRACE = c24890yl.A02("wall_time_stack_trace");
        PROVIDER_NATIVE_STACK_TRACE = c24890yl.A02("native_stack_trace");
    }

    public StackFrameThread(Context context) {
        super("profilo_stacktrace", new Runnable() { // from class: X.00p
            public static final String __redex_internal_original_name = "StackFrameThread$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = StackFrameThread.PROVIDER_WALL_TIME_STACK_TRACE;
                C20050pB.loadLibrary("profilo_stacktrace");
            }
        });
        this.mSystemClockTimeIntervalMs = -1;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null && (context instanceof Application)) {
            this.mContext = context;
        } else {
            this.mContext = applicationContext;
        }
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_NATIVE_STACK_TRACE | PROVIDER_STACK_FRAME | PROVIDER_WALL_TIME_STACK_TRACE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[PHI: r1
      0x0017: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:6:0x000f, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getTracingProviders() {
        int i;
        TraceContext traceContext = this.mSavedTraceContext;
        if (!this.mEnabled || traceContext == null) {
            return 0;
        }
        int i2 = traceContext.A02;
        int i3 = PROVIDER_WALL_TIME_STACK_TRACE;
        if ((i2 & i3) == 0) {
            i3 = PROVIDER_STACK_FRAME;
            i = (i2 & i3) != 0 ? 0 | i3 : 0;
        }
        return (i2 & PROVIDER_NATIVE_STACK_TRACE) | i;
    }

    private void logAnnotation(String str, String str2) {
        MultiBufferLogger logger = getLogger();
        logger.writeBytesEntry(0, 57, logger.writeBytesEntry(0, 56, logger.writeStandardEntry(6, 52, 0L, 0, 0, 0, 0L), str), str2);
    }

    @Override // p000X.AbstractC24870yj
    public void disable() throws InterruptedException {
        int i;
        int iA03 = C0DX.A03(-1136144109);
        if (this.mEnabled) {
            this.mSavedTraceContext = null;
            this.mEnabled = false;
            synchronized (CPUProfiler.class) {
                if (CPUProfiler.sInitialized) {
                    CPUProfiler.nativeStopProfiling();
                }
            }
            Thread thread = this.mProfilerThread;
            if (thread != null) {
                try {
                    thread.join();
                    this.mProfilerThread = null;
                } catch (InterruptedException e) {
                    RuntimeException runtimeExceptionA0U = AnonymousClass001.A0U(e);
                    C0DX.A09(-831141173, iA03);
                    throw runtimeExceptionA0U;
                }
            }
            i = -1057524221;
        } else {
            this.mProfilerThread = null;
            i = 1610381143;
        }
        C0DX.A09(i, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8 A[Catch: all -> 0x0155, TryCatch #3 {, blocks: (B:33:0x00c6, B:45:0x00dc, B:48:0x00e3, B:50:0x00e8, B:52:0x00ec, B:61:0x0108, B:63:0x010b, B:75:0x0154), top: B:84:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void enable() {
        EnumC08700Gq enumC08700GqValueOf;
        int i;
        boolean z;
        boolean z2;
        boolean zNativeStartProfiling;
        int iA03 = C0DX.A03(1018280768);
        TraceContext traceContext = this.mEnablingContext;
        int i2 = traceContext.A02;
        int i3 = PROVIDER_STACK_FRAME;
        int i4 = PROVIDER_WALL_TIME_STACK_TRACE;
        char c = ((i3 | i4) & i2) != 0 ? '\u7ff0' : (char) 0;
        if ((i2 & PROVIDER_NATIVE_STACK_TRACE) == 0 && c == 0) {
            i = 813362116;
        } else if (this.mProfilerThread != null) {
            Log.e("StackFrameThread", "Duplicate attempt to enable sampling profiler.");
            i = -769628773;
        } else {
            String strA01 = traceContext.A08.A01("provider.stack_trace.time_source", null);
            if (strA01 == null || strA01.length() == 0) {
                enumC08700GqValueOf = EnumC08700Gq.NONE;
            } else {
                try {
                    enumC08700GqValueOf = EnumC08700Gq.valueOf(strA01.toUpperCase(Locale.US));
                } catch (IllegalArgumentException e) {
                    Log.e("StackFrameThread", e.getMessage(), e);
                    enumC08700GqValueOf = EnumC08700Gq.NONE;
                }
            }
            int iA00 = traceContext.A08.A00("provider.stack_trace.cpu_sampling_rate_ms", 0);
            int iA002 = traceContext.A08.A00("provider.stack_trace.thread_detect_interval_ms", 0);
            int i5 = traceContext.A02;
            boolean zA02 = traceContext.A08.A02("provider.native_stack_trace.unwind_dex_frames", false);
            boolean zA022 = traceContext.A08.A02("provider.native_stack_trace.unwind_jit_frames", true);
            int iA003 = traceContext.A08.A00("provider.native_stack_trace.unwinder_thread_pri", 5);
            int iA004 = traceContext.A08.A00("provider.native_stack_trace.unwinder_queue_size", 256);
            boolean zA023 = traceContext.A08.A02("provider.native_stack_trace.log_partial_stacks", false);
            boolean zA024 = traceContext.A08.A02("provider.stack_trace.allow_pause_resume", false);
            synchronized (this) {
                try {
                    try {
                    } catch (Exception e2) {
                        Log.e("StackFrameThread", e2.getMessage(), e2);
                    }
                    if (CPUProfiler.init(this.mContext, getLogger(), zA02, zA022, iA003, iA004, zA023, zA024)) {
                        if (iA00 <= 0) {
                            iA00 = 23;
                        }
                        int i6 = iA002 > 0 ? iA002 : 23;
                        if ((i4 & i5) == 0) {
                            int iOrdinal = enumC08700GqValueOf.ordinal();
                            if (iOrdinal == 0) {
                                z2 = false;
                                int i7 = ((i3 | i4) & i5) != 0 ? 32752 : 0;
                                if ((i5 & PROVIDER_NATIVE_STACK_TRACE) != 0) {
                                    i7 |= 4;
                                }
                                synchronized (CPUProfiler.class) {
                                    try {
                                        zNativeStartProfiling = false;
                                        if (CPUProfiler.sInitialized && !CPUProfiler.nativeIsProfiling() && (z || z2)) {
                                            StackTraceWhitelist.nativeAddToWhitelist(Process.myPid());
                                            zNativeStartProfiling = CPUProfiler.nativeStartProfiling(i7, iA00, i6, z, z2);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (zNativeStartProfiling) {
                                    getLogger().writeStandardEntry(6, 52, 0L, 0, 8126495, 0, iA00);
                                    this.mEnabled = true;
                                    boolean z3 = this.mEnabled;
                                    if (z3) {
                                        this.mSavedTraceContext = traceContext;
                                        Thread thread = new Thread(new Runnable() { // from class: X.0Gu
                                            public static final String __redex_internal_original_name = "StackFrameThread$1";

                                            @Override // java.lang.Runnable
                                            public void run() {
                                                AbstractC13400bm.A00(0, -203567408);
                                                try {
                                                    if (CPUProfiler.sInitialized) {
                                                        CPUProfiler.nativeLoggerLoop();
                                                    }
                                                } catch (Exception e3) {
                                                    Log.e("StackFrameThread", e3.getMessage(), e3);
                                                }
                                            }
                                        }, "Prflo:Profiler");
                                        this.mProfilerThread = thread;
                                        thread.start();
                                        i = -158407692;
                                    }
                                }
                                i = 169862066;
                            } else {
                                if (iOrdinal != 1) {
                                    if (iOrdinal != 2) {
                                        z = true;
                                        z = iOrdinal == 3;
                                    }
                                    z2 = false;
                                    if (((i3 | i4) & i5) != 0) {
                                    }
                                    if ((i5 & PROVIDER_NATIVE_STACK_TRACE) != 0) {
                                    }
                                    synchronized (CPUProfiler.class) {
                                    }
                                } else {
                                    z = false;
                                }
                                z2 = true;
                                if (((i3 | i4) & i5) != 0) {
                                }
                                if ((i5 & PROVIDER_NATIVE_STACK_TRACE) != 0) {
                                }
                                synchronized (CPUProfiler.class) {
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C0DX.A09(i, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceEnded(TraceContext traceContext, C0MU c0mu) {
        int i;
        int iA03 = C0DX.A03(-80213858);
        int i2 = traceContext.A02;
        int i3 = PROVIDER_STACK_FRAME;
        int i4 = PROVIDER_WALL_TIME_STACK_TRACE;
        if ((i2 & (i3 | i4)) != 0) {
            logAnnotation("provider.stack_trace.art_compatibility", Boolean.toString(ArtCompatibility.isCompatible(this.mContext)));
            int i5 = traceContext.A02;
            int i6 = ((i3 | i4) & i5) != 0 ? 32752 : 0;
            if ((i5 & PROVIDER_NATIVE_STACK_TRACE) != 0) {
                i6 |= 4;
            }
            synchronized (CPUProfiler.class) {
                i = CPUProfiler.sAvailableTracers;
            }
            logAnnotation("provider.stack_trace.tracers", Integer.toBinaryString(i6 & i));
        }
        if ((traceContext.A02 & getSupportedProviders()) != 0) {
            logAnnotation("provider.stack_trace.cpu_timer_res_us", Integer.toString(nativeCpuClockResolutionMicros()));
        }
        C0DX.A09(1439812052, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceStarted(TraceContext traceContext, C0MU c0mu) {
        int iA03 = C0DX.A03(-51282705);
        if (CPUProfiler.sInitialized) {
            CPUProfiler.nativeResetFrameworkNamesSet();
        }
        C0DX.A09(2081947076, iA03);
    }
}
