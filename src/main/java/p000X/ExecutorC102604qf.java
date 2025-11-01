package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.4qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ExecutorC102604qf implements Executor {
    public AbstractC63382tr A00;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        AbstractC63382tr abstractC63382tr = this.A00;
        C0AR c0ar = C0AR.A00;
        if (abstractC63382tr.isDispatchNeeded(c0ar)) {
            abstractC63382tr.dispatch(c0ar, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.A00.toString();
    }
}
