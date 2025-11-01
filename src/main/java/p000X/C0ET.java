package p000X;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0ET, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0ET {
    public static final ReadWriteLock A00 = new ReentrantReadWriteLock();

    public static final void A00() {
        try {
            ReadWriteLock readWriteLock = A00;
            readWriteLock.readLock().lock();
            readWriteLock.readLock().unlock();
        } catch (Throwable th) {
            AnonymousClass001.A1K(A00);
            throw th;
        }
    }
}
