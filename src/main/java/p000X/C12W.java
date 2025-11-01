package p000X;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.12W, reason: invalid class name */
/* loaded from: classes.dex */
public class C12W extends C12L implements Runnable, C12O {
    public static final String __redex_internal_original_name = "WakingExecutorService$ListenableScheduledFutureImpl";
    public final C12T A00;
    public final /* synthetic */ C12Z A01;

    public C12W(C12Z c12z, Object obj, Runnable runnable) {
        this.A01 = c12z;
        String str = C12Z.A0A;
        super.A00 = c12z.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C12T c12t = new C12T(runnable, obj);
        c12t.A00 = new C12G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c12t;
    }

    @Override // p000X.C12J
    public /* bridge */ /* synthetic */ Object A00() {
        return this.A00;
    }

    @Override // p000X.C12K
    public /* bridge */ /* synthetic */ C12T A01() {
        return this.A00;
    }

    @Override // p000X.C12N
    public void addListener(Runnable runnable, Executor executor) {
        this.A00.addListener(runnable, executor);
    }

    @Override // p000X.C12K, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        C12Z c12z = this.A01;
        String str = C12Z.A0A;
        synchronized (c12z) {
            PriorityQueue priorityQueue = c12z.A08;
            Iterator it = priorityQueue.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C12Y c12y = (C12Y) it.next();
                if (c12y.A01 == this) {
                    priorityQueue.remove(c12y);
                    C12Z.A02(c12z);
                    break;
                }
            }
        }
        return this.A00.cancel(z);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.run();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    public C12W(C12Z c12z, Callable callable) {
        this.A01 = c12z;
        String str = C12Z.A0A;
        super.A00 = c12z.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C12T c12t = new C12T(callable);
        c12t.A00 = new C12G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c12t;
    }
}
