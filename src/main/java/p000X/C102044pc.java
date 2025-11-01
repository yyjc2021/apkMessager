package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: X.4pc */
/* loaded from: classes4.dex */
public final class C102044pc implements InterfaceC161337gx {
    public final ExecutorC102054pd A01;
    public final AbstractC63382tr A03;
    public final Handler A00 = new Handler(Looper.getMainLooper());
    public final Executor A02 = new C8s2(this, 1);

    public C102044pc(Executor backgroundExecutor) {
        ExecutorC102054pd executorC102054pd = new ExecutorC102054pd(backgroundExecutor);
        this.A01 = executorC102054pd;
        this.A03 = new C43051um(executorC102054pd);
    }
}
