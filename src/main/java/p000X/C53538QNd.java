package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* renamed from: X.QNd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53538QNd {
    public int A00;
    public AtomicLong A01;
    public AtomicLongArray A02;

    public static final int A00(C53538QNd c53538QNd, int i, int i2, int i3) {
        long j;
        int i4 = i2 + i3 + 1;
        AtomicLongArray atomicLongArray = c53538QNd.A02;
        do {
            j = atomicLongArray.get(i4);
            if (((int) (j & KeyPairVersion.UINT32MAX)) != i) {
                break;
            }
        } while (!atomicLongArray.compareAndSet(i4, j, 0L));
        if (((int) (j & KeyPairVersion.UINT32MAX)) == i) {
            return (int) ((j >> 32) & KeyPairVersion.UINT32MAX);
        }
        return 0;
    }

    public final void A01(int i, int i2) {
        int i3;
        AtomicLongArray atomicLongArray;
        int i4;
        int i5 = 0;
        loop0: while (true) {
            int i6 = this.A00;
            if (i5 >= i6) {
                this.A01.incrementAndGet();
                return;
            }
            i5++;
            if (i2 < 1) {
                return;
            }
            int i7 = 0;
            if (0 >= i6) {
                break;
            }
            int i8 = i2 % i6;
            while (true) {
                i3 = i8 * 6;
                do {
                    if (i3 == -1) {
                        break loop0;
                    }
                    atomicLongArray = this.A02;
                    long j = atomicLongArray.get(i3);
                    if (((int) (j & KeyPairVersion.UINT32MAX)) != i2) {
                        if (j != 0) {
                            i7++;
                            int i9 = this.A00;
                            if (i7 >= i9) {
                                break loop0;
                            } else {
                                i8 = (i2 + i7) % i9;
                            }
                        }
                    } else {
                        break;
                    }
                } while (!atomicLongArray.compareAndSet(i3, 0L, i2));
            }
            if (i3 < 0) {
                break;
            }
            AtomicLongArray atomicLongArray2 = this.A02;
            if (i3 >= atomicLongArray2.length() || (i4 = i3 + i + 1) < 0 || i4 >= atomicLongArray2.length()) {
                break;
            }
            long j2 = atomicLongArray2.get(i4);
            if (j2 == 0 || ((int) (j2 & KeyPairVersion.UINT32MAX)) == i2) {
                if (atomicLongArray2.compareAndSet(i4, j2, i2 | ((((int) ((j2 >> 32) & KeyPairVersion.UINT32MAX)) + 1) << 32))) {
                    return;
                }
            }
        }
        this.A01.getAndIncrement();
    }
}
