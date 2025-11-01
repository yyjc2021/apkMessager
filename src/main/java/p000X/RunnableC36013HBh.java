package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.HBh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36013HBh implements Runnable {
    public static final String __redex_internal_original_name = "ThreadOpenUserQueryLogger$scheduleTimeoutRunnable$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ GIQ A01;

    public RunnableC36013HBh(GIQ giq, int i) {
        this.A01 = giq;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GIQ giq = this.A01;
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(giq.A01);
        int i = this.A00;
        quickPerformanceLoggerA0C.markerEnd(5512986, i, (short) 113);
        giq.A02.remove(Integer.valueOf(i));
    }
}
