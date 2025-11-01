package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Dj5 */
/* loaded from: classes6.dex */
public final class C28929Dj5 implements InterfaceC09350Kg, ListenableFuture {
    public C0I5 A00;
    public C4BV A01;

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A00.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        boolean zCancel = this.A00.cancel(z);
        if (zCancel) {
            this.A01.ADv(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.A00.get(j, timeUnit);
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return D2R.A00;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.A00.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.A00.isDone();
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 == null) {
            this.A00.A06(obj);
            return;
        }
        boolean z = thA00 instanceof CancellationException;
        C0I5 c0i5 = this.A00;
        if (z) {
            c0i5.cancel(false);
        } else {
            c0i5.A07(thA00);
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.A00.get();
    }
}
