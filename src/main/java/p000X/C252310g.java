package p000X;

import android.os.Handler;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.10g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C252310g {
    public static final Executor A04 = Executors.newSingleThreadExecutor();
    public Handler A00;
    public C10Z A01;
    public C252410h A02;
    public AtomicBoolean A03;

    public void A00(final C10Y c10y) {
        A04.execute(new Runnable(c10y, this) { // from class: X.10e
            public static final String __redex_internal_original_name = "CounterAnalytics$StoreEventTask";
            public C10Y A00;
            public final /* synthetic */ C252310g A01;

            {
                this.A01 = this;
                this.A00 = c10y;
            }

            @Override // java.lang.Runnable
            public void run() {
                C252310g c252310g = this.A01;
                Executor executor = C252310g.A04;
                C252410h c252410h = c252310g.A02;
                C10Y c10y2 = this.A00;
                if (c252410h.A00 == Integer.MAX_VALUE) {
                    C18960nH.A0F("CounterSession", "Reached max counterEvents probably due to upload failure, clearing old events");
                    c252410h.A05.clear();
                    c252410h.A00 = 0;
                }
                String strA12 = AbstractC10760Rg.A12("fbns_counters", "_", C10Y.A00(c10y2), "_", c10y2.A02);
                Map map = c252410h.A05;
                if (map.containsKey(strA12)) {
                    C10X c10x = ((C10Y) map.get(strA12)).A00;
                    C10X c10x2 = c10y2.A00;
                    c10x.A00 += c10x2.A00;
                    c10x.A02 += c10x2.A02;
                    c10x.A01 = Math.max(c10x.A01, c10x2.A01);
                } else {
                    map.put(strA12, c10y2);
                }
                int i = c252410h.A00 + 1;
                c252410h.A00 = i;
                if (i >= 50) {
                    C252310g.A04.execute(new RunnableC252210f(c252310g));
                    return;
                }
                AtomicBoolean atomicBoolean = c252310g.A03;
                if (!atomicBoolean.compareAndSet(false, true) || c252310g.A00.sendEmptyMessageDelayed(1, 300000L)) {
                    return;
                }
                atomicBoolean.set(false);
            }
        });
    }
}
