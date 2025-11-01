package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.4gY */
/* loaded from: classes4.dex */
public final class C97024gY extends AbstractExecutorService implements AnonymousClass451 {
    public final AlarmManager A02;
    public final PendingIntent A03;
    public final Context A04;
    public final Handler A05;
    public final C0NH A06 = (C0NH) C272118f.A01(65727);
    public final C0Js A00 = (C0Js) C272118f.A01(65751);
    public final PriorityQueue A01 = new PriorityQueue();

    public C97024gY(Context context, Handler handler) {
        this.A04 = context;
        this.A02 = (AlarmManager) C28231Dh.A01(context, 131197);
        C272118f.A01(66298);
        this.A05 = handler;
        StringBuilder sb = new StringBuilder();
        sb.append("WakingExecutorService.ACTION_ALARM.");
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        sb.append(c17890lFA00);
        sb.append(".");
        sb.append("Mqtt_Wakeup");
        final String string = sb.toString();
        Intent intent = new Intent(string);
        intent.setPackage(context.getPackageName());
        C072409y c072409y = new C072409y();
        c072409y.A0C(intent);
        c072409y.A0A();
        c072409y.A0B();
        this.A03 = c072409y.A02(context, 0, 134217728);
        C09a.A00();
        C97044ga c97044ga = new C97044ga(new InterfaceC09600Lq(this, string) { // from class: X.4gZ
            public final C97024gY A00;
            public final String A01;

            {
                this.A00 = this;
                this.A01 = string;
            }

            @Override // p000X.InterfaceC09600Lq
            public ArrayList Aty() {
                return new ArrayList(Arrays.asList(new IntentFilter(this.A01)));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC09600Lq
            public void CO9(Context context2, Intent intent2, C0NL c0nl) {
                ImmutableList immutableListBuild;
                C97024gY c97024gY = this.A00;
                synchronized (c97024gY) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    while (true) {
                        PriorityQueue priorityQueue = c97024gY.A01;
                        if (priorityQueue.isEmpty() || ((C97374h8) priorityQueue.peek()).A00 > c97024gY.A00.now()) {
                            break;
                        } else {
                            builder.add((Object) ((C97374h8) priorityQueue.remove()).A01);
                        }
                    }
                    immutableListBuild = builder.build();
                    C97024gY.A02(c97024gY);
                }
                immutableListBuild.size();
                int size = immutableListBuild.size();
                for (int i = 0; i < size; i++) {
                    ((RunnableC97364h7) immutableListBuild.get(i)).run();
                }
            }
        });
        Iterator it = ((C0L5) c97044ga).A00.iterator();
        while (it.hasNext()) {
            IntentFilter intentFilter = (IntentFilter) it.next();
            Integer numA05 = c97044ga.A05();
            if (numA05 == C0RG.A00) {
                context.registerReceiver(c97044ga, intentFilter, null, handler);
            } else {
                boolean z = numA05 == C0RG.A01;
                if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
                    context.registerReceiver(c97044ga, intentFilter, null, handler);
                } else {
                    context.registerReceiver(c97044ga, intentFilter, null, handler, z ? 2 : 4);
                }
            }
        }
    }

    private void A00(RunnableC97364h7 runnableC97364h7, long j) {
        this.A00.now();
        synchronized (this) {
            PriorityQueue priorityQueue = this.A01;
            C97374h8 c97374h8 = new C97374h8();
            c97374h8.A01 = runnableC97364h7;
            c97374h8.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            priorityQueue.add(c97374h8);
            A02(this);
        }
    }

    public static void A01(RunnableC97364h7 runnableC97364h7, C97024gY c97024gY, TimeUnit timeUnit, long j) {
        c97024gY.A00(runnableC97364h7, c97024gY.A00.now() + timeUnit.toMillis(j));
    }

    public static void A02(C97024gY c97024gY) {
        PendingIntent pendingIntent = c97024gY.A03;
        if (pendingIntent == null) {
            C18960nH.A03(C97024gY.class, "Pending intent is null, not scheduling intent to run");
            return;
        }
        PriorityQueue priorityQueue = c97024gY.A01;
        if (priorityQueue.isEmpty()) {
            c97024gY.A02.cancel(pendingIntent);
            return;
        }
        long j = ((C97374h8) priorityQueue.peek()).A00;
        c97024gY.A00.now();
        Context context = c97024gY.A04;
        AlarmManager alarmManager = c97024gY.A02;
        if (C0NY.A00(alarmManager, context)) {
            AbstractC97384h9.A00(alarmManager, pendingIntent, context, c97024gY.A06, 2, j);
        } else {
            alarmManager.set(2, j, pendingIntent);
        }
    }

    @Override // p000X.AnonymousClass451
    /* renamed from: Ctv */
    public /* bridge */ /* synthetic */ InterfaceScheduledFutureC90124Ik schedule(Runnable runnable, TimeUnit timeUnit, long j) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, null, runnable);
        A01(runnableC97364h7, this, timeUnit, j);
        return runnableC97364h7;
    }

    @Override // p000X.AnonymousClass451
    /* renamed from: Ctx */
    public /* bridge */ /* synthetic */ InterfaceScheduledFutureC90124Ik schedule(Callable callable, TimeUnit timeUnit, long j) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, callable);
        A01(runnableC97364h7, this, timeUnit, j);
        return runnableC97364h7;
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDl */
    public /* bridge */ /* synthetic */ ListenableFuture submit(Runnable runnable) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, null, runnable);
        A00(runnableC97364h7, this.A00.now());
        return runnableC97364h7;
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDm */
    public /* bridge */ /* synthetic */ ListenableFuture submit(Callable callable) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, callable);
        A01(runnableC97364h7, this, timeUnit, 0L);
        return runnableC97364h7;
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDq */
    public /* bridge */ /* synthetic */ ListenableFuture submit(Object obj, Runnable runnable) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, obj, runnable);
        A00(runnableC97364h7, this.A00.now());
        return runnableC97364h7;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        A00(new RunnableC97364h7(this, null, runnable), this.A00.now());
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
    public RunnableFuture newTaskFor(Callable callable) {
        return new RunnableFutureC667930k(this, callable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, null, runnable);
        A01(runnableC97364h7, this, timeUnit, j);
        return runnableC97364h7;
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
    public void shutdown() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, null, runnable);
        A00(runnableC97364h7, this.A00.now());
        return runnableC97364h7;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new RunnableFutureC667930k(this, obj, runnable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, callable);
        A01(runnableC97364h7, this, timeUnit, j);
        return runnableC97364h7;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Callable callable) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, callable);
        A01(runnableC97364h7, this, timeUnit, 0L);
        return runnableC97364h7;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        RunnableC97364h7 runnableC97364h7 = new RunnableC97364h7(this, obj, runnable);
        A00(runnableC97364h7, this.A00.now());
        return runnableC97364h7;
    }
}
