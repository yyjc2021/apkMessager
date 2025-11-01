package p000X;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.JBv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40378JBv {
    public static Object A00(C4AG c4ag, TimeUnit timeUnit, long j) throws Throwable {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        JKW jkw = new JKW();
        JKW jkw2 = new JKW();
        c4ag.DDv(new K5B(jkw, jkw2, countDownLatch), new LBA(3));
        if (j < 0) {
            countDownLatch.await();
        } else if (!countDownLatch.await(j, timeUnit)) {
            throw new TimeoutException();
        }
        Object obj = jkw2.A00;
        if (obj == null) {
            return jkw.A00;
        }
        throw ((Throwable) obj);
    }
}
