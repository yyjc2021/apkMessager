package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.47W */
/* loaded from: classes3.dex */
public class C47W extends AbstractExecutorService implements InterfaceC873944w {
    public final Handler A00;

    public C47W(Handler handler) {
        this.A00 = handler;
    }

    public Runnable A00(Runnable runnable) {
        return runnable;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctv */
    public InterfaceScheduledFutureC90124Ik schedule(Runnable runnable, TimeUnit timeUnit, long j) {
        Handler handler = this.A00;
        C1J0 c1j0 = new C1J0(handler, null, runnable);
        Runnable runnableA00 = A00(c1j0);
        handler.postAtTime(C0w1.A01(runnableA00, "HandlerListeningExecutorService", ReqContextTypeResolver.resolveName("handler_listening_executor_service")), runnableA00, SystemClock.uptimeMillis() + timeUnit.toMillis(j));
        return c1j0;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctx */
    public InterfaceScheduledFutureC90124Ik schedule(Callable callable, TimeUnit timeUnit, long j) {
        Handler handler = this.A00;
        C1J0 c1j0 = new C1J0(handler, callable);
        Runnable runnableA00 = A00(c1j0);
        handler.postAtTime(C0w1.A01(runnableA00, "HandlerListeningExecutorService", ReqContextTypeResolver.resolveName("handler_listening_executor_service")), runnableA00, SystemClock.uptimeMillis() + timeUnit.toMillis(j));
        return c1j0;
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDl */
    public /* bridge */ /* synthetic */ ListenableFuture submit(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException();
        }
        C1J0 c1j0 = new C1J0(this.A00, null, runnable);
        execute(c1j0);
        return c1j0;
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDm */
    public /* bridge */ /* synthetic */ ListenableFuture submit(Callable callable) {
        if (callable == null) {
            throw new NullPointerException();
        }
        C1J0 c1j0 = new C1J0(this.A00, callable);
        execute(c1j0);
        return c1j0;
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDq */
    public /* bridge */ /* synthetic */ ListenableFuture submit(Object obj, Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException();
        }
        C1J0 c1j0 = new C1J0(this.A00, obj, runnable);
        execute(c1j0);
        return c1j0;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if ((runnable instanceof Future) && !(runnable instanceof C45L)) {
            Class<?> cls = getClass();
            C18960nH.A0C(cls, "%s submitted as runnable to %s. Potential deadlocks on get().", runnable.getClass(), cls);
        }
        Runnable runnableA00 = A00(runnable);
        this.A00.postAtTime(C0w1.A01(runnableA00, "HandlerListeningExecutorService", ReqContextTypeResolver.resolveName("handler_listening_executor_service")), runnableA00, SystemClock.uptimeMillis());
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Callable callable) {
        return new C1J0(this.A00, callable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException();
        }
        C1J0 c1j0 = new C1J0(this.A00, null, runnable);
        execute(c1j0);
        return c1j0;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new C1J0(this.A00, obj, runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        if (runnable != null) {
            C1J0 c1j0 = new C1J0(this.A00, obj, runnable);
            execute(c1j0);
            return c1j0;
        }
        throw new NullPointerException();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Callable callable) {
        if (callable != null) {
            C1J0 c1j0 = new C1J0(this.A00, callable);
            execute(c1j0);
            return c1j0;
        }
        throw new NullPointerException();
    }
}
