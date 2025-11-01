package p000X;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3yX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ScheduledExecutorServiceC85483yX implements ScheduledExecutorService {
    public final ExecutorService A00;
    public final ScheduledExecutorService A01;

    public ScheduledExecutorServiceC85483yX(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(executorService, 1);
        C24750yX.A0G(scheduledExecutorService, 2);
        this.A00 = executorService;
        this.A01 = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.A00.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.A00.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        invokeAll(collection);
        throw null;
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        invokeAny(collection);
        throw null;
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
    public ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureSchedule = this.A01.schedule(runnable, j, timeUnit);
        C24750yX.A0C(scheduledFutureSchedule);
        return scheduledFutureSchedule;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.A01.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        C24750yX.A0C(scheduledFutureScheduleAtFixedRate);
        return scheduledFutureScheduleAtFixedRate;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = this.A01.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        C24750yX.A0C(scheduledFutureScheduleWithFixedDelay);
        return scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.A00.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        List<Runnable> listShutdownNow = this.A00.shutdownNow();
        C24750yX.A0C(listShutdownNow);
        return listShutdownNow;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        Future<?> futureSubmit = this.A00.submit(runnable);
        C24750yX.A0C(futureSubmit);
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        invokeAll(collection, j, timeUnit);
        throw null;
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        invokeAny(collection, j, timeUnit);
        throw null;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        ScheduledFuture scheduledFutureSchedule = this.A01.schedule(callable, j, timeUnit);
        C24750yX.A0C(scheduledFutureSchedule);
        return scheduledFutureSchedule;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        Future futureSubmit = this.A00.submit(runnable, obj);
        C24750yX.A0C(futureSubmit);
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        Future futureSubmit = this.A00.submit(callable);
        C24750yX.A0C(futureSubmit);
        return futureSubmit;
    }
}
