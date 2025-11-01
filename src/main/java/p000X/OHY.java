package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class OHY implements ThreadFactory {
    public String A00;
    public ThreadFactory A01;
    public AtomicInteger A02;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.A01.newThread(new AnonymousClass411(runnable));
        threadNewThread.setName(AbstractC10760Rg.A0G(this.A02.getAndIncrement(), this.A00, "[", "]"));
        return threadNewThread;
    }
}
