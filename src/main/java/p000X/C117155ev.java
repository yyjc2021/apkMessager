package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5ev */
/* loaded from: classes4.dex */
public final class C117155ev {
    public int A00;
    public int A01;
    public long A02;
    public Handler A03;
    public C7ZL A04;
    public QuickPerformanceLogger A05;
    public Set A06;
    public boolean A07;

    public synchronized void A00() {
        final int i = this.A01;
        final int i2 = this.A00;
        QuickPerformanceLogger quickPerformanceLogger = this.A05;
        quickPerformanceLogger.markerAnnotate(i, i2, "surface_state_on_end", 0L);
        quickPerformanceLogger.markerPoint(i, i2, "surface_exit", null, -1L, TimeUnit.NANOSECONDS, 1);
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            ((InterfaceC164197lk) it.next()).ASo(this.A00);
        }
        if (this.A07) {
            C02M.A05("NavigationTrackerWithMemoryInfo.markerEnd$Sysmtem.gc()", -279889703);
            System.gc();
            C02M.A00(-1537827181);
        }
        this.A03.postDelayed(new Runnable() { // from class: X.5i6
            public static final String __redex_internal_original_name = "NavigationTrackerWithMemoryInfo$2";

            @Override // java.lang.Runnable
            public void run() {
                C117155ev c117155ev = this.A02;
                QuickPerformanceLogger quickPerformanceLogger2 = c117155ev.A05;
                int i3 = i;
                int i4 = i2;
                quickPerformanceLogger2.markerAnnotate(i3, i4, "surface_state_after_end", 0L);
                quickPerformanceLogger2.markerPoint(i3, i4, "timeout_after_exit");
                if (0 == c117155ev.A02) {
                    C02M.A05("NavigationTrackerWithMemoryInfo.markerEnd$Sysmtem.gc()", 1498993614);
                    System.gc();
                    C02M.A00(-1959191717);
                }
                Iterator it2 = c117155ev.A06.iterator();
                while (it2.hasNext()) {
                    for (Map.Entry entry : ((InterfaceC164197lk) it2.next()).AGm(i4).entrySet()) {
                        quickPerformanceLogger2.markerAnnotate(i3, i4, (String) entry.getKey(), ((Number) entry.getValue()).longValue());
                    }
                }
                quickPerformanceLogger2.markerEndAtPoint(i3, i4, (short) 2, "surface_exit");
            }
        }, this.A02);
    }

    public synchronized void A01(String str, String str2) {
        this.A05.markerAnnotate(this.A01, this.A00, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A02(String str, boolean z) {
        int i;
        long j;
        long j2;
        C7ZL c7zl = this.A04;
        boolean z2 = c7zl.A00.nextInt(c7zl.A00(str)) == 0;
        if (z2 || !(c7zl instanceof C117135et)) {
            i = 21371299;
        } else {
            i = 21367723;
            if (!((C117135et) c7zl).A04) {
            }
        }
        if (i == 21371299) {
            AbstractC055801y.A01(21371299);
        }
        this.A01 = i;
        int i2 = this.A00 + 1;
        this.A00 = i2;
        QuickPerformanceLogger quickPerformanceLogger = this.A05;
        quickPerformanceLogger.markerStart(i, i2, true);
        quickPerformanceLogger.markerAnnotate(i, this.A00, "endpoint_sampling_rate", c7zl.A00(str));
        quickPerformanceLogger.markerAnnotate(i, this.A00, "track_visits_through_global_app_state", false);
        quickPerformanceLogger.markerAnnotate(i, this.A00, "previous_surface_state", 0L);
        quickPerformanceLogger.isMarkerOn(this.A01, this.A00);
        if (z2) {
            if ((c7zl instanceof C117135et) && ((C117135et) c7zl).A03) {
                quickPerformanceLogger.markerAnnotate(i, this.A00, "allow_trace_collection", true);
            }
        } else if ((c7zl instanceof C117135et) && ((C117135et) c7zl).A05) {
            quickPerformanceLogger.markerAnnotate(i, this.A00, "forbid_trace_collection", true);
        }
        quickPerformanceLogger.markerAnnotate(i, this.A00, "first_visit", z);
        long jUptimeMillis = SystemClock.uptimeMillis();
        C21660s1 c21660s1 = C19510oB.A04;
        if (c21660s1 != null) {
            C19440o4 c19440o4 = c21660s1.A02;
            quickPerformanceLogger.markerAnnotate(i, this.A00, "start_total_fg_time_ms", c19440o4.A01());
            synchronized (c19440o4) {
                try {
                    j = c19440o4.A04;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (j > 0) {
                quickPerformanceLogger.markerAnnotate(i, this.A00, "start_uptime_since_first_fg_ms", jUptimeMillis - j);
            }
            synchronized (c19440o4) {
                try {
                    j2 = c19440o4.A01;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (j2 > 0) {
                quickPerformanceLogger.markerAnnotate(i, this.A00, "start_uptime_since_last_fg_ms", jUptimeMillis - j2);
            }
        }
        AbstractC055801y.A01(21371299);
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            ((InterfaceC164197lk) it.next()).ARz(this.A00);
        }
    }
}
