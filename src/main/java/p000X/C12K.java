package p000X;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.12K, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C12K extends C12J implements Future {
    public abstract C12T A01();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return A01().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return A01().get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return A01().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return A01().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return A01().get();
    }
}
