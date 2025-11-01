package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes9.dex */
public final class MXL {
    public int A00;
    public LinkedHashMap A01;
    public ReentrantReadWriteLock A02;

    public final void A00(MG0 mg0, String str) {
        C24750yX.A0G(str, 0);
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = this.A02;
            reentrantReadWriteLock.writeLock().lock();
            LinkedHashMap linkedHashMap = this.A01;
            if (linkedHashMap.containsKey(str)) {
                linkedHashMap.remove(str);
            }
            linkedHashMap.put(str, mg0);
            Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
            while (linkedHashMap.size() > this.A00 && itA10.hasNext()) {
                itA10.next();
                itA10.remove();
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            this.A02.writeLock().unlock();
            throw th;
        }
    }
}
