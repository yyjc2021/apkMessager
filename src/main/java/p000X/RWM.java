package p000X;

import java.lang.ref.Reference;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class RWM implements Runnable {
    public static final RWM A00 = new RWM();
    public static final String __redex_internal_original_name = "JniObject$Companion$collect$1";

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            Reference referencePoll = RcX.A03.poll();
            if (referencePoll == null) {
                return;
            }
            RcX rcX = (RcX) referencePoll;
            while (true) {
                AtomicLong atomicLong = rcX.A01;
                long j = atomicLong.get();
                if (j != 0) {
                    if (atomicLong.compareAndSet(j, 0L)) {
                        rcX.A02.invoke(Long.valueOf(j));
                    }
                }
            }
            RcX.A04.remove(referencePoll);
        }
    }
}
