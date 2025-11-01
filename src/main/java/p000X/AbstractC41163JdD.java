package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.JdD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41163JdD {
    public static final AtomicInteger A00 = new AtomicInteger(1);

    public static int A00() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = A00;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }
}
