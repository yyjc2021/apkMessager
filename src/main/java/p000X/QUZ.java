package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class QUZ {
    public static final AtomicBoolean A00 = AbstractC93744aC.A10();

    public static void A00(String str) {
        AtomicBoolean atomicBoolean = A00;
        synchronized (atomicBoolean) {
            atomicBoolean.getAndSet(true);
        }
        C20050pB.loadLibraryUnsafe(str);
    }
}
