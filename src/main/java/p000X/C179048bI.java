package p000X;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.8bI */
/* loaded from: classes5.dex */
public final class C179048bI {
    public final Map A00 = new HashMap(20, 1.0f);
    public final ReentrantReadWriteLock[] A01;

    public C179048bI() {
        ReentrantReadWriteLock[] reentrantReadWriteLockArr = new ReentrantReadWriteLock[5];
        int i = 0;
        do {
            reentrantReadWriteLockArr[i] = new ReentrantReadWriteLock();
            i++;
        } while (i < 5);
        this.A01 = reentrantReadWriteLockArr;
    }

    public static final ReentrantReadWriteLock A00(C179048bI c179048bI, String str) {
        int iHashCode = str.hashCode() % 5;
        return c179048bI.A01[iHashCode + (iHashCode >= 0 ? 0 : 5)];
    }

    public final C199489bn A01(String str, String str2) {
        Lock lockWriteLock = A00(this, str2).writeLock();
        lockWriteLock.lock();
        try {
            Map map = this.A00;
            LinkedList linkedList = (LinkedList) map.get(str2);
            if (linkedList == null) {
                linkedList = new LinkedList();
                map.put(str2, linkedList);
            }
            C199489bn c199489bn = new C199489bn();
            if (str == null) {
                str = "";
            }
            c199489bn.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            linkedList.add(c199489bn);
            return c199489bn;
        } finally {
            lockWriteLock.unlock();
        }
    }

    public final String A02(String str) {
        C199489bn c199489bn;
        String str2 = null;
        if (str == null) {
            return null;
        }
        Lock lock = A00(this, str).readLock();
        lock.lock();
        try {
            Queue queue = (Queue) this.A00.get(str);
            if (queue != null && (c199489bn = (C199489bn) queue.peek()) != null) {
                str2 = c199489bn.A00;
            }
            return str2;
        } finally {
            lock.unlock();
        }
    }

    public final void A03(String str) {
        C24750yX.A0G(str, 0);
        Lock lockWriteLock = A00(this, str).writeLock();
        lockWriteLock.lock();
        try {
            this.A00.remove(str);
        } finally {
            lockWriteLock.unlock();
        }
    }

    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        Lock lockWriteLock = A00(this, str).writeLock();
        lockWriteLock.lock();
        try {
            Map map = this.A00;
            Queue queue = (Queue) map.get(str);
            if (queue != null) {
                queue.poll();
                if (queue.isEmpty()) {
                    map.remove(str);
                }
            }
        } finally {
            lockWriteLock.unlock();
        }
    }

    public final boolean A05(C199489bn c199489bn, String str) {
        boolean zRemove;
        C24750yX.A0G(c199489bn, 0);
        Lock lockWriteLock = A00(this, str).writeLock();
        lockWriteLock.lock();
        try {
            Map map = this.A00;
            List list = (List) map.get(str);
            if (list != null) {
                zRemove = list.remove(c199489bn);
                if (list.isEmpty()) {
                    map.remove(str);
                }
            } else {
                zRemove = false;
            }
            return zRemove;
        } finally {
            lockWriteLock.unlock();
        }
    }
}
