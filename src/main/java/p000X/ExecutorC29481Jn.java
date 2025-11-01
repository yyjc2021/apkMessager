package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.1Jn */
/* loaded from: classes2.dex */
public final class ExecutorC29481Jn implements Executor {
    public final C4CM A00;

    public ExecutorC29481Jn(C4CM c4cm) {
        this.A00 = AbstractC29461Jl.A03(c4cm);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C4CM c4cm = this.A00;
        if (c4cm.BZf()) {
            runnable.run();
        } else {
            c4cm.Chr(runnable, "HandlerExecutor_execute");
        }
    }
}
