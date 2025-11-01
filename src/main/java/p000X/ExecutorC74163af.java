package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.3af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class ExecutorC74163af implements Executor {
    public static final Executor A00 = new ExecutorC74163af();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
