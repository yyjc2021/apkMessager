package p000X;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes10.dex */
public final class RYP implements ThreadFactory {
    public static final RYP A00 = new RYP();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        AbstractC50866Og1.A1Q("IOScheduler-duplex-write-", thread);
        return thread;
    }
}
