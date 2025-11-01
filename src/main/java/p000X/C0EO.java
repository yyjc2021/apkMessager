package p000X;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

/* renamed from: X.0EO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EO {
    public Map A00 = new HashMap();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.0EO) */
    public static synchronized void A00(C0EO c0eo, Object obj) {
        synchronized (c0eo) {
            Map map = c0eo.A00;
            C0ER c0er = (C0ER) map.get(obj);
            if (c0er == null) {
                C0OO.A00(c0er);
                throw C0RU.createAndThrow();
            }
            int i = c0er.A00 - 1;
            c0er.A00 = i;
            if (i == 0) {
                map.remove(obj);
            }
        }
    }

    public synchronized void A01(Object obj) {
        C0ER c0er = (C0ER) this.A00.get(obj);
        if (c0er == null) {
            C0OO.A00(c0er);
            throw C0RU.createAndThrow();
        }
        Semaphore semaphore = c0er.A01;
        if (semaphore.availablePermits() != 0) {
            throw new AssertionError();
        }
        semaphore.release();
        A00(this, obj);
    }
}
