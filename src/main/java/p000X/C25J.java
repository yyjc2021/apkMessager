package p000X;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.25J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C25J extends C1E4 {
    public final C1N7 A00;

    public C25J(Callable callable) {
        super(callable);
        C1N7 c1n7 = new C1N7();
        C1N8.A00(c1n7, this);
        this.A00 = c1n7;
    }

    @Override // p000X.C1E4, java.util.concurrent.FutureTask
    public void done() throws ExecutionException, InterruptedException {
        super.done();
        this.A00.A01(this);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        this.A00.A00();
        return super.get(j, timeUnit);
    }

    public C25J(Runnable runnable, Object obj) {
        super(runnable, obj);
        C1N7 c1n7 = new C1N7();
        C1N8.A00(c1n7, this);
        this.A00 = c1n7;
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get() {
        this.A00.A00();
        return super.get();
    }
}
