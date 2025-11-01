package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class Kb5 implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}
