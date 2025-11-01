package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15490fM {
    public final HashMap A00;
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();
    public final ReentrantReadWriteLock A02 = new ReentrantReadWriteLock();
    public final int A03;
    public final long A04;

    public Object A00(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
        reentrantReadWriteLock.readLock().lock();
        try {
            HashMap map = this.A00;
            C15480fL c15480fL = (C15480fL) map.get(obj);
            if (c15480fL == null) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            c15480fL.A00 = jNanoTime;
            if (c15480fL.A01 - jNanoTime > 0) {
                return c15480fL.A02;
            }
            AnonymousClass001.A1M(reentrantReadWriteLock);
            reentrantReadWriteLock.writeLock().lock();
            try {
                map.remove(obj, c15480fL);
                return null;
            } finally {
                AnonymousClass001.A1L(reentrantReadWriteLock);
            }
        } finally {
            AnonymousClass001.A1M(reentrantReadWriteLock);
        }
    }

    public void A01(Object obj, Object obj2) {
        long j = this.A04;
        C15480fL c15480fL = new C15480fL();
        c15480fL.A02 = obj2;
        long jNanoTime = System.nanoTime();
        c15480fL.A00 = jNanoTime;
        c15480fL.A01 = jNanoTime + j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
        reentrantReadWriteLock.writeLock().lock();
        try {
            HashMap map = this.A00;
            C15480fL c15480fL2 = (C15480fL) map.remove(obj);
            if (map.size() == this.A03) {
                Iterator itA10 = AnonymousClass001.A10(map);
                long jNanoTime2 = System.nanoTime();
                long j2 = Long.MAX_VALUE;
                Object key = null;
                char c = 0;
                while (true) {
                    if (itA10.hasNext()) {
                        if (c >= 1) {
                            break;
                        }
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        if (((C15480fL) entryA13.getValue()).A01 - jNanoTime2 <= 0) {
                            itA10.remove();
                            c = 1;
                        } else if (((C15480fL) entryA13.getValue()).A00 < j2) {
                            key = entryA13.getKey();
                            j2 = ((C15480fL) entryA13.getValue()).A00;
                        }
                    } else if (c < 1) {
                        map.remove(key);
                    }
                }
            }
            map.put(obj, c15480fL);
            if (c15480fL2 != null) {
                c15480fL2.A00 = System.nanoTime();
            }
        } finally {
            AnonymousClass001.A1L(reentrantReadWriteLock);
        }
    }

    public boolean A02(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
        reentrantReadWriteLock.readLock().lock();
        try {
            HashMap map = this.A00;
            C15480fL c15480fL = (C15480fL) map.get(obj);
            AnonymousClass001.A1M(reentrantReadWriteLock);
            if (c15480fL == null) {
                return false;
            }
            long jNanoTime = System.nanoTime();
            c15480fL.A00 = jNanoTime;
            if (c15480fL.A01 - jNanoTime > 0) {
                return true;
            }
            reentrantReadWriteLock.writeLock().lock();
            try {
                map.remove(obj, c15480fL);
                return false;
            } finally {
                AnonymousClass001.A1L(reentrantReadWriteLock);
            }
        } catch (Throwable th) {
            AnonymousClass001.A1M(reentrantReadWriteLock);
            throw th;
        }
    }

    public C15490fM(TimeUnit timeUnit, int i, long j) {
        this.A03 = i;
        this.A00 = new HashMap(i);
        this.A04 = TimeUnit.NANOSECONDS.convert(j, timeUnit);
    }
}
