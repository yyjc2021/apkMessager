package p000X;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: X.4qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ExecutorC102584qd implements Executor {
    public Runnable A00;
    public final Executor A03;
    public final ArrayDeque A02 = new ArrayDeque();
    public final Object A01 = new Object();

    public ExecutorC102584qd(Executor executor) {
        this.A03 = executor;
    }

    public static final void A00(ExecutorC102584qd executorC102584qd) {
        synchronized (executorC102584qd.A01) {
            Object objPoll = executorC102584qd.A02.poll();
            Runnable runnable = (Runnable) objPoll;
            executorC102584qd.A00 = runnable;
            if (objPoll != null) {
                executorC102584qd.A03.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        synchronized (this.A01) {
            this.A02.offer(new Runnable(this) { // from class: X.AR6
                public static final String __redex_internal_original_name = "TransactionExecutor$$ExternalSyntheticLambda0";
                public final /* synthetic */ ExecutorC102584qd A00;

                {
                    this.A00 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Runnable runnable2 = runnable;
                    ExecutorC102584qd executorC102584qd = this.A00;
                    try {
                        runnable2.run();
                    } finally {
                        ExecutorC102584qd.A00(executorC102584qd);
                    }
                }
            });
            if (this.A00 == null) {
                A00(this);
            }
        }
    }
}
