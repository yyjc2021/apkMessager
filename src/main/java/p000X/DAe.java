package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes6.dex */
public abstract class DAe {
    public static final Map A00 = AnonymousClass001.A0w();
    public static final Map A01 = AnonymousClass001.A0w();
    public static final ReentrantReadWriteLock A02 = new ReentrantReadWriteLock();

    public static ReentrantReadWriteLock.ReadLock A00(Object obj) {
        C24750yX.A0G(obj, 0);
        ReentrantReadWriteLock.ReadLock lock = A02.readLock();
        C24750yX.A0C(lock);
        lock.lock();
        return lock;
    }

    @NeverInline
    public static final void A01(String str) {
        ReentrantReadWriteLock.ReadLock readLockA00 = A00(str);
        try {
            AbstractC26087CRf abstractC26087CRf = (AbstractC26087CRf) A00.get(str);
            if (abstractC26087CRf != null) {
                CEG ceg = (CEG) abstractC26087CRf;
                InterfaceC44543KyP interfaceC44543KyP = ceg.A00;
                AbstractC36680HbT.A00(((AbstractC26087CRf) ceg).A00, C44871L9k.A01, interfaceC44543KyP);
            }
        } finally {
            readLockA00.unlock();
        }
    }

    @NeverInline
    public static final void A02(String str) {
        ReentrantReadWriteLock.ReadLock readLockA00 = A00(str);
        try {
            AbstractC26087CRf abstractC26087CRf = (AbstractC26087CRf) A00.get(str);
            if (abstractC26087CRf != null) {
                CEG ceg = (CEG) abstractC26087CRf;
                InterfaceC44543KyP interfaceC44543KyP = ceg.A01;
                AbstractC36680HbT.A00(((AbstractC26087CRf) ceg).A00, C44871L9k.A01, interfaceC44543KyP);
            }
        } finally {
            readLockA00.unlock();
        }
    }

    @NeverInline
    public static final void A03(String str) {
        ReentrantReadWriteLock.ReadLock readLockA00 = A00(str);
        try {
            AbstractC26087CRf abstractC26087CRf = (AbstractC26087CRf) A00.get(str);
            if (abstractC26087CRf != null) {
                CEG ceg = (CEG) abstractC26087CRf;
                InterfaceC44543KyP interfaceC44543KyP = ceg.A02;
                AbstractC36680HbT.A00(((AbstractC26087CRf) ceg).A00, C44871L9k.A01, interfaceC44543KyP);
            }
        } finally {
            readLockA00.unlock();
        }
    }

    @NeverInline
    public static final void A04(String str) {
        ReentrantReadWriteLock.ReadLock readLockA00 = A00(str);
        try {
            AbstractC26087CRf abstractC26087CRf = (AbstractC26087CRf) A00.get(str);
            if (abstractC26087CRf != null) {
                CEG ceg = (CEG) abstractC26087CRf;
                InterfaceC44543KyP interfaceC44543KyP = ceg.A03;
                AbstractC36680HbT.A00(((AbstractC26087CRf) ceg).A00, C44871L9k.A01, interfaceC44543KyP);
            }
        } finally {
            readLockA00.unlock();
        }
    }
}
