package p000X;

import android.os.Handler;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30041Ly {
    public Runnable A00;
    public Runnable A01;
    public Runnable A02;
    public final C0M4 A0E = new C271818c(147528);
    public final C0M4 A0F = new C271818c(16421);
    public final C0M4 A05 = new C271818c(16475);
    public final C0M4 A06 = new C271918d(16418);
    public final WeakHashMap A0D = new WeakHashMap();
    public boolean A03 = false;
    public final Object A08 = new Object();
    public final WeakHashMap A0B = new WeakHashMap();
    public final WeakHashMap A0C = new WeakHashMap();
    public final Object A07 = new Object();
    public final C0M4 A04 = new C271918d(16430);
    public final Set A09 = C272118f.A02(24);
    public final Set A0A = C272118f.A02(25);

    public C30041Ly() {
        if (((C1E1) this.A05.get()).A01()) {
            for (final InterfaceC89904Hi interfaceC89904Hi : this.A09) {
                synchronized (this.A08) {
                    final boolean zA04 = A04();
                    ((ExecutorService) this.A04.get()).execute(new Runnable() { // from class: X.1Lz
                        public static final String __redex_internal_original_name = "BusySignalHandler$$ExternalSyntheticLambda2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C30041Ly c30041Ly = this.A00;
                            InterfaceC89904Hi interfaceC89904Hi2 = interfaceC89904Hi;
                            boolean z = zA04;
                            synchronized (c30041Ly.A07) {
                                c30041Ly.A0B.put(interfaceC89904Hi2, null);
                                interfaceC89904Hi2.BsI(z, true);
                            }
                        }
                    });
                }
            }
            if (this.A0A.isEmpty()) {
                return;
            }
            synchronized (this.A08) {
                ((ExecutorService) this.A04.get()).execute(new Runnable() { // from class: X.1M3
                    public static final String __redex_internal_original_name = "BusySignalHandler$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C30041Ly c30041Ly = this.A00;
                        synchronized (c30041Ly.A07) {
                            Iterator it = c30041Ly.A0A.iterator();
                            while (it.hasNext()) {
                                c30041Ly.A0C.put((C4L2) it.next(), null);
                            }
                        }
                    }
                });
            }
        }
    }

    public static void A00(final C30041Ly c30041Ly, Object obj) {
        int i;
        C02M.A05("BusySignalHandler.endSignalInternal", -2136690258);
        try {
            synchronized (c30041Ly.A08) {
                WeakHashMap weakHashMap = c30041Ly.A0D;
                C1UD c1ud = (C1UD) weakHashMap.remove(obj);
                if (c1ud == null) {
                    i = 26084149;
                } else {
                    ((Handler) c30041Ly.A06.get()).removeCallbacks(c1ud.A00);
                    if (!c30041Ly.A03) {
                        c30041Ly.A03 = true;
                        Executor executor = (Executor) c30041Ly.A04.get();
                        Runnable runnable = c30041Ly.A00;
                        if (runnable == null) {
                            runnable = new Runnable() { // from class: X.1Vg
                                public static final String __redex_internal_original_name = "BusySignalHandler$$ExternalSyntheticLambda3";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C30041Ly c30041Ly2 = this.A00;
                                    synchronized (c30041Ly2.A07) {
                                        WeakHashMap weakHashMap2 = c30041Ly2.A0C;
                                        Iterator it = weakHashMap2.keySet().iterator();
                                        while (it.hasNext()) {
                                            ((C4L2) it.next()).C6B();
                                        }
                                        weakHashMap2.clear();
                                    }
                                }
                            };
                            c30041Ly.A00 = runnable;
                        }
                        executor.execute(runnable);
                    }
                    if (weakHashMap.isEmpty()) {
                        Executor executor2 = (Executor) c30041Ly.A04.get();
                        Runnable runnable2 = c30041Ly.A02;
                        if (runnable2 == null) {
                            runnable2 = new Runnable() { // from class: X.4b8
                                public static final String __redex_internal_original_name = "BusySignalHandler$$ExternalSyntheticLambda5";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C30041Ly c30041Ly2 = this.A00;
                                    synchronized (c30041Ly2.A07) {
                                        Iterator it = c30041Ly2.A0B.keySet().iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC89904Hi) it.next()).BsI(false, false);
                                        }
                                    }
                                }
                            };
                            c30041Ly.A02 = runnable2;
                        }
                        executor2.execute(runnable2);
                    }
                    i = 386247038;
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(703416270);
            throw th;
        }
    }

    public void A01(ListenableFuture listenableFuture) {
        final Object obj = new Object();
        A03(obj);
        listenableFuture.addListener(new Runnable() { // from class: X.28T
            public static final String __redex_internal_original_name = "BusySignalHandler$$ExternalSyntheticLambda4";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A02(obj);
            }
        }, (Executor) this.A0F.get());
    }

    public void A02(Object obj) {
        if (obj == null) {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
        if (((C1E1) this.A05.get()).A01()) {
            A00(this, obj);
        } else {
            ((InterfaceC88614Az) this.A0E.get()).Cpi(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A03(final Object obj) {
        C1UE c1ue;
        if (obj == null) {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
        C0M4 c0m4 = this.A05;
        if (!((C1E1) c0m4.get()).A01()) {
            ((InterfaceC88614Az) this.A0E.get()).A7r(obj);
            return;
        }
        C02M.A05("BusySignalHandler.startSignalInternal", 415674150);
        try {
            synchronized (this.A08) {
                WeakHashMap weakHashMap = this.A0D;
                boolean zIsEmpty = weakHashMap.isEmpty();
                C1UD c1ud = (C1UD) weakHashMap.get(obj);
                if (c1ud != null) {
                    C1UE c1ue2 = c1ud.A00;
                    ((Handler) this.A06.get()).removeCallbacks(c1ue2);
                    c1ue = c1ue2;
                } else {
                    c1ue = new Runnable(obj) { // from class: X.1UE
                        public static final String __redex_internal_original_name = "BusySignalHandler$SignalTimeoutCleanupRunnable";
                        public final WeakReference A00;

                        {
                            this.A00 = new WeakReference(obj);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            Object obj2 = this.A00.get();
                            if (obj2 != null) {
                                C30041Ly.A00(this.A01, obj2);
                            }
                        }
                    };
                }
                Handler handler = (Handler) this.A06.get();
                c0m4.get();
                handler.postDelayed(c1ue, 60000L);
                weakHashMap.put(obj, new C1UD(c1ue));
                if (zIsEmpty) {
                    Executor executor = (Executor) this.A04.get();
                    Runnable runnable = this.A01;
                    if (runnable == null) {
                        runnable = new Runnable() { // from class: X.1UF
                            public static final String __redex_internal_original_name = "BusySignalHandler$$ExternalSyntheticLambda1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C30041Ly c30041Ly = this.A00;
                                synchronized (c30041Ly.A07) {
                                    Iterator it = c30041Ly.A0B.keySet().iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC89904Hi) it.next()).BsI(true, false);
                                    }
                                }
                            }
                        };
                        this.A01 = runnable;
                    }
                    executor.execute(runnable);
                }
            }
            C02M.A00(-274896079);
        } catch (Throwable th) {
            C02M.A00(2084073738);
            throw th;
        }
    }

    public boolean A04() {
        boolean z;
        synchronized (this.A08) {
            z = !this.A0D.isEmpty();
        }
        return z;
    }
}
