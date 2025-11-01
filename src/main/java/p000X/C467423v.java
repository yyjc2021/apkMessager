package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.Semaphore;

/* renamed from: X.23v */
/* loaded from: classes2.dex */
public final class C467423v {
    public final C0M4 A05;
    public final C0M4 A07;
    public final C467723y A08;
    public final C0M4 A09 = new C271818c(16729);
    public final C0M4 A06 = new C271818c(16727);
    public LinkedBlockingDeque A01 = new LinkedBlockingDeque();
    public ArrayList A00 = new ArrayList();
    public Semaphore A02 = new Semaphore(3);
    public final C467523w A03 = new C467523w(this);
    public final C467623x A04 = new C467623x(this);

    public C467423v() {
        C271918d c271918d = new C271918d(16716);
        this.A05 = c271918d;
        C271918d c271918d2 = new C271918d(16718);
        this.A07 = c271918d2;
        C467723y c467723y = new C467723y();
        this.A08 = c467723y;
        this.A00.add(c467723y);
        c467723y.A00 = this.A04;
        C3CU c3cu = (C3CU) c271918d.get();
        this.A00.add(c3cu);
        c3cu.A00 = this.A04;
        C3CU c3cu2 = (C3CU) c271918d2.get();
        this.A00.add(c3cu2);
        c3cu2.A00 = this.A04;
    }

    public static void A00(C467423v c467423v) {
        boolean z;
        while (true) {
            AnonymousClass258 anonymousClass258 = (AnonymousClass258) c467423v.A01.poll();
            if (anonymousClass258 == null) {
                Semaphore semaphore = c467423v.A02;
                semaphore.release();
                semaphore.availablePermits();
                return;
            }
            C470024w c470024w = anonymousClass258.A00;
            if (!c470024w.isCancelled()) {
                Iterator it = c467423v.A00.iterator();
                while (it.hasNext()) {
                    if (!((C3CU) it.next()).A00(anonymousClass258)) {
                        break;
                    }
                }
                synchronized (c470024w) {
                    if (c470024w.isCancelled()) {
                        z = false;
                    } else {
                        C25F c25f = new C25F(c467423v, anonymousClass258.A01);
                        C25H c25h = (C25H) c467423v.A09.get();
                        EnumSet enumSet = c25f.A00.A06;
                        boolean zContains = enumSet.contains(AnonymousClass244.A0B);
                        boolean zContains2 = enumSet.contains(AnonymousClass244.A0D);
                        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) (zContains ? zContains2 ? c25h.A01 : c25h.A00 : zContains2 ? c25h.A03 : c25h.A02).get()).submit(c25f);
                        if (c470024w.A02) {
                            C18960nH.A0G("OrchestrationFuture", "Weird! setFutureFromExecutor was called, but job was already cancelled. shouldn't happen");
                            listenableFutureSubmit.cancel(true);
                        } else {
                            if (listenableFutureSubmit == null) {
                                Preconditions.checkNotNull(listenableFutureSubmit);
                                throw C0RU.createAndThrow();
                            }
                            c470024w.A05 = listenableFutureSubmit;
                            c470024w.A05.addListener(new Runnable() { // from class: X.25O
                                public static final String __redex_internal_original_name = "OrchestrationFuture$1";

                                public C25O() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    C470024w c470024w2 = c470024w;
                                    C467523w c467523w = c470024w2.A00;
                                    if (c467523w != null) {
                                        C469424q c469424q = c470024w2.A01;
                                        c470024w2.isCancelled();
                                        C467423v c467423v2 = c467523w.A00;
                                        ((AnonymousClass240) ((C467823z) c467423v2.A05.get()).A01.get()).A00(c469424q.A00);
                                        C467423v.A00(c467423v2);
                                    }
                                    synchronized (c470024w2) {
                                        c470024w2.A04.countDown();
                                        c470024w2.A03.A01();
                                    }
                                }
                            }, C1E5.A01);
                        }
                        z = true;
                    }
                }
                if (z) {
                    return;
                }
                A00(c467423v);
                return;
            }
        }
    }

    public void A01() {
        while (true) {
            Semaphore semaphore = this.A02;
            if (semaphore.availablePermits() <= 0 || this.A01.isEmpty()) {
                return;
            }
            if (semaphore.tryAcquire()) {
                A00(this);
            }
        }
    }
}
