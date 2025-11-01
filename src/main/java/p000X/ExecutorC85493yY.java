package p000X;

import com.facebook.fury.context.ReqContext;
import java.util.concurrent.Executor;

/* renamed from: X.3yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ExecutorC85493yY implements Executor {
    public final int A00;
    public final ReqContext A01;
    public final String A02;
    public final Executor A03;

    public ExecutorC85493yY(ReqContext reqContext, String str, Executor executor, int i) {
        this.A01 = reqContext;
        this.A03 = executor;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        ReqContext reqContextA01 = C03H.A01(this.A01, this.A02, this.A00);
        reqContextA01.close();
        Executor executor = this.A03;
        if (C0w1.A00() != C0w0.NONE && runnable != null && !(runnable instanceof AbstractRunnableC08330Et)) {
            C0H1 c0h1 = new C0H1(runnable);
            c0h1.A00 = reqContextA01;
            runnable = c0h1;
        }
        executor.execute(runnable);
    }
}
