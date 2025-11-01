package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: X.6N6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6N6 {
    public static Executor A00;

    public static synchronized Executor A00() {
        Executor executorNewSingleThreadExecutor;
        executorNewSingleThreadExecutor = A00;
        if (executorNewSingleThreadExecutor == null) {
            executorNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC51032Oiq("ExoPlayer:BackgroundExecutor", 0));
            A00 = executorNewSingleThreadExecutor;
        }
        return executorNewSingleThreadExecutor;
    }
}
