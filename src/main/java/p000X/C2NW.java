package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.2NW */
/* loaded from: classes2.dex */
public final class C2NW {
    public InterfaceC76563fY A00;
    public final C32081Xy A01;
    public final ReentrantReadWriteLock A02 = new ReentrantReadWriteLock();

    public C2NW(C32081Xy c32081Xy) {
        this.A01 = c32081Xy;
    }

    @NeverInline
    public final void A00() {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
            reentrantReadWriteLock.writeLock().lock();
            this.A00 = null;
            AnonymousClass001.A1L(reentrantReadWriteLock);
        } catch (Throwable th) {
            AnonymousClass001.A1L(this.A02);
            throw th;
        }
    }

    public final void A01(InterfaceC76563fY interfaceC76563fY) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
            reentrantReadWriteLock.writeLock().lock();
            this.A00 = interfaceC76563fY;
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            AnonymousClass001.A1L(this.A02);
            throw th;
        }
    }

    public final boolean A02(final C5FY c5fy) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
            reentrantReadWriteLock.readLock().lock();
            InterfaceC76563fY interfaceC76563fY = this.A00;
            boolean zA02 = interfaceC76563fY == null ? this.A01.A02(new Runnable() { // from class: X.3YO
                public static final String __redex_internal_original_name = "Subscriber$subscribe$1";

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC76563fY interfaceC76563fY2 = this.A00.A00;
                    if (interfaceC76563fY2 != null) {
                        C5FY c5fy2 = c5fy;
                        interfaceC76563fY2.subscribe(c5fy2.A02, c5fy2.A01, c5fy2.A00);
                    }
                }
            }) : interfaceC76563fY.subscribe(c5fy.A02, c5fy.A01, c5fy.A00);
            reentrantReadWriteLock.readLock().unlock();
            return zA02;
        } catch (Throwable th) {
            AnonymousClass001.A1M(this.A02);
            throw th;
        }
    }

    @NeverInline
    public final boolean A03(List list) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
            reentrantReadWriteLock.readLock().lock();
            InterfaceC76563fY interfaceC76563fY = this.A00;
            boolean zUnsubscribe = interfaceC76563fY != null ? interfaceC76563fY.unsubscribe(list) : false;
            AnonymousClass001.A1M(reentrantReadWriteLock);
            return zUnsubscribe;
        } catch (Throwable th) {
            AnonymousClass001.A1M(this.A02);
            throw th;
        }
    }
}
