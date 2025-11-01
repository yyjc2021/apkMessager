package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;

/* renamed from: X.RUw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54966RUw implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedPrefetchManager$prefetchDashVod$delayedCallback$1";
    public final /* synthetic */ VpsEventCallback A00;
    public final /* synthetic */ C139376fn A01;
    public final /* synthetic */ C116475dj A02;
    public final /* synthetic */ C9HY A03;

    public RunnableC54966RUw(VpsEventCallback vpsEventCallback, C139376fn c139376fn, C116475dj c116475dj, C9HY c9hy) {
        this.A02 = c116475dj;
        this.A01 = c139376fn;
        this.A03 = c9hy;
        this.A00 = vpsEventCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C116475dj c116475dj = this.A02;
        C115445br c115445br = c116475dj.A0C.gen;
        boolean z = c115445br.enable_prefetch_graphql_retry;
        C139376fn c139376fn = this.A01;
        C9HY c9hy = this.A03;
        VpsEventCallback vpsEventCallback = this.A00;
        boolean z2 = c115445br.rethrow_exception_from_delayed_task;
        if (z) {
            C116475dj.A08(vpsEventCallback, c139376fn, c116475dj, c9hy, z2);
        } else {
            C116475dj.A09(vpsEventCallback, c139376fn, c116475dj, c9hy, z2);
        }
    }
}
