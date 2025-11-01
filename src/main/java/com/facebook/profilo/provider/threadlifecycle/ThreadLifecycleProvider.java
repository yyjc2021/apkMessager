package com.facebook.profilo.provider.threadlifecycle;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.provider.threadlifecycle.ThreadLifecycleProvider;
import p000X.AbstractC24870yj;
import p000X.C0DX;
import p000X.C0MU;

/* loaded from: classes.dex */
public final class ThreadLifecycleProvider extends AbstractC24870yj {
    public static final int PROVIDER_THREADS = ProvidersRegistry.A00.A02("thread_lifecycle");
    public boolean mTracing;

    public static native void nativeStartProfiling(MultiBufferLogger multiBufferLogger, String str, String str2, boolean z, boolean z2);

    public static native void nativeStopProfiling();

    @Override // p000X.AbstractC24870yj
    public synchronized void onTraceEnded(TraceContext traceContext, C0MU c0mu) {
        int i;
        int iA03 = C0DX.A03(-1756914383);
        if (this.mTracing) {
            nativeStopProfiling();
            this.mTracing = false;
            i = 2032426037;
        } else {
            i = 2040742512;
        }
        C0DX.A09(i, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void onTraceStarted(TraceContext traceContext, C0MU c0mu) {
        String strGenerateMemoryMappingFilePath;
        String strGenerateLocalSymbolsFilePath;
        int i;
        int iA03 = C0DX.A03(-432367486);
        super.onTraceStarted(traceContext, c0mu);
        if (!this.mTracing) {
            boolean z = false;
            boolean zA02 = traceContext == null ? false : traceContext.A08.A02("provider.thread_lifecycle.capture_stacks", false);
            if (traceContext != null && traceContext.A08.A02("provider.thread_lifecycle.mixed_stack", false)) {
                z = true;
            }
            if (!zA02 || traceContext == null) {
                strGenerateMemoryMappingFilePath = null;
                strGenerateLocalSymbolsFilePath = null;
                nativeStartProfiling(getLogger(), strGenerateMemoryMappingFilePath, strGenerateLocalSymbolsFilePath, zA02, z);
                this.mTracing = true;
                i = 1786176923;
            } else {
                Buffer buffer = traceContext.A09;
                if (buffer.getFilePath() != null) {
                    strGenerateMemoryMappingFilePath = buffer.generateMemoryMappingFilePath();
                    strGenerateLocalSymbolsFilePath = buffer.generateLocalSymbolsFilePath();
                }
                nativeStartProfiling(getLogger(), strGenerateMemoryMappingFilePath, strGenerateLocalSymbolsFilePath, zA02, z);
                this.mTracing = true;
                i = 1786176923;
            }
        }
        i = -575756378;
        C0DX.A09(i, iA03);
    }

    public ThreadLifecycleProvider() {
        super("profilo_thread_lifecycle", new Runnable() { // from class: X.01I
            public static final String __redex_internal_original_name = "ThreadLifecycleProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = ThreadLifecycleProvider.PROVIDER_THREADS;
                C20050pB.loadLibrary("profilo_thread_lifecycle");
            }
        });
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return PROVIDER_THREADS;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        int i = PROVIDER_THREADS;
        if (TraceEvents.isEnabled(i)) {
            return i;
        }
        return 0;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(-307049239, C0DX.A03(58540697));
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(1687708055, C0DX.A03(-601805988));
    }
}
