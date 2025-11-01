package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4yK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105874yK implements InterfaceC161977hz {
    public long A00;
    public QuickPerformanceLogger A01;
    public Runnable A02;
    public ScheduledExecutorService A03;

    public void A00(String str, String str2) {
        this.A01.markerAnnotate(7209008, str, str2);
    }

    @Override // p000X.InterfaceC161977hz
    public void CqQ(C105894yM c105894yM, C7TD c7td) {
        QuickPerformanceLogger quickPerformanceLogger = this.A01;
        quickPerformanceLogger.markerStart(7209008);
        if (quickPerformanceLogger.isMarkerOn(7209008)) {
            A00("CpuSpin", c7td.toString());
            String str = c105894yM.A03;
            this.A01.markerAnnotate(7209008, "is_backgrounded", "background".equals(str));
            A00(AnonymousClass000.A00(81), str);
            this.A01.markerAnnotate(7209008, "streak_count", c7td.A04);
            this.A01.markerAnnotate(7209008, "process_triggered", c7td.A07);
            this.A01.markerAnnotate(7209008, "process_pct_cpu", (int) c7td.A01);
            String str2 = c7td.A06;
            if (str2 != null) {
                A00("thread1_name", str2);
                this.A01.markerAnnotate(7209008, "thread1_pct_cpu", (int) c7td.A03);
            }
            String str3 = c7td.A05;
            if (str3 != null) {
                A00("thread2_name", str3);
                this.A01.markerAnnotate(7209008, "thread2_pct_cpu", (int) c7td.A02);
            }
            this.A03.schedule(this.A02, this.A00, TimeUnit.MILLISECONDS);
        }
    }
}
