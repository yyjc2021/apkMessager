package p000X;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public final class RSK implements Runnable {
    public static final String __redex_internal_original_name = "IOScheduler$scheduleWrite$1";
    public final /* synthetic */ C52608PqF A00;
    public final /* synthetic */ Runnable A01;

    public RSK(C52608PqF c52608PqF, Runnable runnable) {
        this.A00 = c52608PqF;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C52608PqF c52608PqF = this.A00;
            c52608PqF.A02.decrementAndGet();
            AtomicLong atomicLong = c52608PqF.A03;
            atomicLong.set(Thread.currentThread().getId());
            this.A01.run();
            atomicLong.set(-1L);
        } catch (Throwable th) {
            this.A00.A03.set(-1L);
            throw th;
        }
    }
}
