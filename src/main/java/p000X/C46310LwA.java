package p000X;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.LwA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46310LwA extends AbstractC47788MoG {
    public final C51192Og A00;
    public final List A01;
    public final Lock A02;
    public final C51192Og A03;
    public final Lock A04;
    public final ReadWriteLock A05;

    public C46310LwA(int i) {
        this.A01 = AnonymousClass001.A0t();
        this.A00 = new C51192Og();
        this.A03 = new C51192Og();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.A05 = reentrantReadWriteLock;
        Lock lockWriteLock = reentrantReadWriteLock.writeLock();
        C24750yX.A0C(lockWriteLock);
        this.A04 = lockWriteLock;
        Lock lock = reentrantReadWriteLock.readLock();
        C24750yX.A0C(lock);
        this.A02 = lock;
    }

    public C46310LwA() {
        this(0);
    }
}
