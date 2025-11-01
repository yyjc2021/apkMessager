package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.4W1 */
/* loaded from: classes3.dex */
public final class C4W1 implements InterfaceC873944w {
    public C47W A00;
    public C0Js A01;

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctv */
    public InterfaceScheduledFutureC90124Ik schedule(Runnable runnable, TimeUnit timeUnit, long j) {
        InterfaceScheduledFutureC90124Ik interfaceScheduledFutureC90124IkSchedule = this.A00.schedule(runnable, timeUnit, j);
        C0Js c0Js = this.A01;
        long jNow = c0Js.now();
        C4XH c4xh = new C4XH();
        c4xh.A02 = c0Js;
        c4xh.A03 = interfaceScheduledFutureC90124IkSchedule;
        c4xh.A01 = jNow;
        c4xh.A00 = j;
        c4xh.A04 = timeUnit;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4xh;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctx */
    public InterfaceScheduledFutureC90124Ik schedule(Callable callable, TimeUnit timeUnit, long j) {
        InterfaceScheduledFutureC90124Ik interfaceScheduledFutureC90124IkSchedule = this.A00.schedule(callable, timeUnit, j);
        C0Js c0Js = this.A01;
        long jNow = c0Js.now();
        C4XH c4xh = new C4XH();
        c4xh.A02 = c0Js;
        c4xh.A03 = interfaceScheduledFutureC90124IkSchedule;
        c4xh.A01 = jNow;
        c4xh.A00 = j;
        c4xh.A04 = timeUnit;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4xh;
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDl */
    public ListenableFuture submit(Runnable runnable) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDm */
    public ListenableFuture submit(Callable callable) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDq */
    public ListenableFuture submit(Object obj, Runnable runnable) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        this.A00.awaitTermination(j, timeUnit);
        throw null;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.A00.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.A00.isTerminated();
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
        this.A00.shutdown();
        throw null;
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        this.A00.shutdownNow();
        throw null;
    }

    @Override // java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Callable callable) {
        throw AnonymousClass001.A0p();
    }
}
