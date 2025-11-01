package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.0Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC11150Tc implements Executor {
    public Handler A00;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Handler handler = this.A00;
        C06D.A02(runnable);
        if (handler.post(runnable)) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(handler);
        throw new RejectedExecutionException(AnonymousClass001.A0e(" is shutting down", sbA0k));
    }
}
