package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: X.HcK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ExecutorC36732HcK implements Executor {
    public final Handler A00;

    public ExecutorC36732HcK(Handler handler) {
        this.A00 = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = this.A00;
        if (threadCurrentThread == handler.getLooper().getThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
