package p000X;

import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.4qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102374qG {
    public boolean A00;
    public final ReentrantLock A01 = new ReentrantLock();
    public final long[] A02;
    public final boolean[] A03;

    public C102374qG(int i) {
        this.A02 = new long[i];
        this.A03 = new boolean[i];
    }

    public final boolean A00(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        ReentrantLock reentrantLock = this.A01;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i : iArr) {
                long[] jArr = this.A02;
                long j = jArr[i];
                jArr[i] = 1 + j;
                if (j == 0) {
                    z = true;
                    this.A00 = true;
                }
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean A01(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        ReentrantLock reentrantLock = this.A01;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i : iArr) {
                long[] jArr = this.A02;
                long j = jArr[i];
                jArr[i] = j - 1;
                if (j == 1) {
                    z = true;
                    this.A00 = true;
                }
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }
}
