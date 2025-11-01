package p000X;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes10.dex */
public final class RYN implements ThreadFactory {
    public static final RYN A00 = new RYN();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        return thread;
    }
}
