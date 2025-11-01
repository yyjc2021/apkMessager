package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.4S3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4S3 extends C1082456h implements AnonymousClass451 {
    public final ScheduledExecutorService A00;

    @NeverInline
    public C4S3(ScheduledExecutorService delegate) {
        super(delegate);
        Preconditions.checkNotNull(delegate);
        this.A00 = delegate;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctv */
    public InterfaceScheduledFutureC90124Ik schedule(Runnable command, TimeUnit delay, long unit) {
        boolean z = AbstractC62992t9.GENERATE_CANCELLATION_CAUSES;
        RunnableFutureC475227d runnableFutureC475227d = new RunnableFutureC475227d(Executors.callable(command, null));
        return new C4S2(runnableFutureC475227d, this.A00.schedule(runnableFutureC475227d, unit, delay));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctx */
    public InterfaceScheduledFutureC90124Ik schedule(Callable callable, TimeUnit delay, long unit) {
        RunnableFutureC475227d runnableFutureC475227d = new RunnableFutureC475227d(callable);
        return new C4S2(runnableFutureC475227d, this.A00.schedule(runnableFutureC475227d, unit, delay));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit) {
        C4S1 c4s1 = new C4S1();
        Preconditions.checkNotNull(command);
        c4s1.A00 = command;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C4S2(c4s1, this.A00.scheduleAtFixedRate(c4s1, initialDelay, period, unit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit) {
        C4S1 c4s1 = new C4S1();
        Preconditions.checkNotNull(command);
        c4s1.A00 = command;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C4S2(c4s1, this.A00.scheduleWithFixedDelay(c4s1, initialDelay, delay, unit));
    }
}
