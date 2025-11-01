package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class OHV implements Executor {
    public static final OHV A00 = new OHV();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        runnable.run();
    }
}
