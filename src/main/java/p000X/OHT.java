package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class OHT implements Executor {
    public Handler A00;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.A00.post(runnable);
    }
}
