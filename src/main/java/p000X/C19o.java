package p000X;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.locks.LockSupport;

/* renamed from: X.19o */
/* loaded from: classes2.dex */
public final class C19o {
    public final C274819n A00;
    public final Deque A01;
    public final boolean A02;

    public C19o(C274819n c274819n) {
        this.A00 = c274819n;
        boolean z = c274819n.A06;
        this.A02 = z;
        this.A01 = z ? new ConcurrentLinkedDeque() : new ArrayDeque();
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x004f, code lost:
    
        r10 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C19o c19o, long j, long j2, boolean z) throws InterruptedException {
        Deque deque;
        char c;
        C274819n c274819n = c19o.A00;
        int holdCount = c274819n.A05.getHoldCount();
        boolean z2 = false;
        boolean z3 = c274819n.A00 > 0;
        if (holdCount <= 0) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        Thread threadCurrentThread = Thread.currentThread();
        synchronized (c19o) {
            deque = c19o.A01;
            deque.add(threadCurrentThread);
        }
        if (z3) {
            try {
                c274819n.A03.incrementAndGet();
            } finally {
            }
        }
        int i = 0;
        do {
            c274819n.A02();
            i++;
        } while (i < holdCount);
        boolean z4 = false;
        while (true) {
            synchronized (c19o) {
                if (!z || j > 0) {
                    c = 0;
                    if (!deque.contains(threadCurrentThread)) {
                        c = 2;
                    }
                } else {
                    c = 1;
                    if (!deque.remove(threadCurrentThread)) {
                        c = 3;
                    }
                }
            }
            int i2 = c & 2;
            if ((c & 1) == 0) {
                if (i2 != 0) {
                    break;
                }
                if (z) {
                    LockSupport.parkNanos(c19o, j);
                    if (Thread.interrupted()) {
                        z4 = true;
                    }
                    j = j2 - System.nanoTime();
                    if (z4) {
                        break;
                    }
                } else {
                    LockSupport.park(c19o);
                    if (Thread.interrupted()) {
                        z4 = true;
                        break;
                    }
                }
            } else if (i2 != 0) {
                break;
            }
        }
        int i3 = 0;
        do {
            if (z3) {
                c274819n.A03();
            } else {
                c274819n.A00();
            }
            i3++;
        } while (i3 < holdCount);
        if (z3) {
            c274819n.A03.decrementAndGet();
        }
        if (z4) {
            synchronized (c19o) {
                deque.remove(threadCurrentThread);
                if (z2) {
                    c19o.A01();
                }
            }
            throw new InterruptedException();
        }
    }

    public void A01() {
        if (this.A02) {
            LockSupport.unpark((Thread) this.A01.pollLast());
        } else {
            synchronized (this) {
                LockSupport.unpark((Thread) this.A01.pollLast());
            }
        }
    }

    public synchronized void A02() {
        Deque deque = this.A01;
        Iterator it = deque.iterator();
        while (it.hasNext()) {
            LockSupport.unpark((Thread) it.next());
        }
        deque.clear();
    }
}
