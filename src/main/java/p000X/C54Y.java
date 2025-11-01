package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.54Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54Y {
    public final QuickPerformanceLogger A00;

    public C54Y(QuickPerformanceLogger quickPerformanceLogger) {
        this.A00 = quickPerformanceLogger;
    }

    public C5M5 A00(int i, int i2) {
        return new C5M5(this.A00.withMarker(i, i2));
    }

    public void A01(int i, int i2, String str, long j, TimeUnit timeUnit) {
        C24750yX.A0G(str, 2);
        this.A00.markerPoint(i, i2, str, j, timeUnit);
    }

    public void A02(int i, int i2, short s, long j, TimeUnit timeUnit) {
        this.A00.markerEnd(i, i2, s, j, timeUnit);
    }
}
