package p000X;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public final class QPK {
    public final ReentrantLock A01 = new ReentrantLock();
    public int A00 = 0;

    public boolean A00() {
        ReentrantLock reentrantLock = this.A01;
        reentrantLock.lock();
        try {
            return (this.A00 & 1) == 1;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean A01() {
        ReentrantLock reentrantLock = this.A01;
        reentrantLock.lock();
        try {
            return AnonymousClass001.A1O(this.A00);
        } finally {
            reentrantLock.unlock();
        }
    }
}
