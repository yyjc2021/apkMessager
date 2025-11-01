package p000X;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes7.dex */
public final class GA8 {
    public final ReentrantReadWriteLock A01 = new ReentrantReadWriteLock();
    public final H98 A02 = new H98(this);
    public final H99 A00 = new H99(this);

    public final H98 A00() {
        this.A01.readLock().lock();
        return this.A02;
    }
}
