package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.1FJ */
/* loaded from: classes2.dex */
public final class C1FJ implements ListenableFuture {
    public static final ListenableFuture A01 = new C1FJ(null);
    public static final C28161Cw A02 = new C28161Cw(C1FJ.class);
    public final Object A00;

    public C1FJ(Object value) {
        this.A00 = value;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable listener, Executor executor) {
        if (listener == null) {
            Preconditions.checkNotNull(listener, "Runnable was null.");
        } else {
            if (executor != null) {
                try {
                    executor.execute(listener);
                    return;
                } catch (Exception e) {
                    Logger loggerA00 = A02.A00();
                    Level level = Level.SEVERE;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AnonymousClass000.A00(36));
                    sbA0k.append(listener);
                    loggerA00.log(level, AnonymousClass001.A0Z(executor, " with executor ", sbA0k), (Throwable) e);
                    return;
                }
            }
            Preconditions.checkNotNull(executor, "Executor was null.");
        }
        throw C0RU.createAndThrow();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long timeout, TimeUnit unit) {
        Preconditions.checkNotNull(unit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append("[status=SUCCESS, result=[");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("]]", sbA0k);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.A00;
    }
}
