package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.1AL */
/* loaded from: classes2.dex */
public class C1AL implements C4H7 {
    public WeakHashMap A00;
    public final InterfaceC75573dH A01;
    public final InterfaceC89034De A02;
    public final EnumC275319x A03;
    public final BlockingQueueC274319i A04;
    public final C275519z A05;
    public final C275019s A06;

    public C1AL(InterfaceC75573dH interfaceC75573dH, InterfaceC89034De interfaceC89034De, EnumC275319x enumC275319x, BlockingQueueC274319i blockingQueueC274319i, C275019s c275019s, C275519z c275519z) {
        this.A02 = interfaceC89034De;
        this.A06 = c275019s;
        this.A04 = blockingQueueC274319i;
        this.A05 = c275519z;
        this.A01 = interfaceC75573dH;
        this.A03 = enumC275319x;
    }

    private C65252xS A00(EnumC275319x enumC275319x, String str, Callable callable, boolean z) {
        boolean z2;
        C65252xS c65252xS;
        synchronized (this) {
            WeakHashMap weakHashMap = this.A00;
            if (weakHashMap != null) {
                WeakReference weakReference = (WeakReference) weakHashMap.get(str);
                if (weakReference != null) {
                    Object obj = weakReference.get();
                    C65252xS c65252xS2 = (C65252xS) obj;
                    if (c65252xS2 != null) {
                        if (z) {
                            synchronized (obj) {
                                try {
                                    if (!c65252xS2.A00) {
                                        c65252xS2.cancel(false);
                                    }
                                } finally {
                                }
                            }
                            c65252xS = new C65252xS(callable);
                        } else {
                            synchronized (obj) {
                                try {
                                    z2 = !c65252xS2.A00;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (z2) {
                                return c65252xS2;
                            }
                            c65252xS = new C65252xS(callable);
                        }
                    }
                }
                this.A00.put(str, new WeakReference(c65252xS));
                A04(enumC275319x, c65252xS);
                return c65252xS;
            }
            this.A00 = new WeakHashMap();
            c65252xS = new C65252xS(callable);
            this.A00.put(str, new WeakReference(c65252xS));
            A04(enumC275319x, c65252xS);
            return c65252xS;
        }
    }

    public static InterfaceScheduledFutureC90124Ik A01(EnumC275319x enumC275319x, C1AL c1al, Integer num, Object obj, Runnable runnable, Callable callable, TimeUnit timeUnit, long j, long j2) {
        InterfaceC75573dH interfaceC75573dH;
        InterfaceC75573dH interfaceC75573dH2;
        Callable callable2 = callable;
        Runnable runnableCRF = runnable;
        long j3 = j;
        if (j < 0) {
            j3 = 0;
        }
        if (runnable != null && (interfaceC75573dH2 = c1al.A01) != null) {
            runnableCRF = interfaceC75573dH2.CRF(runnableCRF);
        }
        if (callable != null && (interfaceC75573dH = c1al.A01) != null) {
            C1BT c1bt = (C1BT) interfaceC75573dH;
            C02M.A05("ExecutorsUserScopeExecutorNotify.onCallableAdded", -984503021);
            try {
                C1C0 c1c0 = (C1C0) AbstractC272018e.A08(null, c1bt.A00, 67033);
                C1C1 c1c1A00 = c1c0.A00();
                if (c1c1A00.A00.get("ViewerContext") == null) {
                    C02M.A00(684055203);
                } else {
                    CallableC74143ad callableC74143ad = new CallableC74143ad(c1bt, c1c1A00, c1c0, callable2);
                    C02M.A00(760119602);
                    callable2 = callableC74143ad;
                }
            } catch (Throwable th) {
                C02M.A00(1477077140);
                throw th;
            }
        }
        C275019s c275019s = c1al.A06;
        final C1C8 c1c8 = new C1C8(enumC275319x, c275019s, c1al.A05, num, obj, runnableCRF, callable2, timeUnit.toNanos(j3), timeUnit.toNanos(j2), c275019s.A05.getAndIncrement());
        c275019s.ARh(c1c8);
        final int iResolveName = ReqContextTypeResolver.resolveName("combined_thread_pool");
        return C0w1.A00() != C0w0.NONE ? new InterfaceScheduledFutureC90124Ik(c1c8, iResolveName) { // from class: X.3sM
            public final InterfaceScheduledFutureC90124Ik A00;
            public final int A01;
            public final ReqContext A02;

            {
                this.A00 = c1c8;
                this.A01 = iResolveName;
                ReqContext reqContextA04 = C03H.A04("CombinedExecutor_enqueueFuture", iResolveName);
                reqContextA04.close();
                this.A02 = reqContextA04;
            }

            @Override // com.google.common.util.concurrent.ListenableFuture
            public void addListener(Runnable runnable2, Executor executor) {
                ReqContext reqContext = this.A02;
                int i = this.A01;
                ReqContext reqContextA02 = C03H.A02(reqContext, "CombinedExecutor_enqueueFuture", i);
                reqContextA02.close();
                this.A00.addListener(runnable2, new ExecutorC85493yY(reqContextA02, "CombinedExecutor_enqueueFuture", executor, i));
            }

            @Override // java.util.concurrent.Future
            public boolean cancel(boolean z) {
                return this.A00.cancel(z);
            }

            @Override // java.lang.Comparable
            public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
                return this.A00.compareTo(delayed);
            }

            @Override // java.util.concurrent.Future
            public Object get(long j4, TimeUnit timeUnit2) {
                return this.A00.get(j4, timeUnit2);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit2) {
                return this.A00.getDelay(timeUnit2);
            }

            @Override // java.util.concurrent.Future
            public boolean isCancelled() {
                return this.A00.isCancelled();
            }

            @Override // java.util.concurrent.Future
            public boolean isDone() {
                return this.A00.isDone();
            }

            @Override // java.util.concurrent.Future
            public Object get() {
                return this.A00.get();
            }
        } : c1c8;
    }

    private Object A02(Collection collection, long j, boolean z) throws ExecutionException {
        Preconditions.checkNotNull(collection);
        int size = collection.size();
        Preconditions.checkArgument(C18O.A1T(size));
        C68703Cr c68703Cr = new C68703Cr();
        ReentrantLock reentrantLock = new ReentrantLock();
        c68703Cr.A03 = reentrantLock;
        c68703Cr.A02 = reentrantLock.newCondition();
        c68703Cr.A00 = AnonymousClass001.A0u(size);
        c68703Cr.A01 = new ArrayDeque(size);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            Iterator it = collection.iterator();
            c68703Cr.A01((C1C8) submit((Callable) it.next()));
            int i = size - 1;
            ExecutionException e = null;
            int i2 = 1;
            while (true) {
                ReentrantLock reentrantLock2 = c68703Cr.A03;
                reentrantLock2.lock();
                try {
                    C1C8 c1c8 = (C1C8) c68703Cr.A01.poll();
                    reentrantLock2.unlock();
                    if (c1c8 == null) {
                        if (i > 0) {
                            i--;
                            c68703Cr.A01((C1C8) submit((Callable) it.next()));
                            i2++;
                        } else {
                            if (i2 == 0) {
                                Preconditions.checkNotNull(e);
                                throw e;
                            }
                            if (z) {
                                long nanos = TimeUnit.NANOSECONDS.toNanos(j - System.nanoTime());
                                reentrantLock2 = c68703Cr.A03;
                                reentrantLock2.lock();
                                while (true) {
                                    try {
                                        c1c8 = (C1C8) c68703Cr.A01.poll();
                                        if (c1c8 != null) {
                                            break;
                                        }
                                        if (nanos <= 0) {
                                            reentrantLock2.unlock();
                                            c1c8 = null;
                                            break;
                                        }
                                        nanos = c68703Cr.A02.awaitNanos(nanos);
                                    } catch (Throwable th) {
                                        reentrantLock2.unlock();
                                        throw th;
                                    }
                                }
                                if (c1c8 == null) {
                                    throw new TimeoutException();
                                }
                            } else {
                                c68703Cr.A03.lock();
                                while (true) {
                                    c1c8 = (C1C8) c68703Cr.A01.poll();
                                    if (c1c8 != null) {
                                        break;
                                    }
                                    c68703Cr.A02.await();
                                }
                            }
                        }
                    }
                    if (c1c8 != null) {
                        i2--;
                        Preconditions.checkState(C18O.A1S(i2));
                        try {
                            return c1c8.get();
                        } catch (RuntimeException e2) {
                            e = new ExecutionException(e2);
                        } catch (ExecutionException e3) {
                            e = e3;
                        }
                    }
                } finally {
                    reentrantLock2.unlock();
                }
            }
        } finally {
            c68703Cr.A00();
        }
    }

