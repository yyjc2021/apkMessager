package p000X;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC97364h7 extends C45Z implements Runnable, InterfaceScheduledFutureC90124Ik, ScheduledFuture {
    public static final String __redex_internal_original_name = "WakingExecutorService$WakingListenableScheduledFuture";
    public final C1E4 A00;
    public final /* synthetic */ C97024gY A01;

    public RunnableC97364h7(C97024gY c97024gY, Callable callable) {
        this.A01 = c97024gY;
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
        C97024gY c97024gY = this.A01;
        synchronized (c97024gY) {
            PriorityQueue priorityQueue = c97024gY.A01;
            Iterator it = priorityQueue.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C97374h8 c97374h8 = (C97374h8) it.next();
                if (c97374h8.A01 == this) {
                    priorityQueue.remove(c97374h8);
                    C97024gY.A02(c97024gY);
                    break;
                }
            }
        }
        return this.A00.cancel(z);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.run();
    }

    public RunnableC97364h7(C97024gY c97024gY, Object obj, Runnable runnable) {
        this.A01 = c97024gY;
        this.A00 = new C1E4(runnable, obj);
    }
}
