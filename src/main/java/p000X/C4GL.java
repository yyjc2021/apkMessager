package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.4GL, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4GL {
    public long A00;
    public ScheduledFuture A01;
    public final C0NH A02;
    public final C05E A03;
    public final LightweightQuickPerformanceLogger A04;
    public final Runnable A05;
    public final Map A06;
    public final ScheduledExecutorService A07;

    public C4GL(C0NH c0nh, C05E c05e, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 1);
        C24750yX.A0G(c05e, 2);
        C24750yX.A0G(c0nh, 3);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 4);
        this.A07 = scheduledExecutorService;
        this.A03 = c05e;
        this.A02 = c0nh;
        this.A04 = lightweightQuickPerformanceLogger;
        this.A05 = new Runnable() { // from class: X.1Ik
            public static final String __redex_internal_original_name = "StorageResourceMonitor$updateDiskRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C4GL c4gl = this.A00;
                boolean z = false;
                try {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c4gl.A04;
                    lightweightQuickPerformanceLogger2.markerStart(43253761);
                    long jA07 = c4gl.A03.A07(C0RG.A00);
                    if (c4gl.A00 == jA07) {
                        lightweightQuickPerformanceLogger2.markerEnd(43253761, (short) 4);
                        return;
                    }
                    z = true;
                    c4gl.A00 = jA07;
                    lightweightQuickPerformanceLogger2.markerPoint(43253761, "last_available_space_changed");
                    long j = c4gl.A00;
                    HashSet hashSet = new HashSet();
                    Map map = c4gl.A06;
                    synchronized (map) {
                        hashSet.addAll(map.keySet());
                    }
                    lightweightQuickPerformanceLogger2.markerPoint(43253761, "notify_updates", AbstractC10760Rg.A0V("listener_count:", hashSet.size()));
                    Iterator it = hashSet.iterator();
                    C24750yX.A0C(it);
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        C24750yX.A0C(next);
                        try {
                            ((C4K1) next).CcI(j);
                            i++;
                        } catch (Exception e) {
                            c4gl.A02.softReport("StorageResourceMonitor onAvailableSpaceChanged", e);
                        }
                    }
                    lightweightQuickPerformanceLogger2.markerPoint(43253761, "notify_updates_completed", AbstractC10760Rg.A0V("success_count:", i));
                    lightweightQuickPerformanceLogger2.markerEnd(43253761, (short) 2);
                } catch (Throwable th) {
                    c4gl.A04.markerEnd(43253761, z ? (short) 2 : (short) 4);
                    throw th;
                }
            }
        };
        this.A06 = new HashMap();
    }

    public final void A02(C4K1 c4k1) {
        try {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A04;
            lightweightQuickPerformanceLogger.markerStart(43253762);
            Map map = this.A06;
            synchronized (map) {
                map.put(c4k1, 1);
            }
            lightweightQuickPerformanceLogger.markerEnd(43253762, (short) 2);
        } catch (Throwable th) {
            this.A04.markerEnd(43253762, (short) 2);
            throw th;
        }
    }
}
