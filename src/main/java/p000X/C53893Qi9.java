package p000X;

import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qi9 */
/* loaded from: classes10.dex */
public final class C53893Qi9 {
    public boolean A00;
    public final Object A02 = AnonymousClass001.A0S();
    public final Queue A03 = AbstractC50863Ofy.A11();
    public final AtomicReference A01 = new AtomicReference();

    public static final void A00(C53893Qi9 c53893Qi9) {
        synchronized (c53893Qi9.A02) {
            Queue queue = c53893Qi9.A03;
            if (queue.isEmpty()) {
                c53893Qi9.A00 = false;
            } else {
                C52486PoD c52486PoD = (C52486PoD) queue.remove();
                c53893Qi9.A01(c52486PoD.A01, c52486PoD.A00);
            }
        }
    }

    private final void A01(Executor executor, Runnable runnable) {
        RunnableC54721RKe runnableC54721RKe = new RunnableC54721RKe();
        runnableC54721RKe.A00 = this;
        runnableC54721RKe.A01 = runnable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            executor.execute(runnableC54721RKe);
        } catch (RejectedExecutionException unused) {
            A00(this);
        }
    }

    public void A02(Executor executor, Runnable runnable) {
        synchronized (this.A02) {
            if (!this.A00) {
                this.A00 = true;
                A01(executor, runnable);
                return;
            }
            Queue queue = this.A03;
            C52486PoD c52486PoD = new C52486PoD();
            c52486PoD.A01 = executor;
            c52486PoD.A00 = runnable;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            queue.add(c52486PoD);
        }
    }
}
