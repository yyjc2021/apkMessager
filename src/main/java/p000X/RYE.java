package p000X;

import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RYE implements Executor {
    public Executor A00;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Executor executor = this.A00;
        RKY rky = new RKY();
        rky.A00 = runnable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        executor.execute(rky);
    }
}
