package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.Dir, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ExecutorC28916Dir implements Executor {
    public static final ExecutorC28916Dir A00 = new ExecutorC28916Dir();

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
