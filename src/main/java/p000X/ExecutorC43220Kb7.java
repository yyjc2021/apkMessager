package p000X;

import java.util.Queue;
import java.util.concurrent.Executor;

/* renamed from: X.Kb7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ExecutorC43220Kb7 implements Executor {
    public Object A00;
    public Runnable A01;
    public Queue A02;
    public Executor A03;

    public static void A00(ExecutorC43220Kb7 executorC43220Kb7) {
        synchronized (executorC43220Kb7.A00) {
            Runnable runnable = (Runnable) executorC43220Kb7.A02.poll();
            executorC43220Kb7.A01 = runnable;
            if (runnable != null) {
                executorC43220Kb7.A03.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        synchronized (this.A00) {
            this.A02.add(new Runnable() { // from class: X.KTz
                public static final String __redex_internal_original_name = "AppCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorC43220Kb7 executorC43220Kb7 = this.A00;
                    try {
                        runnable.run();
                    } finally {
                        ExecutorC43220Kb7.A00(executorC43220Kb7);
                    }
                }
            });
            if (this.A01 == null) {
                A00(this);
            }
        }
    }
}
