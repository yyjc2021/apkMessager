package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class O6S implements Runnable {
    public static final String __redex_internal_original_name = "WorkTimer$WorkTimerRunnable";
    public C103674t1 A00;
    public N03 A01;

    @Override // java.lang.Runnable
    public void run() {
        N03 n03 = this.A01;
        synchronized (n03.A01) {
            Map map = n03.A03;
            C103674t1 c103674t1 = this.A00;
            if (((O6S) map.remove(c103674t1)) != null) {
                ORE ore = (ORE) n03.A02.remove(c103674t1);
                if (ore != null) {
                    C48923NdP c48923NdP = (C48923NdP) ore;
                    C101804pE.A01();
                    c48923NdP.A0A.execute(new RunnableC49974O6u(c48923NdP));
                }
            } else {
                C101804pE.A01();
            }
        }
    }
}
