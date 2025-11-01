package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class Kb6 implements Executor {
    public final Handler A00 = AnonymousClass001.A09();

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        this.A00.post(runnable);
    }
}
