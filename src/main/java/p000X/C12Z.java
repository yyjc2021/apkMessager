package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.12Z */
/* loaded from: classes.dex */
public final class C12Z extends AbstractExecutorService implements C12I {
    public static final String A0A = AbstractC10760Rg.A0Z(C12Z.class.getCanonicalName(), ".ACTION_ALARM.");
    public AlarmManager A00;
    public PendingIntent A01;
    public BroadcastReceiver A02;
    public Context A03;
    public Handler A04;
    public RealtimeSinceBootClock A05;
    public C071709r A06;
    public String A07;
    public PriorityQueue A08;
    public AtomicLong A09;

    public static void A01(C12Z c12z) {
        ArrayList arrayListA0t;
        synchronized (c12z) {
            arrayListA0t = AnonymousClass001.A0t();
            while (true) {
                PriorityQueue priorityQueue = c12z.A08;
                if (!priorityQueue.isEmpty()) {
                    Object objPeek = priorityQueue.peek();
                    AnonymousClass066.A00(objPeek);
                    if (((C12Y) objPeek).A00 > SystemClock.elapsedRealtime()) {
                        break;
                    } else {
                        arrayListA0t.add(((C12Y) c12z.A08.remove()).A01);
                    }
                } else {
                    break;
                }
            }
            A02(c12z);
        }
        arrayListA0t.size();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            ((C12W) it.next()).run();
        }
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctu */
    public C12O schedule(Runnable runnable, TimeUnit timeUnit, long j) {
        C12W c12w = new C12W(this, null, runnable);
        A00(c12w, SystemClock.elapsedRealtime() + timeUnit.toMillis(j));
        return c12w;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        A00(new C12W(this, null, runnable), SystemClock.elapsedRealtime());
        this.A04.post(new C12V(this));
    }

    public static void A02(C12Z c12z) throws Throwable {
        PendingIntent pendingIntent = c12z.A01;
        if (pendingIntent == null) {
            C18960nH.A0F("WakingExecutorService", "Pending intent is null, not scheduling intent to run");
            return;
        }
        PriorityQueue priorityQueue = c12z.A08;
        if (priorityQueue.isEmpty()) {
            c12z.A06.A04(c12z.A00, pendingIntent);
            return;
        }
        Object objPeek = priorityQueue.peek();
        AnonymousClass066.A00(objPeek);
        long j = ((C12Y) objPeek).A00;
        AtomicLong atomicLong = c12z.A09;
        if (atomicLong.get() != j) {
            SystemClock.elapsedRealtime();
            c12z.A06.A06(c12z.A03, c12z.A00, 2, j, pendingIntent);
            atomicLong.set(j);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new C12X(this, obj, runnable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        C12W c12w = new C12W(this, callable);
        A00(c12w, SystemClock.elapsedRealtime() + timeUnit.toMillis(j));
        return c12w;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        PendingIntent pendingIntent = this.A01;
        if (pendingIntent != null) {
            this.A06.A04(this.A00, pendingIntent);
        }
        try {
            this.A03.unregisterReceiver(this.A02);
        } catch (IllegalArgumentException e) {
            C18960nH.A0R("WakingExecutorService", e, "Failed to unregister broadcast receiver");
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        C12W c12w = new C12W(this, obj, runnable);
        A00(c12w, SystemClock.elapsedRealtime());
        this.A04.post(new C12V(this));
        return c12w;
    }

    private void A00(C12W c12w, long j) {
        SystemClock.elapsedRealtime();
        synchronized (this) {
            PriorityQueue priorityQueue = this.A08;
            C12Y c12y = new C12Y();
            c12y.A01 = c12w;
            c12y.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            priorityQueue.add(c12y);
            A02(this);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Callable callable) {
        return new C12X(this, callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Callable callable) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C12W c12w = new C12W(this, callable);
        A00(c12w, SystemClock.elapsedRealtime() + timeUnit.toMillis(0L));
        this.A04.post(new Runnable() { // from class: X.12U
            public static final String __redex_internal_original_name = "WakingExecutorService$2";

            @Override // java.lang.Runnable
            public void run() {
                C12Z.A01(this.A00);
            }
        });
        return c12w;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable) {
        C12W c12w = new C12W(this, null, runnable);
        A00(c12w, SystemClock.elapsedRealtime());
        this.A04.post(new C12V(this));
        return c12w;
    }
}
