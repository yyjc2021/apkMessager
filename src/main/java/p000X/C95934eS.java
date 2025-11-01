package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95934eS implements C4H3 {
    public AbstractC152327Ap A00;
    public boolean A01;
    public boolean A02;
    public final Context A03;
    public final C06A A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final AbstractC44826L7i A0B;
    public final Object A0C;
    public final Object A0D;
    public final Deque A0E;
    public final Deque A0F;
    public final Deque A0G;
    public final Map A0H;
    public final Map A0I;
    public final AtomicReference A0J;
    public final C273418w A0K;

    public C95934eS(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A08 = C273518x.A00(131091);
        this.A0K = C273318u.A00(131270);
        this.A07 = C273518x.A00(98674);
        this.A06 = C273518x.A00(49157);
        this.A09 = C273518x.A00(131121);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0A = C273318u.A01(contextA00, 131739);
        this.A0C = new Object();
        this.A0D = new Object();
        this.A0I = new HashMap();
        this.A0H = new HashMap();
        this.A0F = new LinkedList();
        this.A0G = new LinkedList();
        this.A04 = new C06A(0);
        this.A0J = new AtomicReference(null);
        final FbUserSession fbUserSession2 = this.A05;
        this.A0B = new AbstractC44826L7i(fbUserSession2) { // from class: X.4ei
            @Override // p000X.AbstractC44826L7i
            public void A00(EnumC96134em enumC96134em, int i) {
                if (i != 0) {
                    C95934eS c95934eS = this;
                    synchronized (c95934eS.A0D) {
                        c95934eS.A0H.get(enumC96134em);
                    }
                }
            }
        };
        this.A0E = new LinkedList();
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A03 = contextA002;
        ((C29561Jx) C272118f.A01(67657)).A00(this);
    }

    public static final C5s1 A00(C95934eS c95934eS) {
        return (C5s1) c95934eS.A0K.A00.get();
    }

    public static final void A01(final C95934eS c95934eS) {
        ArrayList arrayList = new ArrayList();
        synchronized (c95934eS.A0C) {
            Deque deque = c95934eS.A0F;
            if (deque.isEmpty()) {
                return;
            }
            arrayList.addAll(deque);
            deque.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final AbstractC152327Ap abstractC152327Ap = (AbstractC152327Ap) it.next();
                C24750yX.A0G(abstractC152327Ap, 0);
                Context context = c95934eS.A03;
                final FbUserSession fbUserSession = c95934eS.A05;
                abstractC152327Ap.A00(context, fbUserSession);
                if (c95934eS.A05(abstractC152327Ap)) {
                    A04(c95934eS, abstractC152327Ap, "FINISHED");
                } else {
                    C5s1 c5s1A00 = A00(c95934eS);
                    c5s1A00.A04.incrementAndGet();
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c5s1A00.A00), C18M.A00(2016));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("preload_manager_id", c5s1A00.A02);
                        c62112rgA0A.A7f("surface_id", ((C120125lQ) abstractC152327Ap).A01);
                        c62112rgA0A.Beo();
                    }
                    C29551Jw c29551Jw = (C29551Jw) C273418w.A0D(c5s1A00.A01);
                    C120165lV c120165lVA00 = C29551Jw.A00(c29551Jw, abstractC152327Ap);
                    if (c120165lVA00 != null) {
                        c120165lVA00.A02 = ((C1GO) C273418w.A0D(c29551Jw.A03)).A0B();
                    }
                    final C120405lw c120405lw = (C120405lw) C273418w.A0D(c95934eS.A0A);
                    final InterfaceC162807jP interfaceC162807jP = new InterfaceC162807jP() { // from class: X.5s2
                        @Override // p000X.InterfaceC162807jP
                        public void CHV(int i) {
                            if (i == 3) {
                                C95934eS c95934eS2 = this.A00;
                                C5s1 c5s1A002 = C95934eS.A00(c95934eS2);
                                AbstractC152327Ap abstractC152327Ap2 = abstractC152327Ap;
                                C273418w.A0G(c5s1A002.A01);
                                c5s1A002.A04.decrementAndGet();
                                C95934eS.A04(c95934eS2, abstractC152327Ap2, "FAIL");
                                C120195lY c120195lYA00 = abstractC152327Ap2.A00(c95934eS2.A03, c95934eS2.A05);
                                if (AnonymousClass001.A0K().equals(c120195lYA00.A02("CLEAN_UP_DATA_FOR_FAILED_PREFETCH"))) {
                                    ((C120405lw) C273418w.A0D(c95934eS2.A0A)).A01(C24750yX.A07(c120195lYA00));
                                    return;
                                }
                                return;
                            }
                            if (i == 1) {
                                AbstractC152327Ap abstractC152327Ap3 = abstractC152327Ap;
                                C95934eS c95934eS3 = this.A00;
                                C95934eS.A02(c95934eS3, abstractC152327Ap3, "PREFETCHING");
                                C5s1 c5s1A003 = C95934eS.A00(c95934eS3);
                                c5s1A003.A04.decrementAndGet();
                                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c5s1A003.A00), C18M.A00(2017));
                                if (c62112rgA0A2.isSampled()) {
                                    c62112rgA0A2.A7f("preload_manager_id", c5s1A003.A02);
                                    C24750yX.A0F(abstractC152327Ap3);
                                    c62112rgA0A2.A7f("surface_id", ((C120125lQ) abstractC152327Ap3).A01);
                                    c62112rgA0A2.Beo();
                                }
                                C0M4 c0m4 = c5s1A003.A01.A00;
                                C29551Jw c29551Jw2 = (C29551Jw) c0m4.get();
                                C120165lV c120165lVA002 = C29551Jw.A00(c29551Jw2, abstractC152327Ap3);
                                if (c120165lVA002 != null) {
                                    c120165lVA002.A00 = ((C1GO) C273418w.A0D(c29551Jw2.A03)).A0B();
                                }
                                C29551Jw c29551Jw3 = (C29551Jw) c0m4.get();
                                C120165lV c120165lVA003 = C29551Jw.A00(c29551Jw3, abstractC152327Ap3);
                                if (c120165lVA003 != null) {
                                    c120165lVA003.A01 = C273418w.A01(c29551Jw3.A04);
                                }
                                c95934eS3.A06();
                            }
                        }
                    };
                    ListenableFuture listenableFutureA00 = C120405lw.A00(c120405lw, new Runnable() { // from class: X.5s3
                        public static final String __redex_internal_original_name = "PrewarmingExecutor$startPrefetch$prefetchJob$1";

                        @Override // java.lang.Runnable
                        public void run() {
                            C120405lw c120405lw2 = c120405lw;
                            FbUserSession fbUserSession2 = fbUserSession;
                            AbstractC152327Ap abstractC152327Ap2 = abstractC152327Ap;
                            InterfaceC162807jP interfaceC162807jP2 = interfaceC162807jP;
                            if (!((FbUserSessionImpl) fbUserSession2).A04) {
                                C84213vm c84213vm = AbstractC84203vl.A00;
                                Context context2 = (Context) C273418w.A0D(c120405lw2.A02);
                                C24750yX.A0F(abstractC152327Ap2);
                                C120195lY c120195lYA00 = abstractC152327Ap2.A00(context2, fbUserSession2);
                                if (!AbstractC84203vl.A0A(c120195lYA00) && AbstractC84203vl.A00.A04.A0C(c120195lYA00)) {
                                    C02M.A07("PrewarmingExecutor.performPrefetch[%s]", ((C120125lQ) abstractC152327Ap2).A01, 1305233278);
                                    long jLongValue = c120405lw2.A07.A01;
                                    Object objA02 = c120195lYA00.A02("PRENAV_DATA_TTL_MIILLI");
                                    if (objA02 != null || (objA02 = c120195lYA00.A02("DATA_TTL_MIILLI")) != null) {
                                        jLongValue = ((Number) objA02).longValue();
                                    }
                                    Object objA022 = c120195lYA00.A02(AbstractC76793hO.A00(338));
                                    try {
                                        if (objA022 == null || !Boolean.TRUE.equals(objA022)) {
                                            AbstractC84203vl.A09(context2, interfaceC162807jP2, c120195lYA00, jLongValue);
                                        } else {
                                            AbstractC84203vl.A06(context2, interfaceC162807jP2, c120195lYA00, jLongValue);
                                        }
                                        C02M.A00(669016417);
                                        return;
                                    } catch (Throwable th) {
                                        C02M.A00(1521711548);
                                        throw th;
                                    }
                                }
                            }
                            interfaceC162807jP2.CHV(3);
                        }
                    });
                    Deque deque2 = c95934eS.A0E;
                    synchronized (deque2) {
                        deque2.add(AbstractC93734aB.A1C(listenableFutureA00));
                    }
                }
            }
        }
    }

    public static final void A02(C95934eS c95934eS, AbstractC152327Ap abstractC152327Ap, String str) {
        synchronized (c95934eS.A0D) {
            C24750yX.A0G(abstractC152327Ap, 0);
            String strA0c = AnonymousClass001.A0c(abstractC152327Ap, c95934eS.A0I);
            if (strA0c == null) {
                strA0c = "UNSET";
            }
            if (strA0c.equals(str)) {
                A03(c95934eS, abstractC152327Ap, str);
            }
        }
    }

    public static final void A03(C95934eS c95934eS, AbstractC152327Ap abstractC152327Ap, String str) {
        String str2;
        C24750yX.A0G(abstractC152327Ap, 0);
        switch (str.hashCode()) {
            case -1384838526:
                if (str.equals("REGISTERED")) {
                    abstractC152327Ap.A00(c95934eS.A03, c95934eS.A05);
                    synchronized (c95934eS.A0C) {
                        c95934eS.A0F.add(abstractC152327Ap);
                    }
                    str2 = "PREFETCHING";
                    A04(c95934eS, abstractC152327Ap, str2);
                    return;
                }
                return;
            case -96906645:
                if (!str.equals("PREFETCHING")) {
                    return;
                }
                str2 = "FINISHED";
                A04(c95934eS, abstractC152327Ap, str2);
                return;
            case 72311625:
                if (str.equals(C18M.A00(820))) {
                    synchronized (c95934eS.A0C) {
                        if (c95934eS.A00 != abstractC152327Ap) {
                            return;
                        }
                        c95934eS.A00 = null;
                        str2 = "FINISHED";
                        A04(c95934eS, abstractC152327Ap, str2);
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    public static final void A04(C95934eS c95934eS, AbstractC152327Ap abstractC152327Ap, String str) {
        C24750yX.A0G(abstractC152327Ap, 0);
        synchronized (c95934eS.A0D) {
            c95934eS.A0I.put(abstractC152327Ap, str);
        }
    }

    private final boolean A05(AbstractC152327Ap abstractC152327Ap) {
        boolean zA1N;
        C120195lY c120195lYA00 = abstractC152327Ap.A00(this.A03, this.A05);
        synchronized (this.A0C) {
            zA1N = AnonymousClass001.A1N(this.A04.containsKey(c120195lYA00) ? 1 : 0);
        }
        return zA1N;
    }

    public final void A06() {
        Object obj;
        boolean z;
        final C03G c03g = new C03G();
        Object obj2 = this.A0C;
        synchronized (obj2) {
            obj = obj2;
            if (this.A00 == null) {
                Object objPoll = this.A0G.poll();
                c03g.element = objPoll;
                z = false;
                if (objPoll == null || A05((AbstractC152327Ap) objPoll)) {
                    this.A00 = null;
                    if (c03g.element != null) {
                        z = true;
                    }
                } else {
                    this.A00 = (AbstractC152327Ap) c03g.element;
                }
            }
        }
        Object obj3 = c03g.element;
        if (obj3 != null) {
            if (z) {
                A04(this, (AbstractC152327Ap) obj3, "FINISHED");
                return;
            }
            C5s1 c5s1A00 = A00(this);
            final FbUserSession fbUserSession = this.A05;
            AbstractC152327Ap abstractC152327Ap = (AbstractC152327Ap) c03g.element;
            C24750yX.A0G(abstractC152327Ap, 1);
            c5s1A00.A03.incrementAndGet();
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c5s1A00.A00), "preload_manager_prerender_start");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("preload_manager_id", c5s1A00.A02);
                c62112rgA0A.A7f("surface_id", ((C120125lQ) abstractC152327Ap).A01);
                c62112rgA0A.Beo();
            }
            C29551Jw c29551Jw = (C29551Jw) C273418w.A0D(c5s1A00.A01);
            C120165lV c120165lVA00 = C29551Jw.A00(c29551Jw, abstractC152327Ap);
            if (c120165lVA00 != null) {
                c120165lVA00.A05 = ((C1GO) C273418w.A0D(c29551Jw.A03)).A0B();
            }
            final C120405lw c120405lw = (C120405lw) C273418w.A0D(this.A0A);
            final AbstractC152327Ap abstractC152327Ap2 = (AbstractC152327Ap) c03g.element;
            final InterfaceC162807jP interfaceC162807jP = new InterfaceC162807jP() { // from class: X.3To
                @Override // p000X.InterfaceC162807jP
                public void CHV(int i) {
                    C95934eS c95934eS;
                    if (i == 4) {
                        c95934eS = this.A00;
                        C5s1 c5s1A002 = C95934eS.A00(c95934eS);
                        C03G c03g2 = c03g;
                        C273418w.A0G(c5s1A002.A01);
                        c5s1A002.A03.decrementAndGet();
                        AbstractC152327Ap abstractC152327Ap3 = (AbstractC152327Ap) c03g2.element;
                        C24750yX.A0G(abstractC152327Ap3, 0);
                        C95934eS.A04(c95934eS, abstractC152327Ap3, "FAIL");
                        synchronized (c95934eS.A0C) {
                            AbstractC152327Ap abstractC152327Ap4 = c95934eS.A00;
                            if (abstractC152327Ap4 != null && abstractC152327Ap4.equals(abstractC152327Ap3)) {
                                c95934eS.A00 = null;
                            }
                        }
                    } else {
                        if (i != 2) {
                            return;
                        }
                        C03G c03g3 = c03g;
                        AbstractC152327Ap abstractC152327Ap5 = (AbstractC152327Ap) c03g3.element;
                        c95934eS = this.A00;
                        C95934eS.A02(c95934eS, abstractC152327Ap5, "PRERENDERING");
                        C5s1 c5s1A003 = C95934eS.A00(c95934eS);
                        AbstractC152327Ap abstractC152327Ap6 = (AbstractC152327Ap) c03g3.element;
                        C24750yX.A0G(abstractC152327Ap6, 0);
                        c5s1A003.A03.decrementAndGet();
                        C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c5s1A003.A00), "preload_manager_prerender_success");
                        if (c62112rgA0A2.isSampled()) {
                            c62112rgA0A2.A7f("preload_manager_id", c5s1A003.A02);
                            c62112rgA0A2.A7f("surface_id", ((C120125lQ) abstractC152327Ap6).A01);
                            c62112rgA0A2.Beo();
                        }
                        C0M4 c0m4 = c5s1A003.A01.A00;
                        C29551Jw c29551Jw2 = (C29551Jw) c0m4.get();
                        C120165lV c120165lVA002 = C29551Jw.A00(c29551Jw2, abstractC152327Ap6);
                        if (c120165lVA002 != null) {
                            c120165lVA002.A03 = ((C1GO) C273418w.A0D(c29551Jw2.A03)).A0B();
                        }
                        C29551Jw c29551Jw3 = (C29551Jw) c0m4.get();
                        C120165lV c120165lVA003 = C29551Jw.A00(c29551Jw3, abstractC152327Ap6);
                        if (c120165lVA003 != null) {
                            c120165lVA003.A04 = C273418w.A01(c29551Jw3.A04);
                        }
                    }
                    c95934eS.A06();
                }
            };
            C24750yX.A0G(abstractC152327Ap2, 1);
            ListenableFuture listenableFutureA00 = C120405lw.A00(c120405lw, new Runnable() { // from class: X.3Zl
                public static final String __redex_internal_original_name = "PrewarmingExecutor$startPrerender$prerenderJob$1";

                @Override // java.lang.Runnable
                public void run() {
                    Context baseContext;
                    C120405lw c120405lw2 = c120405lw;
                    FbUserSession fbUserSession2 = fbUserSession;
                    InterfaceC162807jP interfaceC162807jP2 = interfaceC162807jP;
                    if (((FbUserSessionImpl) fbUserSession2).A04) {
                        return;
                    }
                    Activity activityA0C = ((C1GO) C273418w.A0D(c120405lw2.A00)).A0C();
                    if (activityA0C == null || activityA0C.isFinishing() || (baseContext = activityA0C.getBaseContext()) == null || baseContext.getApplicationContext() == null) {
                        activityA0C = null;
                    }
                    if (activityA0C == null) {
                        interfaceC162807jP2.CHV(4);
                    } else {
                        interfaceC162807jP2.CHV(4);
                        C273418w.A06(c120405lw2.A03).DBI("preload_manager", "Couldn't get SurfaceProps props for Preloadable which allowed prerendering.");
                    }
                }
            });
            Deque deque = this.A0E;
            synchronized (deque) {
                deque.add(AbstractC93734aB.A1C(listenableFutureA00));
                obj = deque;
            }
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        synchronized (this.A0D) {
            if (this.A02) {
                this.A01 = true;
                synchronized (this.A0C) {
                    this.A04.clear();
                }
                ((InterfaceC163807l5) C273418w.A0D(this.A07)).DH0(this.A0B);
            }
        }
    }
}
