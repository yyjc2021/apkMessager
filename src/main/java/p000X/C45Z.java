package p000X;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.45Z, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C45Z extends C4IG implements Future {
    public abstract Future A02();

    public boolean cancel(boolean mayInterruptIfRunning) {
        return A02().cancel(mayInterruptIfRunning);
    }

    public Object get(long timeout, TimeUnit unit) {
        return A02().get(timeout, unit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return A02().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return A02().isDone();
    }

    public Object get() {
        return A02().get();
    }
}
