package p000X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: X.RcJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55197RcJ extends Thread {
    public static final String __redex_internal_original_name = "NetworkPoolStuckThreadMonitor";
    public final Map A00;
    public final Map A01;

    public C55197RcJ() {
        start();
        this.A00 = AbstractC50863Ofy.A15();
        this.A01 = AbstractC50863Ofy.A15();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        long j = 10000;
        while (true) {
            Thread.sleep(j);
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            Map map = this.A01;
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                if (AbstractC50863Ofy.A0K(AnonymousClass001.A07(entryA13.getValue())) >= 120000) {
                    this.A00.get(key);
                    linkedHashSetA1B.add(key);
                }
            }
            for (Object obj : linkedHashSetA1B) {
                this.A00.remove(obj);
                map.remove(obj);
            }
            j = 120000;
        }
    }
}
