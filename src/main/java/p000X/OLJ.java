package p000X;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class OLJ extends ScheduledThreadPoolExecutor {
    public final /* synthetic */ C48995Neg A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLJ(C48995Neg c48995Neg, int i, int i2) {
        super(i, new RYT(c48995Neg));
        this.A00 = c48995Neg;
        setRemoveOnCancelPolicy(true);
        setKeepAliveTime(i2, TimeUnit.SECONDS);
        allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        C48995Neg c48995Neg = this.A00;
        synchronized (c48995Neg) {
            c48995Neg.A00.remove(runnable);
        }
    }
}
