package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1J0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1J0 extends C45L implements Runnable, RunnableFuture, C0M5, InterfaceScheduledFutureC90124Ik {
    public static final String __redex_internal_original_name = "ListenableScheduledFutureImpl";
    public final C1E4 A00;

    public C1J0(final Handler handler, Callable callable) {
        new C45Z(handler) { // from class: X.45L
            public final Handler A00;

            {
                this.A00 = handler;
            }

            @Override // p000X.C45Z, java.util.concurrent.Future
            public Object get(long j, TimeUnit timeUnit) {
                if (Looper.myLooper() != this.A00.getLooper() || isDone()) {
                    return super.get(j, timeUnit);
                }
                throw AnonymousClass001.A0P("Must not call get() function from this Handler thread. Will deadlock!");
            }

            @Override // p000X.C45Z, java.util.concurrent.Future
            public Object get() {
                if (Looper.myLooper() == this.A00.getLooper() && !isDone()) {
                    throw AnonymousClass001.A0P("Must not call get() function from this Handler thread. Will deadlock!");
                }
                return super.get();
            }
        };
        this.A00 = new C1E4(callable);
    }

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A00;
    }

    @Override // p000X.C45Z
    public /* bridge */ /* synthetic */ Future A02() {
        return this.A00;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A00.addListener(runnable, executor);
    }

    @Override // p000X.C45Z, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return super.cancel(false);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this.A00;
    }

    @Override // java.lang.Runnable, java.util.concurrent.RunnableFuture
    public void run() {
        this.A00.run();
    }

    public C1J0(final Handler handler, Object obj, Runnable runnable) {
        new C45Z(handler) { // from class: X.45L
            public final Handler A00;

            {
                this.A00 = handler;
            }

            @Override // p000X.C45Z, java.util.concurrent.Future
            public Object get(long j, TimeUnit timeUnit) {
                if (Looper.myLooper() != this.A00.getLooper() || isDone()) {
                    return super.get(j, timeUnit);
                }
                throw AnonymousClass001.A0P("Must not call get() function from this Handler thread. Will deadlock!");
            }

            @Override // p000X.C45Z, java.util.concurrent.Future
            public Object get() {
                if (Looper.myLooper() == this.A00.getLooper() && !isDone()) {
                    throw AnonymousClass001.A0P("Must not call get() function from this Handler thread. Will deadlock!");
                }
                return super.get();
            }
        };
        this.A00 = new C1E4(runnable, obj);
    }
}
