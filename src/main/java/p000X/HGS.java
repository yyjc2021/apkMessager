package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class HGS implements Executor {
    public static final HGS A00 = new HGS();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
