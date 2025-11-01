package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.1Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ExecutorC31651Vt implements Executor {
    public static final ExecutorC31651Vt A00 = new ExecutorC31651Vt();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
