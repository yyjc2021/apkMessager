package p000X;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class RLS implements Runnable {
    public static final String __redex_internal_original_name = "RelLithoTimeline$optimizeHistoryRunnable$1";
    public final /* synthetic */ C53501QKk A00;

    public RLS(C53501QKk c53501QKk) {
        this.A00 = c53501QKk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Number number;
        C53501QKk c53501QKk = this.A00;
        long jCurrentTimeMillis = System.currentTimeMillis() - c53501QKk.A01.A00;
        Iterator itA0z = C18N.A0z(c53501QKk.A03);
        long j = 0;
        while (itA0z.hasNext()) {
            AbstractC82143rW abstractC82143rW = (AbstractC82143rW) itA0z.next();
            C24750yX.A0F(abstractC82143rW);
            long jLongValue = 0;
            if ((abstractC82143rW instanceof C91774Qf) || (abstractC82143rW instanceof C81993rC)) {
                Object obj = abstractC82143rW.A04.get("timestamp");
                if ((obj instanceof Long) && (number = (Number) obj) != null) {
                    jLongValue = number.longValue();
                }
            }
            if (jLongValue >= jCurrentTimeMillis) {
                break;
            }
            itA0z.remove();
            j++;
        }
        AtomicLong atomicLong = c53501QKk.A08;
        atomicLong.set(atomicLong.get() - j);
        if (c53501QKk.A08.get() != 0) {
            C53501QKk.A00(c53501QKk);
        }
    }
}
