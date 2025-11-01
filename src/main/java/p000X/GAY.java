package p000X;

import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;

/* loaded from: classes7.dex */
public final class GAY {
    public final C273418w A03 = AbstractC165607oQ.A0L();
    public final C273418w A00 = AbstractC93734aB.A0Y();
    public final C273418w A02 = C273518x.A00(67796);
    public final C273418w A01 = C273318u.A00(100546);

    public final void A00(long j, long j2) {
        MessagingStateChangePerformanceLogger.A04((MessagingStateChangePerformanceLogger) C273418w.A0D(this.A02), "delta_interrupted");
        C273418w.A0C(this.A03).markerEnd(5505144, AbstractC93744aC.A03(Long.valueOf(j), Long.valueOf(j2)), (short) 330);
        C96694fu c96694fu = (C96694fu) C273418w.A0D(this.A01);
        C1BN.A0A();
        MessagingStateChangePerformanceLogger.A06((MessagingStateChangePerformanceLogger) C273418w.A0D(c96694fu.A00), "ensure_sync_interrupted_delta_count", (j2 - j) + 1);
    }
}
