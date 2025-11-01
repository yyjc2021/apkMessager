package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4pY */
/* loaded from: classes4.dex */
public final class C102004pY {
    public long A00;
    public ScheduledFuture A01;
    public final C273418w A04 = C273518x.A00(16494);
    public final C273418w A02 = C273518x.A00(65750);
    public final C273418w A05 = C273518x.A00(16431);
    public final C273418w A03 = C273518x.A00(65824);

    public final void A00() {
        C273418w.A0C(this.A04).markerEnd(5505132, 0, (short) 330, C273418w.A01(this.A02), TimeUnit.MILLISECONDS);
    }

    public final void A01(int i) {
        this.A00 = ((C0Js) this.A02.A00.get()).now();
        C0M4 c0m4 = this.A04.A00;
        ((QuickPerformanceLogger) c0m4.get()).markerStart(5505132, 0, this.A00, TimeUnit.MILLISECONDS);
        ((QuickPerformanceLogger) c0m4.get()).markerTag(5505132, ((FbNetworkManager) this.A03.A00.get()).A0R() ? "INTERNET" : "NO_INTERNET");
        ((QuickPerformanceLogger) c0m4.get()).markerTag(5505132, AbstractC102034pb.A00((short) (i & 65535)));
        ScheduledFuture scheduledFuture = this.A01;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.A01 = ((ScheduledExecutorService) this.A05.A00.get()).schedule(new Runnable() { // from class: X.4pe
            public static final String __redex_internal_original_name = "InboxDisplayPerformanceLogger$schedulePossibleEndOfThreadListMarker$1";

            @Override // java.lang.Runnable
            public final void run() {
                C102004pY c102004pY = this.A00;
                ((QuickPerformanceLogger) c102004pY.A04.A00.get()).markerEnd(5505132, 0, (short) 1, c102004pY.A00, TimeUnit.MILLISECONDS);
            }
        }, 5L, TimeUnit.SECONDS);
    }
}
