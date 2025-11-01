package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.facebook.common.util.TriState;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.systrace.Systrace;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1Bm */
/* loaded from: classes2.dex */
public final class C27911Bm implements InterfaceC88614Az, InterfaceC88544Ar {
    public int A00;
    public long A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public InterfaceC89054Dg A07;
    public final PriorityQueue A0I;
    public final WeakHashMap A0J;
    public final AtomicInteger A0L;
    public final Condition A0M;
    public final Condition A0N;
    public final ReentrantLock A0O;
    public final C27931Bp A0P;
    public final C4B0 A0Q;
    public final C0M4 A0S;
    public final AtomicInteger A0T;
    public final Condition A0U;
    public volatile Integer A0V;
    public final C0M4 A08 = new C271818c(16424);
    public final C0M4 A0H = new C271918d(16396);
    public final C0M4 A0A = new C271818c(16463);
    public final C0M4 A0B = new C271818c(131160);
    public final C0M4 A09 = new C271818c(65725);
    public final C0M4 A0F = new C271818c(65750);
    public final C0M4 A0E = new C271818c(16833);
    public final C0M4 A0C = new C271818c(16422);
    public final C0M4 A0G = new C271818c(16421);
    public final C0M4 A0R = new C271818c(65727);
    public final C0M4 A0D = new C271818c(16475);
    public final AtomicBoolean A0K = new AtomicBoolean(false);

    public C27911Bm() {
        Integer num = C0RG.A00;
        this.A0V = num;
        this.A0L = new AtomicInteger(0);
        this.A0Q = new C1Bo();
        this.A0S = new C271818c(148493);
        C27931Bp c27931Bp = new Comparator() { // from class: X.1Bp
            public C27931Bp() {
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                C1CM c1cm = (C1CM) obj;
                C1CM c1cm2 = (C1CM) obj2;
                int iIntValue = c1cm.A02.intValue();
                int iIntValue2 = c1cm2.A02.intValue();
                if (iIntValue < iIntValue2) {
                    return -1;
                }
                if (iIntValue > iIntValue2) {
                    return 1;
                }
                int i = c1cm.A00;
                int i2 = c1cm2.A00;
                if (i >= i2) {
                    return i <= i2 ? 0 : 1;
                }
                return -1;
            }
        };
        this.A0P = c27931Bp;
        this.A0I = new PriorityQueue(100, c27931Bp);
        this.A0J = new WeakHashMap();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.A0O = reentrantLock;
        this.A0N = reentrantLock.newCondition();
        this.A0U = reentrantLock.newCondition();
        this.A0M = reentrantLock.newCondition();
        this.A0T = new AtomicInteger();
        Systrace.A03(8L, "AppChoreographer Stage", hashCode());
        Systrace.A0B("AppChoreographer Stage", hashCode(), A01(num));
    }

    private C1E4 A00(Integer num, Runnable runnable, String str, Callable callable, ExecutorService executorService) {
        boolean z = (callable != null) ^ (runnable != null);
        if (!z) {
            Preconditions.checkArgument(z, "One of runnable or callable must be specified");
            throw C0RU.createAndThrow();
        }
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        try {
            int iIncrementAndGet = this.A0T.incrementAndGet();
            this.A0D.get();
            C1E4 c1e4 = new C1E4((C1E1.A00() ? (C4B0) this.A0S.get() : this.A0Q).AKd(num, runnable, str, "AppChoreographer(p%s)/%s", callable));
            this.A0I.add(new C1CM(c1e4, num, str, executorService, iIncrementAndGet));
            C1E6.A0E(new C63042tE(this, 0), c1e4, C1E5.A01);
            if (A05(this, num)) {
                this.A0N.signalAll();
            }
            return c1e4;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "APPLICATION_INITIALIZING";
            case 2:
                return "APPLICATION_LOADING";
            case 3:
                return "APPLICATION_LOADED";
            default:
                return "START";
        }
    }

