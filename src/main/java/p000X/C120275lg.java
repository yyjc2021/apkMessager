package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5lg */
/* loaded from: classes4.dex */
public final class C120275lg extends C4E6 {
    public final ListenableFuture A00;

    public C120275lg(ListenableFuture delegate) {
        if (delegate != null) {
            this.A00 = delegate;
        } else {
            Preconditions.checkNotNull(delegate);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC62992t9, com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable listener, Executor executor) {
        this.A00.addListener(listener, executor);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return this.A00.cancel(mayInterruptIfRunning);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public Object get(long timeout, TimeUnit unit) {
        return this.A00.get(timeout, unit);
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public boolean isCancelled() {
        return this.A00.isCancelled();
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public boolean isDone() {
        return this.A00.isDone();
    }

    @Override // p000X.AbstractC62992t9
    public String toString() {
        return this.A00.toString();
    }

    @Override // p000X.AbstractC62992t9, java.util.concurrent.Future
    public Object get() {
        return this.A00.get();
    }
}
