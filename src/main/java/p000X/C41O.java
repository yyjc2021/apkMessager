package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: X.41O, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C41O {
    public static final Executor A00 = new Executor() { // from class: X.41P
        public final Handler A00 = new C41Q(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.A00.post(runnable);
        }
    };
    public static final Executor A01 = new C41R();
}
