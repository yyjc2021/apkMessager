package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KX4 implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$5";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C4N1 A01;
    public final /* synthetic */ C96114ek A02;

    public KX4(C4N1 c4n1, C96114ek c96114ek, long j) {
        this.A02 = c96114ek;
        this.A01 = c4n1;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4N1 c4n1 = this.A01;
        int iA00 = C96114ek.A00(c4n1);
        String str = c4n1.A03;
        C96114ek c96114ek = this.A02;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c96114ek.A06.get();
        long j = this.A00;
        lightweightQuickPerformanceLogger.markerStart(25821186, iA00, "PROPS_NAME", str, j, TimeUnit.MILLISECONDS);
        C96114ek.A02(c4n1, c96114ek, "late_fetch", j);
        Iterator it = c96114ek.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44591KzB) it.next()).Cc5(c4n1);
        }
    }
}
