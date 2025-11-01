package p000X;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RdF */
/* loaded from: classes10.dex */
public final class C55243RdF extends ThreadPoolExecutor {
    public final /* synthetic */ C58400TDc A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55243RdF(C58400TDc c58400TDc) {
        super(1, 1, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue());
        this.A00 = c58400TDc;
        setThreadFactory(new RYR());
        allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new C55240RdC(this, obj, runnable);
    }
}
