package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class JYA {
    public int A00;
    public int A01;
    public InterfaceC140006gt A02;
    public InterfaceC17960lN A03;
    public QuickPerformanceLogger A04;
    public Map A05;

    public static final void A00(JYA jya, String str) {
        InterfaceC140006gt interfaceC140006gt = jya.A02;
        if (interfaceC140006gt != null) {
            interfaceC140006gt.markerPoint(AbstractC10760Rg.A0Z("pagination_", str));
        }
    }

    public final void A01(int i, int i2, long j, String str) {
        this.A04.markerAnnotate(i, i2, "end_reason", str);
        A00(this, "cancel");
        this.A04.markerEnd(i, i2, (short) 4, j, TimeUnit.MILLISECONDS);
    }

    public final void A02(int i, int i2, long j, String str) {
        QuickPerformanceLogger quickPerformanceLogger = this.A04;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        quickPerformanceLogger.markerPoint(i, i2, "fetch_request_end", j, timeUnit);
        quickPerformanceLogger.markerAnnotate(i, i2, "end_reason", str);
        this.A04.markerEnd(i, i2, (short) 3, j, timeUnit);
        A00(this, "marker_fail");
    }
}
