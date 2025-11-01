package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class RYR implements ThreadFactory {
    public static final AtomicInteger A00 = new AtomicInteger();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int iIncrementAndGet = A00.incrementAndGet();
        StringBuilder sbA0l = AnonymousClass001.A0l(23);
        sbA0l.append("measurement-");
        return new C55186Rc8(runnable, AbstractC93734aB.A1A(sbA0l, iIncrementAndGet));
    }
}
