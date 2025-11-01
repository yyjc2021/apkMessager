package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* renamed from: X.1E4, reason: invalid class name */
/* loaded from: classes2.dex */
public class C1E4 extends FutureTask implements ListenableFuture, C0M5 {
    public final C1AV A00;
    public final WeakReference A01;
    public final WeakReference A02;

    public C1E4(Callable callable) {
        super(callable);
        this.A00 = new C1AV();
        this.A01 = new WeakReference(callable);
        this.A02 = null;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A00.A02(runnable, executor);
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.A00.A01();
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        Object obj;
        Object obj2;
        WeakReference weakReference = this.A01;
        if (weakReference != null && (obj2 = weakReference.get()) != null) {
            return obj2;
        }
        WeakReference weakReference2 = this.A02;
        return (weakReference2 == null || (obj = weakReference2.get()) == null) ? this : obj;
    }

    public C1E4(Runnable runnable, Object obj) {
        super(runnable, obj);
        this.A00 = new C1AV();
        this.A01 = null;
        this.A02 = new WeakReference(runnable);
    }
}
