package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class P47 extends AnonymousClass493 {
    public final /* synthetic */ C53501QKk A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P47(C53501QKk c53501QKk, Object[] objArr) {
        super((String[]) objArr);
        this.A00 = c53501QKk;
    }

    @Override // p000X.AnonymousClass493
    public void A01(AbstractC82143rW abstractC82143rW) {
        C52845PuP c52845PuP;
        if (abstractC82143rW instanceof C91774Qf) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            C53501QKk c53501QKk = this.A00;
            Object obj = abstractC82143rW.A04.get(TraceFieldType.Duration);
            if (timeUnit.toMillis((!(obj instanceof C52845PuP) || (c52845PuP = (C52845PuP) obj) == null) ? 0L : c52845PuP.A00) <= c53501QKk.A01.A02) {
                return;
            }
        }
        C53501QKk c53501QKk2 = this.A00;
        c53501QKk2.A03.add(abstractC82143rW);
        long jIncrementAndGet = c53501QKk2.A08.incrementAndGet();
        if (jIncrementAndGet == 1) {
            C53501QKk.A00(c53501QKk2);
        }
        if (jIncrementAndGet <= c53501QKk2.A01.A01 || C2IO.A03()) {
            return;
        }
        c53501QKk2.A00.removeCallbacks(c53501QKk2.A02);
        int i = 0;
        do {
            c53501QKk2.A03.poll();
            i++;
        } while (i < 1000);
        AtomicLong atomicLong = c53501QKk2.A08;
        atomicLong.set(atomicLong.get() - 1000);
        C53501QKk.A00(c53501QKk2);
    }
}