    private ArrayList A03(Collection collection, long j, boolean z) {
        Preconditions.checkNotNull(collection);
        ArrayList arrayList = new ArrayList(collection.size());
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(submit((Callable) it.next()));
            }
            int i = 0;
            while (i < arrayList.size()) {
                Future future = (Future) arrayList.get(i);
                if (!future.isDone()) {
                    if (z) {
                        try {
                            future.get(j - System.nanoTime(), TimeUnit.NANOSECONDS);
                        } catch (CancellationException | ExecutionException unused) {
                        } catch (TimeoutException unused2) {
                            while (i < arrayList.size()) {
                                ((Future) arrayList.get(i)).cancel(true);
                                i++;
                            }
                        }
                    } else {
                        future.get();
                    }
                }
                i++;
            }
            return arrayList;
        } catch (Throwable th) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((Future) arrayList.get(i2)).cancel(true);
            }
            throw th;
        }
    }

    private void A04(EnumC275319x enumC275319x, Runnable runnable) {
        Runnable runnableCRF = runnable;
        InterfaceC75573dH interfaceC75573dH = this.A01;
        if (interfaceC75573dH != null) {
            runnableCRF = interfaceC75573dH.CRF(runnable);
        }
        C275019s c275019s = this.A06;
        c275019s.ARh(new C1AQ(enumC275319x, this.A05, runnableCRF, c275019s.A05.getAndIncrement(), c275019s.A09) { // from class: X.1C6
            public static final String __redex_internal_original_name = "CombinedSimpleTask";
            public RuntimeException A00;
            public String A01;
            public C78033js A02;
            public final long A03;
            public final long A04;
            public final EnumC275319x A05;
            public final C275519z A06;
            public final Runnable A07;
            public volatile ReqContext A08;

            public C1C6(EnumC275319x enumC275319x2, C275519z c275519z, Runnable runnableCRF2, long j, boolean z) {
                long jNanoTime = System.nanoTime();
                this.A00 = null;
                this.A01 = null;
                if (runnableCRF2 == null) {
                    Preconditions.checkNotNull(runnableCRF2);
                    throw C0RU.createAndThrow();
                }
                this.A07 = runnableCRF2;
                if (z) {
                    this.A00 = AnonymousClass001.A0T("Creation Stack Trace");
                }
                this.A05 = enumC275319x2;
                this.A06 = c275519z;
                this.A04 = j;
                this.A03 = jNanoTime;
                ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("combined_thread_pool"));
                reqContextA04.close();
                this.A08 = reqContextA04;
            }

            @Override // p000X.C1AQ
            public synchronized C78033js AGu() {
                return this.A02;
            }

            @Override // p000X.C1AQ
            public C275519z ASg() {
                return this.A06;
            }

            @Override // p000X.C1AQ
            public long BBs() {
                return this.A03;
            }

            @Override // p000X.InterfaceC881748x
            public EnumC275319x Ciw() {
                return this.A05;
            }

            @Override // p000X.C1AQ
            public Object CtF() {
                return this.A07;
            }

            @Override // p000X.InterfaceC881748x
            public synchronized String CtG() {
                String strA01;
                strA01 = this.A01;
                if (strA01 == null) {
                    strA01 = C08390Fa.A01(this.A07);
                    this.A01 = strA01;
                }
                return strA01;
            }

            @Override // p000X.InterfaceC881748x
            public Integer CtH() {
                return C0RG.A00;
            }

            @Override // p000X.InterfaceC881748x
            public long Cve() {
                return this.A04;
            }

            @Override // p000X.C1AQ
            public synchronized void CxT(C78033js c78033js) {
                this.A02 = c78033js;
            }

            @Override // com.facebook.fury.context.ReqContextAware
            public void contextCleanup() {
                ReqContext reqContext = this.A08;
                if (reqContext != null) {
                    this.A08 = null;
                    reqContext.close();
                }
            }

            @Override // com.facebook.fury.context.ReqContextAware
            public void contextPrepare() {
                ReqContext reqContext = this.A08;
                if (reqContext != null) {
                    this.A08 = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.A07.run();
                } catch (NullPointerException e) {
                    RuntimeException runtimeException = this.A00;
                    if (runtimeException == null) {
                        throw e;
                    }
                    throw runtimeException;
                }
            }

            public String toString() {
                return StringFormatUtil.formatStrLocaleSafe("%d-%s-%s-%s", Long.valueOf(Cve()), ASg().A0A, CtG(), Ciw().name());
            }
        });
    }

    @Override // p000X.C4K3
    public void AEE() {
        BlockingQueueC274319i blockingQueueC274319i = this.A04;
        C275519z c275519z = this.A05;
        C274819n c274819n = blockingQueueC274319i.A06;
        c274819n.A00();
        try {
            c274819n.A01();
            ArrayList arrayListA0D = c275519z.A0D();
            c274819n.A02();
            BlockingQueueC274319i.A05(arrayListA0D);
        } catch (Throwable th) {
            c274819n.A02();
            throw th;
        }
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctv */
    public InterfaceScheduledFutureC90124Ik schedule(Runnable runnable, TimeUnit timeUnit, long j) {
        return A01(this.A03, this, C0RG.A00, null, runnable, null, timeUnit, j, 0L);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* renamed from: Ctx */
    public InterfaceScheduledFutureC90124Ik schedule(Callable callable, TimeUnit timeUnit, long j) {
        return A01(this.A03, this, C0RG.A00, null, null, callable, timeUnit, j, 0L);
    }

    @Override // p000X.C4GA
    public InterfaceC50852OfO DCo(String str, Callable callable) {
        return A00(this.A03, str, callable, false);
    }

    @Override // java.util.concurrent.ExecutorService
    /* renamed from: DDl */
    public ListenableFuture submit(Runnable runnable) {
        return A01(this.A03, this, C0RG.A00, null, runnable, null, TimeUnit.NANOSECONDS, 0L, 0L);
    }

    @Override // java.util.concurrent.ExecutorService
    /* renamed from: DDm */
    public ListenableFuture submit(Callable callable) {
        return A01(this.A03, this, C0RG.A00, null, null, callable, TimeUnit.NANOSECONDS, 0L, 0L);
    }

    @Override // java.util.concurrent.ExecutorService
    /* renamed from: DDq */
    public ListenableFuture submit(Object obj, Runnable runnable) {
        return A01(this.A03, this, C0RG.A00, obj, runnable, null, TimeUnit.NANOSECONDS, 0L, 0L);
    }

    @Override // p000X.C4GA
    public InterfaceC50852OfO DDr(String str, Callable callable) {
        return A00(this.A03, str, callable, true);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        boolean z;
        BlockingQueueC274319i blockingQueueC274319i = this.A04;
        C275519z c275519z = this.A05;
        C274819n c274819n = blockingQueueC274319i.A06;
        c274819n.A00();
        try {
            Preconditions.checkNotNull(c275519z.A00);
            long nanos = timeUnit.toNanos(j);
            while (true) {
                if (c275519z.A0B.compareTo(C1AC.TERMINATED) >= 0) {
                    z = true;
                    break;
                }
                if (nanos <= 0) {
                    z = false;
                    break;
                }
                C19o c19o = c275519z.A00;
                long jNanoTime = System.nanoTime() + nanos;
                C19o.A00(c19o, nanos, jNanoTime, true);
                long jNanoTime2 = jNanoTime - System.nanoTime();
                if (jNanoTime2 > nanos) {
                    jNanoTime2 = Long.MIN_VALUE;
                }
                nanos = jNanoTime2;
            }
            return z;
        } finally {
            c274819n.A02();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        A04(this.A03, runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return A03(collection, 0L, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) throws ExecutionException {
        boolean zA02 = 0;
        try {
            zA02 = A02(collection, 0L, false);
            return zA02;
        } catch (TimeoutException unused) {
            Preconditions.checkState(zA02);
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.A05.A0B.compareTo(C1AC.SHUTTING_DOWN) >= 0;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.A05.A0B.compareTo(C1AC.TERMINATED) >= 0;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return A01(this.A03, this, C0RG.A01, null, runnable, null, timeUnit, j, j2);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return A01(this.A03, this, C0RG.A0C, null, runnable, null, timeUnit, j, j2);
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        BlockingQueueC274319i blockingQueueC274319i = this.A04;
        C275519z c275519z = this.A05;
        C274819n c274819n = blockingQueueC274319i.A06;
        c274819n.A00();
        try {
            c274819n.A01();
            c275519z.A0E(c274819n);
        } finally {
            c274819n.A02();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        BlockingQueueC274319i blockingQueueC274319i = this.A04;
        C275519z c275519z = this.A05;
        C274819n c274819n = blockingQueueC274319i.A06;
        c274819n.A00();
        try {
            c274819n.A01();
            ArrayList arrayListA0D = c275519z.A0D();
            c275519z.A0E(c274819n);
            c274819n.A02();
            BlockingQueueC274319i.A05(arrayListA0D);
            return AnonymousClass001.A0v(arrayListA0D);
        } catch (Throwable th) {
            c274819n.A02();
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return A03(collection, System.nanoTime() + timeUnit.toNanos(j), true);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return A02(collection, System.nanoTime() + timeUnit.toNanos(j), true);
    }
}
