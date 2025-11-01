package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.TuS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59637TuS implements Runnable {
    public static final String __redex_internal_original_name = "TransientArrowTigonLigerDataCollector$1";
    public final /* synthetic */ SAE A00;
    public final /* synthetic */ String A01;

    public RunnableC59637TuS(SAE sae, String str) {
        this.A00 = sae;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        AtomicBoolean atomicBoolean;
        QuickPerformanceLogger quickPerformanceLogger;
        QuickPerformanceLogger quickPerformanceLogger2;
        SAE sae = this.A00;
        String str = this.A01;
        synchronized (sae) {
            atomicBoolean = C86133zg.A04.A03;
            if (atomicBoolean.get()) {
                SAE.A03(sae);
                if (AbstractC055801y.A01(11862018)) {
                    Map map = sae.A0E;
                    if (map.containsKey(str) && sae.A04.now() - AbstractC56224RyX.A0P(str, map) > sae.A00 && (quickPerformanceLogger2 = sae.A07) != null) {
                        quickPerformanceLogger2.markerEnd(11862018, (short) 2);
                    }
                }
            }
        }
        synchronized (sae) {
            if (atomicBoolean.get()) {
                SAE.A04(sae);
                Map map2 = sae.A0E;
                if (map2.containsKey(str) && sae.A04.now() - AbstractC56224RyX.A0P(str, map2) > sae.A00 && (quickPerformanceLogger = sae.A07) != null) {
                    quickPerformanceLogger.markerEnd(11862018, (short) 2);
                }
            }
        }
    }
}
