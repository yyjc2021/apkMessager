package p000X;

import java.util.concurrent.ThreadFactory;

/* renamed from: X.19r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ThreadFactoryC274919r implements ThreadFactory {
    public final BlockingQueueC274319i A00;
    public final ThreadFactory A01;

    public ThreadFactoryC274919r(BlockingQueueC274319i blockingQueueC274319i, ThreadFactory threadFactory) {
        this.A01 = threadFactory;
        this.A00 = blockingQueueC274319i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        return this.A01.newThread(new Runnable() { // from class: X.1CD
            public static final String __redex_internal_original_name = "CombinedLifetimeThreadFactory$1";

            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        runnable.run();
                    } catch (C1DJ unused) {
                        this.A00.A00.A07();
                    } catch (Exception e) {
                        C3DA.A00(e, "Worker thread crashed");
                        try {
                            this.A00.A00.A07();
                        } catch (Exception e2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e2);
                        }
                        throw e;
                    }
                    this.A00.A00.A07();
                } catch (Throwable th) {
                    if (0 == 0) {
                        this.A00.A00.A07();
                    }
                    throw th;
                }
            }
        });
    }
}
