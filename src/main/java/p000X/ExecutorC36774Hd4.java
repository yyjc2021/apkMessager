package p000X;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: X.Hd4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ExecutorC36774Hd4 implements Executor {

    /* renamed from: $t */
    public final int f2175$t;
    public final Object A00;

    public ExecutorC36774Hd4(Object obj, int i) {
        this.f2175$t = i;
        this.A00 = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (this.f2175$t != 0) {
            ((KLV) this.A00).A00.post(runnable);
            return;
        }
        C36768Hcy c36768Hcy = (C36768Hcy) this.A00;
        Handler handlerA00 = C36767Hcx.A00();
        Object obj = c36768Hcy.A01;
        handlerA00.removeCallbacksAndMessages(obj);
        handlerA00.postAtTime(runnable, obj, 0L);
    }
}
