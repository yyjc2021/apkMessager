package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
public final class AW0 implements Executor {
    public static final AW0 A00 = new AW0();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((Handler) AbstractC1917091m.A00.getValue()).post(runnable);
    }
}
