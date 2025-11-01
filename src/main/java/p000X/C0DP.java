package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0DP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0DP {
    public final int A00;
    public final AtomicLong A02 = new AtomicLong();
    public final AtomicInteger A01 = new AtomicInteger();

    public void A00(long j, long j2) {
        AtomicLong atomicLong;
        long j3;
        long j4;
        long j5;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long seconds = timeUnit.toSeconds(j);
        long seconds2 = timeUnit.toSeconds(j2);
        do {
            atomicLong = this.A02;
            j3 = atomicLong.get();
            j4 = j3 >> 32;
            long j6 = this.A00;
            long j7 = j4 - j6;
            long j8 = seconds2 > j7 ? 1L : 0L;
            long jMax = Math.max(seconds, j7);
            long jMax2 = Math.max(seconds2, j7);
            long j9 = (int) ((j3 & 4294901760L) >> 16);
            long j10 = (int) (j3 & QplEventsProvider.ACTION_ID_MASK);
            long jMax3 = Math.max(jMax2 - jMax, j8);
            j5 = ((jMax2 + j6) << 32) | ((j9 + jMax3) << 16) | (j10 + (jMax < j4 ? jMax2 < j4 ? (j6 - jMax3) - (j4 - jMax2) : j6 - (j4 - jMax) : j6));
            if (j4 >= (j5 >> 32)) {
                return;
            }
        } while (!atomicLong.compareAndSet(j3, j5));
        if (j4 <= seconds) {
            this.A01.getAndIncrement();
        }
    }

    public C0DP(int i) {
        this.A00 = i;
    }
}
