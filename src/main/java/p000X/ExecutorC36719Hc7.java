package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: X.Hc7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ExecutorC36719Hc7 implements Executor {
    public final Handler A00;

    public ExecutorC36719Hc7(Handler handler) {
        this.A00 = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        this.A00.post(runnable);
    }
}
