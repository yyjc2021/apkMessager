package p000X;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes10.dex */
public final class RYO implements ThreadFactory {
    public static final RYO A00 = new RYO();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        AbstractC50866Og1.A1Q("JniObject-", thread);
        return thread;
    }
}
