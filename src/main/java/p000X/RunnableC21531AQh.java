package p000X;

import com.facebook.rsys.execution.gen.Task;

/* renamed from: X.AQh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21531AQh implements Runnable {
    public static final String __redex_internal_original_name = "FutureExecutorUtilKt$getCurrentOrMainTaskExecutor$1$execute$1";
    public final /* synthetic */ Task A00;

    public RunnableC21531AQh(Task task) {
        this.A00 = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.run();
    }
}
