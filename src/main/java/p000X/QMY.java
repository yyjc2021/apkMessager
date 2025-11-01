package p000X;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public final class QMY {
    public AtomicReference A00;

    public static void A00(R8H r8h) {
        Object obj = r8h.A0C.A00.get();
        C06D.A02(obj);
        ((CountDownLatch) obj).countDown();
    }

    public void A01(int i) {
        CountDownLatch countDownLatch = (CountDownLatch) this.A00.getAndSet(new CountDownLatch(i));
        if (countDownLatch != null) {
            while (countDownLatch.getCount() > 0) {
                countDownLatch.countDown();
            }
        }
    }
}
