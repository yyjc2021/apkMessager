package p000X;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4XH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4XH implements InterfaceScheduledFutureC90124Ik {
    public long A00;
    public long A01;
    public C0Js A02;
    public InterfaceScheduledFutureC90124Ik A03;
    public TimeUnit A04;

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A03.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.A03.cancel(z);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return (getDelay(timeUnit) > delayed.getDelay(timeUnit) ? 1 : (getDelay(timeUnit) == delayed.getDelay(timeUnit) ? 0 : -1));
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.A03.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        return timeUnit.convert(timeUnit2.convert(this.A00, this.A04) - (this.A02.now() - this.A01), timeUnit2);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.A03.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.A03.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.A03.get();
    }
}
