package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OmO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ScheduledExecutorServiceC51195OmO implements ScheduledExecutorService {
    public AbstractC63382tr A00;
    public C4D0 A01;

    private final Object A00(Collection collection, Function1 function1) throws ExecutionException, TimeoutException {
        if (collection.isEmpty()) {
            throw C18N.A0k();
        }
        Iterator it = collection.iterator();
        ExecutionException e = null;
        while (it.hasNext()) {
            Future futureSubmit = submit((Callable) it.next());
            try {
                return function1.invoke(futureSubmit);
            } catch (RuntimeException e2) {
                e = new ExecutionException(e2);
            } catch (ExecutionException e3) {
                e = e3;
            } catch (TimeoutException e4) {
                futureSubmit.cancel(false);
                throw e4;
            }
        }
        if (e == null) {
            throw AnonymousClass001.A0O();
        }
        throw e;
    }

    private final List A01(Collection collection, Function1 function1) {
        ArrayList<Future> arrayListA1S = AnonymousClass177.A1S(collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(submit((Callable) it.next()));
        }
        for (Future future : arrayListA1S) {
            if (!future.isDone()) {
                try {
                    function1.invoke(future);
                } catch (CancellationException | ExecutionException unused) {
                } catch (TimeoutException unused2) {
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
                    Iterator it2 = arrayListA1S.iterator();
                    while (it2.hasNext()) {
                        arrayListA1S2.add(Boolean.valueOf(((Future) it2.next()).cancel(false)));
                    }
                }
            }
        }
        return arrayListA1S;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0q("Shutdown not supported");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        AbstractC42681u7.A02(null, null, new C36563HYq(runnable, null, 12), this.A01, 3);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return A01(collection, Rg1.A00);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        C24750yX.A0G(collection, 0);
        return A00(collection, Rg2.A00);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        AbstractC93754aD.A1K(runnable, timeUnit);
        long millis = timeUnit.toMillis(j);
        ScheduledFutureC55242RdE scheduledFutureC55242RdE = new ScheduledFutureC55242RdE(null, runnable, millis);
        AbstractC42681u7.A02(null, null, new C43330KdX(scheduledFutureC55242RdE, null, 15, millis), this.A01, 3);
        return scheduledFutureC55242RdE;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        C24750yX.A0G(runnable, 0);
        C24750yX.A0G(timeUnit, 3);
        long millis = timeUnit.toMillis(j);
        ScheduledFutureC55242RdE scheduledFutureC55242RdE = new ScheduledFutureC55242RdE(null, runnable, millis);
        AbstractC42681u7.A02(null, null, new C43320KdN(scheduledFutureC55242RdE, timeUnit, null, 0, millis, j2), this.A01, 3);
        return scheduledFutureC55242RdE;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        C24750yX.A0G(runnable, 0);
        C24750yX.A0G(timeUnit, 3);
        long millis = timeUnit.toMillis(j);
        ScheduledFutureC55242RdE scheduledFutureC55242RdE = new ScheduledFutureC55242RdE(null, runnable, millis);
        AbstractC42681u7.A02(null, null, new C43320KdN(scheduledFutureC55242RdE, timeUnit, null, 1, millis, j2), this.A01, 3);
        return scheduledFutureC55242RdE;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw AnonymousClass001.A0q("Shutdown not supported");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw AnonymousClass001.A0q("Shutdown not supported");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        ScheduledFutureC55242RdE scheduledFutureC55242RdE = new ScheduledFutureC55242RdE(null, runnable, 0L);
        AbstractC42681u7.A02(null, null, new C36563HYq(scheduledFutureC55242RdE, null, 15), this.A01, 3);
        return scheduledFutureC55242RdE;
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        AbstractC93754aD.A1K(collection, timeUnit);
        return A01(collection, new C29698Dwr(SystemClock.elapsedRealtime() + timeUnit.toMillis(j), 4));
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        AbstractC93754aD.A1K(collection, timeUnit);
        return A00(collection, new C29698Dwr(SystemClock.elapsedRealtime() + timeUnit.toMillis(j), 5));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        AbstractC93754aD.A1K(callable, timeUnit);
        long millis = timeUnit.toMillis(j);
        ScheduledFutureC55242RdE scheduledFutureC55242RdE = new ScheduledFutureC55242RdE(callable, millis);
        AbstractC42681u7.A02(null, null, new C43330KdX(scheduledFutureC55242RdE, null, 16, millis), this.A01, 3);
        return scheduledFutureC55242RdE;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        C24750yX.A0G(runnable, 0);
        ScheduledFutureC55242RdE scheduledFutureC55242RdE = new ScheduledFutureC55242RdE(obj, runnable, 0L);
        AbstractC42681u7.A02(null, null, new C36563HYq(scheduledFutureC55242RdE, null, 14), this.A01, 3);
        return scheduledFutureC55242RdE;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        C24750yX.A0G(callable, 0);
        ScheduledFutureC55242RdE scheduledFutureC55242RdE = new ScheduledFutureC55242RdE(callable, 0L);
        AbstractC42681u7.A02(null, null, new C36563HYq(scheduledFutureC55242RdE, null, 13), this.A01, 3);
        return scheduledFutureC55242RdE;
    }
}
