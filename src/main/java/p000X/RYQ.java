package p000X;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes10.dex */
public final class RYQ implements ThreadFactory {
    public static final RYQ A00 = new RYQ();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        AbstractC50866Og1.A1Q("IOScheduler-duplex-read-", thread);
        return thread;
    }
}
