package p000X;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.perfevents.PerfEventsSession;

/* renamed from: X.00u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C054400u extends AbstractC24870yj {
    public static final int A02 = ProvidersRegistry.A00.A02("faults");
    public PerfEventsSession A00;
    public boolean A01;

    public C054400u() {
        super("profilo_perfevents", new Runnable() { // from class: X.00v
            public static final String __redex_internal_original_name = "PerfEventsProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = C054400u.A02;
                C20050pB.loadLibrary("profilo_perfevents");
            }
        });
        this.A00 = null;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return A02;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        TraceContext traceContext;
        if (!this.A01 || (traceContext = this.mEnablingContext) == null) {
            return 0;
        }
        return traceContext.A02 & A02;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(2042172352);
        this.A01 = false;
        PerfEventsSession perfEventsSession = this.A00;
        if (perfEventsSession != null) {
            perfEventsSession.stop();
            synchronized (perfEventsSession) {
                long j = perfEventsSession.mNativeHandle;
                if (j != 0) {
                    PerfEventsSession.nativeDetach(j);
                    perfEventsSession.mNativeHandle = 0L;
                }
            }
        }
        this.A00 = null;
        C0DX.A09(524046475, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        boolean z;
        int iA03 = C0DX.A03(-1337747942);
        PerfEventsSession perfEventsSession = this.A00;
        if (perfEventsSession == null) {
            perfEventsSession = new PerfEventsSession();
            this.A00 = perfEventsSession;
        }
        int i = this.mEnablingContext.A02;
        MultiBufferLogger logger = getLogger();
        synchronized (perfEventsSession) {
            long jNativeAttach = perfEventsSession.mNativeHandle;
            if (jNativeAttach != 0) {
                throw AnonymousClass001.A0P("Already attached");
            }
            if ((i & A02) != 0) {
                jNativeAttach = PerfEventsSession.nativeAttach(true, 1, 3, 0.5f, logger);
                perfEventsSession.mNativeHandle = jNativeAttach;
            }
            z = jNativeAttach != 0;
        }
        if (z) {
            this.A01 = true;
            synchronized (perfEventsSession) {
                if (perfEventsSession.mThread != null) {
                    throw AnonymousClass001.A0P("Thread is already running");
                }
                Thread thread = new Thread(perfEventsSession.mSessionRunnable, "Prflo:PerfEvt");
                thread.start();
                perfEventsSession.mThread = thread;
            }
        }
        C0DX.A09(-1251311378, iA03);
    }
}
