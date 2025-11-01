package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.4Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC89874Hd implements AnonymousClass469 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    private Object A00(Collection collection, long j, boolean z) throws ExecutionException {
        long jNanoTime;
        long jNanoTime2;
        Object obj;
        long j2 = j;
        if (collection == null) {
            throw new NullPointerException();
        }
        int size = collection.size();
        if (size == 0) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(this);
        if (z) {
            try {
                jNanoTime = System.nanoTime();
            } catch (Throwable th) {
                Iterator it = arrayListA0u.iterator();
                while (it.hasNext()) {
                    A01(it);
                }
                throw th;
            }
        } else {
            jNanoTime = 0;
        }
        Iterator it2 = collection.iterator();
        arrayListA0u.add(executorCompletionService.submit((Callable) it2.next()));
        int i = size - 1;
        ExecutionException e = null;
        int i2 = 1;
        while (true) {
            Future futurePoll = executorCompletionService.poll();
            if (futurePoll != null) {
                jNanoTime2 = jNanoTime;
                obj = j2;
            } else {
                if (i > 0) {
                    i--;
                    arrayListA0u.add(executorCompletionService.submit((Callable) it2.next()));
                    i2++;
                } else {
                    if (i2 == 0) {
                        if (e == null) {
                            throw new ExecutionException((Throwable) null);
                        }
                        throw e;
                    }
                    if (z) {
                        futurePoll = executorCompletionService.poll(j2, TimeUnit.NANOSECONDS);
                        if (futurePoll == null) {
                            throw new TimeoutException();
                        }
                        jNanoTime2 = System.nanoTime();
                        obj = j2 - (jNanoTime2 - jNanoTime);
                    } else {
                        futurePoll = executorCompletionService.take();
                    }
                }
                jNanoTime2 = jNanoTime;
                obj = j2;
            }
            if (futurePoll != null) {
                i2--;
                try {
                    obj = futurePoll.get();
                    Iterator it3 = arrayListA0u.iterator();
                    while (it3.hasNext()) {
                        A01(it3);
                    }
                    return obj;
                } catch (RuntimeException e2) {
                    e = new ExecutionException(e2);
                } catch (ExecutionException e3) {
                    e = e3;
                }
            }
            jNanoTime = jNanoTime2;
            j2 = obj;
        }
    }

    public static void A01(Iterator it) {
        ((Future) it.next()).cancel(true);
    }

    public C25J A05(Object obj, Runnable runnable) {
        return new C25J(runnable, obj);
    }

    public C25J A06(Callable callable) {
        return new C25J(callable);
    }

    @Override // p000X.AnonymousClass469
    /* renamed from: DDl */
    public ListenableFuture submit(Runnable runnable) {
        return submit(null, runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    /* renamed from: DDm */
    public ListenableFuture submit(Callable callable) {
        if (callable == null) {
            throw new NullPointerException();
        }
        C25J c25jA06 = A06(callable);
        execute(c25jA06);
        return c25jA06;
    }

    @Override // java.util.concurrent.ExecutorService
    /* renamed from: DDq */
    public ListenableFuture submit(Object obj, Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException();
        }
        C25J c25jA05 = A05(obj, runnable);
        execute(c25jA05);
        return c25jA05;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.Executor
    public abstract void execute(Runnable runnable);

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        String str;
        Object[] objArr;
        if (collection == null) {
            throw new NullPointerException();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(collection.size());
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                C25J c25jA06 = A06((Callable) it.next());
                arrayListA0u.add(c25jA06);
                execute(c25jA06);
            }
            Iterator it2 = arrayListA0u.iterator();
            while (it2.hasNext()) {
                Future future = (Future) it2.next();
                if (!future.isDone()) {
                    try {
                        try {
                            future.get();
                        } catch (ExecutionException e) {
                            str = "Task execution failed during invokeAll";
                            objArr = new Object[]{e};
                            AbstractC19000nL.A04("AbstractListeningExecutorService", str, objArr);
                        }
                    } catch (CancellationException e2) {
                        str = "Task was cancelled during invokeAll";
                        objArr = new Object[]{e2};
                        AbstractC19000nL.A04("AbstractListeningExecutorService", str, objArr);
                    }
                }
            }
            return arrayListA0u;
        } catch (Throwable th) {
            Iterator it3 = arrayListA0u.iterator();
            while (it3.hasNext()) {
                A01(it3);
            }
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        try {
            return A00(collection, 0L, false);
        } catch (TimeoutException unused) {
            return null;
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

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable) {
        return submit(null, runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        r8 = r6.iterator();
     */
    @Override // java.util.concurrent.ExecutorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        long nanos;
        ArrayList arrayListA0u;
        long jNanoTime;
        Iterator it;
        String str;
        Object[] objArr;
        if (collection != null && timeUnit != null) {
            nanos = timeUnit.toNanos(j);
            arrayListA0u = AnonymousClass001.A0u(collection.size());
            try {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    arrayListA0u.add(A06((Callable) it2.next()));
                }
                jNanoTime = System.nanoTime();
                Iterator it3 = arrayListA0u.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    execute((Runnable) it3.next());
                    long jNanoTime2 = System.nanoTime();
                    nanos -= jNanoTime2 - jNanoTime;
                    if (nanos > 0) {
                        jNanoTime = jNanoTime2;
                    } else {
                        Iterator it4 = arrayListA0u.iterator();
                        while (it4.hasNext()) {
                            A01(it4);
                        }
                    }
                }
                return arrayListA0u;
            } catch (Throwable th) {
                Iterator it5 = arrayListA0u.iterator();
                while (it5.hasNext()) {
                    A01(it5);
                }
                throw th;
            }
        }
        throw new NullPointerException();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Future future = (Future) it.next();
            if (!future.isDone()) {
                if (nanos <= 0) {
                    Iterator it6 = arrayListA0u.iterator();
                    while (it6.hasNext()) {
                        A01(it6);
                    }
                } else {
                    try {
                        try {
                            try {
                                future.get(nanos, TimeUnit.NANOSECONDS);
                            } catch (TimeoutException e) {
                                AbstractC19000nL.A04("AbstractListeningExecutorService", "Task timed out during timed invokeAll", e);
                                Iterator it7 = arrayListA0u.iterator();
                                while (it7.hasNext()) {
                                    A01(it7);
                                }
                            }
                        } catch (ExecutionException e2) {
                            str = "Task execution failed during timed invokeAll";
                            objArr = new Object[]{e2};
                            AbstractC19000nL.A04("AbstractListeningExecutorService", str, objArr);
                            long jNanoTime3 = System.nanoTime();
                            nanos -= jNanoTime3 - jNanoTime;
                            jNanoTime = jNanoTime3;
                        }
                    } catch (CancellationException e3) {
                        str = "Task was cancelled during timed invokeAll";
                        objArr = new Object[]{e3};
                        AbstractC19000nL.A04("AbstractListeningExecutorService", str, objArr);
                        long jNanoTime32 = System.nanoTime();
                        nanos -= jNanoTime32 - jNanoTime;
                        jNanoTime = jNanoTime32;
                    }
                    long jNanoTime322 = System.nanoTime();
                    nanos -= jNanoTime322 - jNanoTime;
                    jNanoTime = jNanoTime322;
                }
            }
        }
        return arrayListA0u;
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return A00(collection, timeUnit.toNanos(j), true);
    }
}
