package p000X;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1SK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1SK {
    public Integer A00;
    public final Set A01 = new CopyOnWriteArraySet();
    public final ReentrantLock A02 = new ReentrantLock();

    public final void A00(C49m c49m) {
        C24750yX.A0G(c49m, 0);
        this.A01.add(c49m);
        Integer num = this.A00;
        if (num != null) {
            ReentrantLock reentrantLock = this.A02;
            reentrantLock.lock();
            try {
                c49m.C02(num);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void A01(C49m c49m) {
        C24750yX.A0G(c49m, 0);
        this.A01.remove(c49m);
    }
}
