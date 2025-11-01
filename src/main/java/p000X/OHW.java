package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class OHW implements ThreadFactory {
    public ThreadFactory A00;
    public AtomicInteger A01;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.A01;
        Thread threadNewThread = this.A00.newThread(runnable);
        threadNewThread.setName(AbstractC10760Rg.A0V("PlayBillingLibrary-", atomicInteger.getAndIncrement()));
        return threadNewThread;
    }
}
