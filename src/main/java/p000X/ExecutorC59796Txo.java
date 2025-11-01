package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: X.Txo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class ExecutorC59796Txo implements Executor {
    public final Handler A00 = AnonymousClass001.A09();

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.A00.post(runnable);
    }
}
