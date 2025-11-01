package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Akb */
/* loaded from: classes6.dex */
public abstract class AbstractC22375Akb {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ScheduledFuture A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final long A0C;
    public final QuickPerformanceLogger A0D;
    public final HashMap A0E;
    public final ScheduledExecutorService A0F;

    public AbstractC22375Akb(QuickPerformanceLogger quickPerformanceLogger, ScheduledExecutorService scheduledExecutorService, long j) {
        C24750yX.A0H(quickPerformanceLogger, 1, scheduledExecutorService);
        this.A0D = quickPerformanceLogger;
        this.A0F = scheduledExecutorService;
        this.A0C = j;
        this.A01 = 1;
        this.A00 = 1;
        this.A0E = AnonymousClass001.A0w();
    }

    public static final void A00(AbstractC22375Akb abstractC22375Akb, String str, Function0 function0) {
        synchronized (abstractC22375Akb) {
            if (!abstractC22375Akb.A08) {
                QuickPerformanceLogger quickPerformanceLogger = abstractC22375Akb.A0D;
                if (!quickPerformanceLogger.isMarkerOn(729355407)) {
                    quickPerformanceLogger.markerStart(729355407, false);
                    quickPerformanceLogger.markerAnnotate(729355407, "start_reason", str);
                    quickPerformanceLogger.markerAnnotate(729355407, "instrumentation_version", "4");
                    abstractC22375Akb.A06 = abstractC22375Akb.A0F.schedule(new Runnable() { // from class: X.1WH
                        public static final String __redex_internal_original_name = "RtcSignalingPerformanceLoggerBase$markerStart$1";

                        public C1WH() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.A00.A03("timeout");
                        }
                    }, abstractC22375Akb.A0C, TimeUnit.SECONDS);
                    abstractC22375Akb.A08 = true;
                }
            }
            if (abstractC22375Akb.A0D.isMarkerOn(729355407)) {
                function0.invoke();
            }
        }
    }

    public static final void A01(AbstractC22375Akb abstractC22375Akb, Function0 function0) {
        QuickPerformanceLogger quickPerformanceLogger = abstractC22375Akb.A0D;
        if (quickPerformanceLogger.isMarkerOn(729355407)) {
            synchronized (abstractC22375Akb) {
                if (quickPerformanceLogger.isMarkerOn(729355407)) {
                    function0.invoke();
                }
            }
        }
    }

    public abstract void A02();

    @NeverInline
    public final void A03(String str) {
        A01(this, new C22410AlA(str, this, 16));
    }
}
