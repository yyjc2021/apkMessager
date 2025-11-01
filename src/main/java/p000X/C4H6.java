package p000X;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4H6, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4H6 extends AbstractC62992t9 implements C4L7 {
    @Override // p000X.AbstractC62992t9, com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable listener, Executor executor) {
        super.addListener(listener, executor);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public final boolean cancel(boolean mayInterruptIfRunning) {
        return super.cancel(mayInterruptIfRunning);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public final Object get(long timeout, TimeUnit unit) {
        return super.get(timeout, unit);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public final boolean isCancelled() {
        return super.isCancelled();
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public final boolean isDone() {
        return super.isDone();
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public final Object get() {
        return super.get();
    }
}
