package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KY3 implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$15";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C4N1 A01;
    public final /* synthetic */ C96114ek A02;
    public final /* synthetic */ String A03 = "onDataRetrieved";

    public KY3(C4N1 c4n1, C96114ek c96114ek, long j) {
        this.A02 = c96114ek;
        this.A01 = c4n1;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((LightweightQuickPerformanceLogger) this.A02.A06.get()).markerPoint(25821186, C96114ek.A00(this.A01), "onDataRetrieved", this.A00, TimeUnit.MILLISECONDS);
    }
}
