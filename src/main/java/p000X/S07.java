package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class S07 extends AbstractC59549Ts9 implements InterfaceC60122U8z {
    public final ScheduledExecutorService A00;
    public volatile boolean A01;

    public S07(ThreadFactory threadFactory) {
        boolean z = L9V.A02;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        if (z) {
            scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        }
        this.A00 = scheduledThreadPoolExecutor;
    }

    public void A01(UA2 ua2, Runnable runnable) {
        RunnableC59910Tzj runnableC59910Tzj = new RunnableC59910Tzj(3);
        runnableC59910Tzj.actual = runnable;
        runnableC59910Tzj.lazySet(0, ua2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (ua2 == null || ua2.A56(runnableC59910Tzj)) {
            try {
                runnableC59910Tzj.A00(this.A00.submit((Callable) runnableC59910Tzj));
            } catch (RejectedExecutionException e) {
                if (ua2 != null && ((S0C) ua2).ANW(runnableC59910Tzj)) {
                    runnableC59910Tzj.dispose();
                }
                AbstractC57730SuB.A00(e);
            }
        }
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        this.A00.shutdownNow();
    }
}
