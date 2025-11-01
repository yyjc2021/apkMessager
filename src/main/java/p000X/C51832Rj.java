package p000X;

import android.view.MotionEvent;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2Rj */
/* loaded from: classes2.dex */
public final class C51832Rj {
    public MotionEvent A00;
    public C51842Rk A01;
    public final C51842Rk A02;
    public final C51842Rk A03;
    public final C0M4 A05 = new C271818c(16494);
    public final C0M4 A04 = new C271818c(65725);

    public C51832Rj() {
        C51842Rk c51842Rk = new C51842Rk();
        this.A03 = c51842Rk;
        C51842Rk c51842Rk2 = new C51842Rk();
        this.A02 = c51842Rk2;
        c51842Rk.A04 = c51842Rk2;
        c51842Rk2.A00 = 0;
    }

    public void A00(MotionEvent motionEvent) {
        try {
            if (this.A00 == motionEvent) {
                C51842Rk c51842Rk = this.A03;
                if (c51842Rk.A00 == 0) {
                    C1BN.A0B();
                    long j = c51842Rk.A03;
                    C0M4 c0m4 = this.A04;
                    long j2 = j - ((C1GO) c0m4.get()).A0Y;
                    long j3 = c51842Rk.A03 - ((C1GO) c0m4.get()).A0b;
                    long j4 = c51842Rk.A03 - c51842Rk.A01;
                    C0M4 c0m42 = this.A05;
                    QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m42);
                    long j5 = c51842Rk.A02 - j4;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    quickPerformanceLoggerA0W.markerStart(196636, 0, j5, timeUnit);
                    C18N.A0V(c0m42).markerAnnotate(196636, 0, "app_uptime_ms", String.valueOf(j2));
                    C18N.A0V(c0m42).markerAnnotate(196636, 0, "activity_uptime_ms", String.valueOf(j3));
                    C18N.A0W(c0m42).markerEnd(196636, 0, (short) 2, c51842Rk.A02, timeUnit);
                }
            }
        } finally {
            this.A00 = null;
        }
    }
}
