package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.omnistore.Omnistore;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.N3u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48411N3u {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public InterfaceC76673fl A0C;

    public static void A00(C48411N3u c48411N3u, AtomicBoolean atomicBoolean) {
        C18N.A0V(c48411N3u.A09).markerEnd(9699338, atomicBoolean.get() ? (short) 3 : (short) 2);
        ((C48241Mxi) c48411N3u.A07.get()).A00("logout_complete_done");
        ((C467123s) C272118f.A01(65782)).A00(C18M.A00(210));
    }

    public void A01() {
        C0M4 c0m4 = this.A09;
        C18N.A0V(c0m4).markerStart(9699340);
        N1A n1a = (N1A) this.A03.get();
        Iterator itA0x = AbstractC44810L6p.A0x(new LP5(n1a, AbstractC44811L6q.A0Q(n1a.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception e) {
                AbstractC19000nL.A04("AuthLogoutCommonHelper", "Exception in before clear privacy critical keys operation", e);
            }
        }
        N1A n1a2 = (N1A) this.A03.get();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new LP7(n1a2, AbstractC44811L6q.A0Q(n1a2.A0q)));
        arrayListA0t.add(new LP8(n1a2, AbstractC44811L6q.A0Q(n1a2.A0n)));
        arrayListA0t.add(new LP9(n1a2, AbstractC44811L6q.A0Q(n1a2.A0y)));
        Iterator itA0x2 = AbstractC44810L6p.A0x(new LPA(n1a2, AbstractC44811L6q.A0Q(n1a2.A0d)), arrayListA0t);
        boolean z = false;
        while (itA0x2.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x2).run();
            } catch (Exception e2) {
                ((NFx) this.A01.get()).A01(null, e2, C0RG.A0j);
                C18N.A0V(c0m4).markerAnnotate(9699340, "logout_error", e2.getMessage());
                z = true;
            }
        }
        N1A n1a3 = (N1A) this.A03.get();
        Iterator itA0x3 = AbstractC44810L6p.A0x(new LP6(n1a3, AbstractC44811L6q.A0Q(n1a3.A03)), AnonymousClass001.A0t());
        while (itA0x3.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x3).run();
            } catch (Exception e3) {
                AbstractC19000nL.A04("AuthLogoutCommonHelper", "Exception in after clear privacy critical keys operation", e3);
            }
        }
        C18N.A0V(c0m4).markerEnd(9699340, z ? (short) 3 : (short) 2);
    }

    public void A02() {
        C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
        C1Ei c1Ei = (C1Ei) C272118f.A01(16479);
        C28231Dh.A01(this.A00, 66973);
        c60192oE.exitLameDuckMode();
        synchronized (c1Ei) {
            c1Ei.A00 = false;
        }
        C1OB.A0J = new ReentrantReadWriteLock();
    }

    public void A03(C48087MtP c48087MtP) {
        try {
            NEY ney = (NEY) this.A06.get();
            List list = c48087MtP.A02;
            ney.A01(list);
            list.clear();
            C18N.A0V(this.A09).markerEnd(9699330, (short) 2);
        } catch (RuntimeException e) {
            C0M4 c0m4 = this.A09;
            C18N.A0V(c0m4).markerAnnotate(9699330, "logout_error", e.getMessage());
            AbstractC44813L6s.A12(c0m4, 9699330);
        }
    }

    public void A04(final C48087MtP c48087MtP, final FbUserSession fbUserSession, final boolean z) {
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        short s;
        AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
        C0M4 c0m4 = this.A09;
        C18N.A0V(c0m4).markerStart(9699342);
        AtomicBoolean atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
        final N1A n1a = (N1A) this.A03.get();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        final AtomicInteger atomicInteger = new AtomicInteger(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        Class clsA0Q = AbstractC44811L6q.A0Q(n1a.A0M);
        C0M4 c0m42 = n1a.A0u;
        arrayListA0t.add(new C45140LQg(n1a, C18N.A0W(c0m42), clsA0Q, atomicInteger, atomicInteger, z));
        arrayListA0t.add(new C45141LQh(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0q), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new C45142LQi(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0b), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new LQ6(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0i), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new LQ7(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0l), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new LQ8(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0a), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new LQ9(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0L), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new LQA(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0J), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new LQB(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0Q), atomicInteger, atomicInteger, z));
        arrayListA0t.add(new LQC(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A0N), atomicInteger, atomicInteger, z));
        final Class clsA0Q2 = AbstractC44811L6q.A0Q(n1a.A12);
        final QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m42);
        arrayListA0t.add(new OGL(quickPerformanceLoggerA0W, clsA0Q2, atomicInteger) { // from class: X.30U
            public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$107";

            /* JADX WARN: Removed duplicated region for block: B:26:0x0072 A[Catch: all -> 0x0074, DONT_GENERATE, TryCatch #0 {, blocks: (B:15:0x0048, B:17:0x004c, B:20:0x005a, B:21:0x005c, B:23:0x0060, B:26:0x0072, B:25:0x0069, B:19:0x0051), top: B:34:0x0048, inners: #1, #3 }] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // p000X.OGL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A01() {
                N1A n1a2 = n1a;
                QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(n1a2.A0u);
                int i = atomicInteger.get();
                boolean z2 = z;
                quickPerformanceLoggerA0V2.markerAnnotate(9699343, i, "isProfileSwitch", z2);
                C58632jz c58632jz = (C58632jz) n1a2.A12.get();
                synchronized (c58632jz) {
                    c58632jz.A04 = false;
                }
                Iterator it = C58632jz.A00(c58632jz).iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC59602n9) it.next()).CIH();
                    } catch (Throwable th) {
                        c58632jz.A05.softReport("SynchronousOmnistoreWrapper_delete_ComponentThrew", th);
                    }
                }
                synchronized (c58632jz) {
                    Omnistore omnistore = c58632jz.A00;
                    if (omnistore != null) {
                        try {
                            omnistore.close();
                        } catch (IOException e) {
                            C18960nH.A08(C58632jz.class, "Error while closing omnistore", e, new Object[0]);
                        }
                        c58632jz.A00 = null;
                        c58632jz.A03 = false;
                        if (z2) {
                            try {
                                c58632jz.A08.A00.A01();
                            } catch (C79523ml e2) {
                                C18960nH.A08(C58632jz.class, "Missing viewer context when deleting Omnistore", e2, new Object[0]);
                            }
                        }
                    } else {
                        c58632jz.A03 = false;
                        if (z2) {
                        }
                    }
                }
            }
        });
        arrayListA0t.add(new LQD(n1a, C18N.A0W(c0m42), AbstractC44811L6q.A0Q(n1a.A16), atomicInteger, atomicInteger, z));
        final Class clsA0Q3 = AbstractC44811L6q.A0Q(n1a.A15);
        final QuickPerformanceLogger quickPerformanceLoggerA0W2 = C18N.A0W(c0m42);
        Iterator itA0x = AbstractC44810L6p.A0x(new OGL(quickPerformanceLoggerA0W2, clsA0Q3, atomicInteger) { // from class: X.30V
            public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$109";

            @Override // p000X.OGL
            public void A01() {
                boolean z2;
                N1A n1a2 = n1a;
                C18N.A0V(n1a2.A0u).markerAnnotate(9699343, atomicInteger.get(), "isProfileSwitch", z);
                C3HZ c3hz = (C3HZ) n1a2.A15.get();
                if (C01l.A06()) {
                    ((AbstractC24970zY) c3hz.A01.get()).A05("TraceCleaner", "clearUserData()");
                    ((C70903Nz) c3hz.A00.get()).A06 = null;
                    C01l c01lA00 = C01l.A00();
                    c01lA00.A09(new C054901e());
                    C055401p c055401p = C055401p.A0C;
                    if (c055401p != null) {
                        for (TraceContext traceContext : c055401p.A0B()) {
                            C055401p.A07(c055401p, traceContext.A0B, traceContext.A01, 0, 9, traceContext.A05);
                        }
                    }
                    synchronized (c01lA00) {
                        C055101i c055101i = c01lA00.A03;
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        arrayListA0t2.addAll(C055101i.A00(c055101i, c055101i.A06));
                        arrayListA0t2.addAll(C055101i.A00(c055101i, c055101i.A05));
                        arrayListA0t2.addAll(C055101i.A00(c055101i, c055101i.A03));
                        arrayListA0t2.addAll(C055101i.A00(c055101i, c055101i.A04));
                        Iterator it = arrayListA0t2.iterator();
                        z2 = true;
                        while (it.hasNext()) {
                            File file = (File) it.next();
                            if (file.exists() && !file.delete()) {
                                c055101i.A02.A02++;
                                z2 = false;
                            }
                        }
                    }
                    if (z2) {
                        return;
                    }
                    C18960nH.A0F("ProfiloTraceCleaner", "Could not clear config or traces!");
                }
            }
        }, arrayListA0t);
        while (itA0x.hasNext()) {
            c48087MtP.A02.add(((ExecutorService) this.A0B.get()).submit(new OEQ(this, AbstractC44810L6p.A0g(itA0x), atomicBooleanA1K2, 9699342)));
        }
        boolean z2 = atomicBooleanA1K2.get();
        if (z) {
            C0M4 c0m43 = this.A08;
            if (((C84003vK) c0m43.get()).A00) {
                final NLW nlw = (NLW) C272118f.A01(131500);
                Runnable runnable = new Runnable() { // from class: X.OCx
                    public static final String __redex_internal_original_name = "AuthLogoutCommonHelper$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        nlw.A01(c48087MtP, fbUserSession, true);
                    }
                };
                if (((C84003vK) c0m43.get()).A03) {
                    A05(runnable, atomicBooleanA1K, 9699342);
                } else {
                    c48087MtP.A02.add(((ExecutorService) this.A0B.get()).submit(new OEQ(this, runnable, atomicBooleanA1K, 9699342)));
                }
            }
            if (((C84003vK) c0m43.get()).A02) {
                final NLW nlw2 = (NLW) C272118f.A01(131500);
                A05(new Runnable() { // from class: X.OA5
                    public static final String __redex_internal_original_name = "AuthLogoutCommonHelper$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        nlw2.A01(null, fbUserSession, true);
                    }
                }, atomicBooleanA1K, 9699342);
            }
        }
        if (atomicBooleanA1K.get() || z2) {
            quickPerformanceLoggerA0V = C18N.A0V(c0m4);
            s = 3;
        } else {
            quickPerformanceLoggerA0V = C18N.A0V(c0m4);
            s = 2;
        }
        quickPerformanceLoggerA0V.markerEnd(9699342, s);
    }

    public /* synthetic */ void A05(Runnable runnable, AtomicBoolean atomicBoolean, int i) {
        try {
            runnable.run();
        } catch (Exception e) {
            atomicBoolean.set(true);
            C18N.A0V(this.A09).markerAnnotate(i, "logout_error", e.getMessage());
            ((NFx) this.A01.get()).A01(null, e, C0RG.A0u);
        }
    }

    public void A06(boolean z) {
        N1A n1a = (N1A) this.A03.get();
        Iterator itA0x = AbstractC44810L6p.A0x(new LPB(n1a, AbstractC44811L6q.A0Q(n1a.A03)), AnonymousClass001.A0t());
        while (itA0x.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x).run();
            } catch (Exception e) {
                AbstractC19000nL.A04("AuthLogoutCommonHelper", "Exception in before unregister push tokens operation", e);
            }
        }
        C0M4 c0m4 = this.A09;
        C18N.A0V(c0m4).markerStart(9699332);
        N1A n1a2 = (N1A) this.A03.get();
        Iterator itA0x2 = AbstractC44810L6p.A0x(new LPX(n1a2, AbstractC44811L6q.A0Q(n1a2.A0t), z), AnonymousClass001.A0t());
        while (itA0x2.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x2).run();
            } catch (Exception e2) {
                ((NFx) this.A01.get()).A01(null, e2, C0RG.A0Y);
                AbstractC19000nL.A04("AuthLogoutCommonHelper", "Exception in unregister push token operation", e2);
            }
        }
        N1A n1a3 = (N1A) this.A03.get();
        Iterator itA0x3 = AbstractC44810L6p.A0x(new LPC(n1a3, AbstractC44811L6q.A0Q(n1a3.A03)), AnonymousClass001.A0t());
        while (itA0x3.hasNext()) {
            try {
                AbstractC44810L6p.A0g(itA0x3).run();
            } catch (Exception e3) {
                AbstractC19000nL.A04("AuthLogoutCommonHelper", "Exception in after unregister push tokens operation", e3);
            }
        }
        C18N.A0V(c0m4).markerEnd(9699332, (short) 2);
    }
}
