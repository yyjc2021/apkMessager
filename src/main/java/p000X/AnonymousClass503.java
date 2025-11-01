package p000X;

import android.os.Debug;

/* renamed from: X.503, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass503 implements InterfaceC161997i1 {
    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        AnonymousClass502 anonymousClass502 = new AnonymousClass502();
        try {
            anonymousClass502.A07 = Debug.getRuntimeStat("art.gc.gc-count-rate-histogram");
            anonymousClass502.A06 = Debug.getRuntimeStat("art.gc.blocking-gc-count-rate-histogram");
            String runtimeStat = Debug.getRuntimeStat("art.gc.bytes-allocated");
            if (runtimeStat != null) {
                anonymousClass502.A04 = Long.valueOf(Long.parseLong(runtimeStat));
            }
            String runtimeStat2 = Debug.getRuntimeStat("art.gc.bytes-freed");
            if (runtimeStat2 != null) {
                anonymousClass502.A05 = Long.valueOf(Long.parseLong(runtimeStat2));
            }
            String runtimeStat3 = Debug.getRuntimeStat("art.gc.gc-count");
            if (runtimeStat3 != null) {
                anonymousClass502.A02 = Long.valueOf(Long.parseLong(runtimeStat3));
            }
            String runtimeStat4 = Debug.getRuntimeStat("art.gc.gc-time");
            if (runtimeStat4 != null) {
                anonymousClass502.A03 = Long.valueOf(Long.parseLong(runtimeStat4));
            }
            String runtimeStat5 = Debug.getRuntimeStat("art.gc.blocking-gc-count");
            if (runtimeStat5 != null) {
                anonymousClass502.A00 = Long.valueOf(Long.parseLong(runtimeStat5));
            }
            String runtimeStat6 = Debug.getRuntimeStat("art.gc.blocking-gc-time");
            if (runtimeStat6 != null) {
                anonymousClass502.A01 = Long.valueOf(Long.parseLong(runtimeStat6));
            }
            return anonymousClass502;
        } catch (NumberFormatException e) {
            C18960nH.A0J("GCStatsMetricsCollector", e.getMessage(), e);
            return anonymousClass502;
        }
    }
}