    public static void A02(C27911Bm c27911Bm) {
        if (c27911Bm.A0V != C0RG.A0C || c27911Bm.A04()) {
            return;
        }
        if (!c27911Bm.A06) {
            TriState triState = TriState.YES;
            C0M4 c0m4 = c27911Bm.A09;
            if (triState != ((C1GO) c0m4.get()).A0E() && ((C1GO) c0m4.get()).A08() <= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                ((Handler) c27911Bm.A0H.get()).sendEmptyMessageDelayed(0, 1000L);
                return;
            }
        }
        c27911Bm.A03(C0RG.A0N);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(Integer num) {
        boolean z;
        String str;
        int iIntValue;
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        try {
            Systrace.A0B("AppChoreographer Stage", hashCode(), A01(num));
            int iIntValue2 = this.A0V.intValue();
            if (iIntValue2 == 0) {
                if (num != C0RG.A01) {
                    z = false;
                    if (num == C0RG.A0C) {
                    }
                    str = "Stage %d is not accepted when current stage is START";
                    iIntValue = num.intValue();
                    if (z) {
                        this.A0V = num;
                        this.A0N.signalAll();
                    }
                    Preconditions.checkArgument(z, str, iIntValue);
                    throw C0RU.createAndThrow();
                }
                z = true;
                str = "Stage %d is not accepted when current stage is START";
                iIntValue = num.intValue();
                if (z) {
                }
                Preconditions.checkArgument(z, str, iIntValue);
                throw C0RU.createAndThrow();
            }
            if (iIntValue2 != 1) {
                if (iIntValue2 != 2) {
                    if (iIntValue2 != 3) {
                        throw new IllegalArgumentException();
                    }
                    C18N.A0I(this.A0R).DBI("DefaultAppChoreographer_Already_Loaded", AbstractC10760Rg.A0Z("AppChoreographer already loaded. Requested stage = ", A01(num)));
                } else if (num == C0RG.A01 || num == C0RG.A0C) {
                    C18N.A0I(this.A0R).DBI("DefaultAppChoreographer_Already_Loading", AbstractC10760Rg.A0Z("AppChoreographer already initializing. Requested stage = ", A01(num)));
                } else {
                    boolean z2 = num == C0RG.A0N;
                    int iIntValue3 = num.intValue();
                    if (!z2) {
                        Preconditions.checkArgument(z2, "Stage %d is not accepted when current stage is APPLICATION_LOADING", iIntValue3);
                        throw C0RU.createAndThrow();
                    }
                    Systrace.A05(8L, "AppChoreographer Stage", hashCode());
                    this.A0V = num;
                    this.A0N.signalAll();
                }
            } else {
                if (num != C0RG.A01) {
                    z = num == C0RG.A0C;
                    str = "Stage %d is not accepted when current stage is APPLICATION_INITIALIZING";
                    iIntValue = num.intValue();
                    if (z) {
                        this.A0V = num;
                        this.A0N.signalAll();
                    }
                    Preconditions.checkArgument(z, str, iIntValue);
                    throw C0RU.createAndThrow();
                }
                C18N.A0I(this.A0R).DBI("DefaultAppChoreographer_Already_Initializing", AbstractC10760Rg.A0Z("AppChoreographer already initializing. Requested stage = ", A01(num)));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    private boolean A04() {
        C0M4 c0m4 = this.A0D;
        if (((C1E1) c0m4.get()).A01()) {
            return this.A04;
        }
        WeakHashMap weakHashMap = this.A0J;
        if (!weakHashMap.isEmpty()) {
            long jNow = ((InterfaceC17960lN) this.A0B.get()).now();
            Iterator it = weakHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                long jLongValue = jNow - ((Number) entry.getValue()).longValue();
                c0m4.get();
                if (jLongValue >= 60000) {
                    C02M.A05("DefaultAppChoreographer.pruneUiLoadingMap.timeOutUILoadingAsyncTask", 1792992669);
                    try {
                        entry.getKey();
                        it.remove();
                        C02M.A00(-1798483224);
                    } catch (Throwable th) {
                        C02M.A00(1399481994);
                        throw th;
                    }
                }
            }
        }
        return !weakHashMap.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C27911Bm c27911Bm, Integer num) {
        if (c27911Bm.A0V.intValue() == 3 && !((C27961Bs) ((C27951Br) c27911Bm.A0A.get()).A00.get()).A03() && !c27911Bm.A04()) {
            if (!((C57832iR) c27911Bm.A0E.get()).A01) {
                C0M4 c0m4 = c27911Bm.A09;
                if (((C1GO) c0m4.get()).A0J()) {
                    long jA0E = C18P.A0E(c27911Bm.A0F) - ((C1GO) c0m4.get()).A0Y;
                    if (jA0E >= 60000 || jA0E < 0) {
                        if (num == C0RG.A00 || c27911Bm.A03) {
                            return true;
                        }
                        ((Handler) c27911Bm.A0H.get()).sendEmptyMessage(0);
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC88614Az
    public void A7r(Object obj) {
        C02M.A05("DefaultAppChoreographer.addUiLoadingAsyncTask", -580937971);
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        try {
            this.A0J.put(obj, Long.valueOf(((InterfaceC17960lN) this.A0B.get()).now()));
            this.A04 = true;
            this.A06 = true;
            this.A0N.signalAll();
            reentrantLock.unlock();
            C02M.A00(1193627816);
        } catch (Throwable th) {
            reentrantLock.unlock();
            C02M.A00(-151932020);
            throw th;
        }
    }

    @Override // p000X.InterfaceC88614Az
    public boolean BVQ() {
        Integer num = this.A0V;
        Integer num2 = C0RG.A0N;
        if (num == num2) {
            return true;
        }
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        try {
            A02(this);
            return this.A0V == num2;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.InterfaceC88614Az
    public boolean BYM() {
        return ((C1GO) this.A09.get()).A0X > 0;
    }

    @Override // p000X.InterfaceC88614Az
    public boolean BcA() {
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        try {
            return A04();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.InterfaceC88544Ar
    public void Blf() {
        A03(C0RG.A0C);
    }

    @Override // p000X.InterfaceC89904Hi
    public void BsI(boolean z, boolean z2) {
        int i;
        C02M.A04(Boolean.valueOf(z), Boolean.valueOf(z2), "DefaultAppChoreographer.onBusyStateChanged(isBusy = %b, isInitialState = %b)", 414683707);
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        if (!z2 || z) {
            try {
                this.A04 = z;
                if (z) {
                    this.A06 = true;
                } else {
                    A02(this);
                }
                this.A0N.signalAll();
                reentrantLock.unlock();
                i = -316991365;
            } catch (Throwable th) {
                reentrantLock.unlock();
                C02M.A00(-876212976);
                throw th;
            }
        } else {
            reentrantLock.unlock();
            i = -1287841805;
        }
        C02M.A00(i);
    }

    @Override // p000X.C4L2
    public void C6B() {
    }

    @Override // p000X.InterfaceC88614Az
    public void Cpi(final Object obj) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ((C1CI) this.A08.get()).A04(new Runnable() { // from class: X.3XX
                public static final String __redex_internal_original_name = "DefaultAppChoreographer$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.Cpi(obj);
                }
            });
            return;
        }
        C02M.A05("DefaultAppChoreographer.removeUiLoadingAsyncTask", -494991589);
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        try {
            this.A0J.remove(obj);
            this.A04 = false;
            A02(this);
            this.A0N.signalAll();
            reentrantLock.unlock();
            C02M.A00(651415344);
        } catch (Throwable th) {
            reentrantLock.unlock();
            C02M.A00(-1164959079);
            throw th;
        }
    }

    @Override // p000X.InterfaceC88614Az
    public void DDn(Integer num, Runnable runnable, String str, ExecutorService executorService) {
        A00(num, runnable, str, null, executorService);
    }

    @Override // p000X.InterfaceC88614Az
    public C1E4 DDo(Integer num, Integer num2, Runnable runnable, String str) {
        return A00(num, runnable, str, null, (ExecutorService) (num2.intValue() != 1 ? this.A0G : this.A0C).get());
    }

    @Override // p000X.InterfaceC88614Az
    public void DDp(Integer num, Integer num2, Callable callable) {
        A00(num, null, "playPowerUpsAnimation", callable, (ExecutorService) (num2.intValue() != 1 ? this.A0G : this.A0C).get());
    }

    @Override // p000X.InterfaceC88544Ar
    public void start() {
        ReentrantLock reentrantLock = this.A0O;
        reentrantLock.lock();
        try {
            this.A07 = new InterfaceC89054Dg() { // from class: X.1Bq
                public /* synthetic */ C27941Bq() {
                }

                @Override // p000X.InterfaceC89054Dg
                public final void Cd1(boolean z) {
                    C27911Bm c27911Bm = this.A00;
                    ReentrantLock reentrantLock2 = c27911Bm.A0O;
                    reentrantLock2.lock();
                    try {
                        c27911Bm.A0N.signalAll();
                    } finally {
                        reentrantLock2.unlock();
                    }
                }
            };
            C27951Br c27951Br = (C27951Br) this.A0A.get();
            ((C27961Bs) c27951Br.A00.get()).A02(this.A07);
            A03(C0RG.A01);
            new Thread(new Runnable() { // from class: X.1Bv
                public static final String __redex_internal_original_name = "DefaultAppChoreographer$$ExternalSyntheticLambda3";

                public /* synthetic */ RunnableC27981Bv() {
                }

                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    PriorityQueue priorityQueue;
                    C1CM c1cm;
                    C1E4 c1e4;
                    C27911Bm c27911Bm = this.A00;
                    ((C1CI) c27911Bm.A08.get()).A00();
                    Thread threadCurrentThread = Thread.currentThread();
                    String name = threadCurrentThread.getName();
                    while (true) {
                        try {
                            AbstractC24410xi.A00();
                            ReentrantLock reentrantLock2 = c27911Bm.A0O;
                            reentrantLock2.lock();
                            while (true) {
                                try {
                                    if (c27911Bm.A05) {
                                        Iterator it = Collections.singleton(c27911Bm.A0I).iterator();
                                        while (it.hasNext()) {
                                            Iterator it2 = ((PriorityQueue) it.next()).iterator();
                                            while (it2.hasNext()) {
                                                C1CM c1cm2 = (C1CM) it2.next();
                                                if (c1cm2 != null && c1cm2.A01.isCancelled()) {
                                                    it2.remove();
                                                }
                                            }
                                        }
                                        c27911Bm.A05 = false;
                                    }
                                    priorityQueue = c27911Bm.A0I;
                                    c1cm = (C1CM) priorityQueue.peek();
                                    if (c1cm != null) {
                                        c1e4 = c1cm.A01;
                                        if (!c1e4.isCancelled()) {
                                            c27911Bm.A00++;
                                            if (C27911Bm.A05(c27911Bm, c1cm.A02)) {
                                                break;
                                            }
                                        } else {
                                            priorityQueue.remove(c1cm);
                                        }
                                    }
                                    c27911Bm.A03 = false;
                                    AtomicInteger atomicInteger = c27911Bm.A0L;
                                    atomicInteger.incrementAndGet();
                                    Condition condition = c27911Bm.A0M;
                                    condition.signalAll();
                                    c27911Bm.A0N.await();
                                    atomicInteger.decrementAndGet();
                                    condition.signalAll();
                                } catch (Throwable th) {
                                    reentrantLock2.unlock();
                                    throw th;
                                }
                            }
                            c27911Bm.A03 = false;
                            priorityQueue.remove(c1cm);
                            reentrantLock2.unlock();
                            try {
                                c1cm.A04.submit(c1e4).get();
                                c27911Bm.A0K.set(true);
                                ((Handler) c27911Bm.A0H.get()).sendEmptyMessage(0);
                            } catch (ExecutionException e) {
                                C18960nH.A08(C27911Bm.class, "ExecutionException Error running appchoregrapher thread: %s", e, name);
                                Throwables.propagate(e);
                                throw C0RU.createAndThrow();
                            }
                        } catch (IncompatibleClassChangeError e2) {
                            e = e2;
                            C18960nH.A08(C27911Bm.class, "IncompatibleClassChangeError Error running appchoregrapher thread: %s", e, name);
                            Throwables.propagate(e);
                            throw C0RU.createAndThrow();
                        } catch (InterruptedException e3) {
                            e = e3;
                            C18960nH.A08(C27911Bm.class, "InterruptedException Error running appchoregrapher thread: %s", e, name);
                            threadCurrentThread.interrupt();
                            Throwables.propagate(e);
                            throw C0RU.createAndThrow();
                        } catch (RuntimeException e4) {
                            C18960nH.A08(C27911Bm.class, "Error running appchoregrapher thread: %s", e4, name);
                            throw e4;
                        }
                    }
                }
            }, "AppChoreographer-main").start();
            ((Handler) this.A0H.get()).post(new Runnable() { // from class: X.1Bw
                public static final String __redex_internal_original_name = "DefaultAppChoreographer$$ExternalSyntheticLambda2";

                public /* synthetic */ RunnableC27991Bw() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C27911Bm c27911Bm = this.A00;
                    ((C1CI) c27911Bm.A08.get()).A01();
                    MessageQueue messageQueueMyQueue = Looper.myQueue();
                    if (messageQueueMyQueue != null) {
                        messageQueueMyQueue.addIdleHandler(new C4CV() { // from class: X.2CY
                            public C2CY() {
                                super("DefaultAppChoreographer");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:30:0x0023  */
                            @Override // p000X.C4CV
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public boolean A00() {
                                C27911Bm c27911Bm2 = c27911Bm;
                                long jNow = ((InterfaceC17960lN) c27911Bm2.A0B.get()).now();
                                if (c27911Bm2.A01 > 0) {
                                    long j = c27911Bm2.A02;
                                    if (500 + j < jNow || jNow <= j) {
                                        c27911Bm2.A01 = jNow;
                                    }
                                }
                                c27911Bm2.A02 = jNow;
                                ReentrantLock reentrantLock2 = c27911Bm2.A0O;
                                reentrantLock2.lock();
                                try {
                                    C27911Bm.A02(c27911Bm2);
                                    if (c27911Bm2.A0V == C0RG.A0N && !c27911Bm2.A03) {
                                        c27911Bm2.A03 = true;
                                        c27911Bm2.A0N.signalAll();
                                    }
                                    reentrantLock2.unlock();
                                    return true;
                                } catch (Throwable th) {
                                    reentrantLock2.unlock();
                                    throw th;
                                }
                            }
                        });
                    }
                }
            });
        } finally {
            reentrantLock.unlock();
        }
    }
}
