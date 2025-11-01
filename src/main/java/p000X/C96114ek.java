package p000X;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.GraphQLQuery;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.traffic.ttrc.TrafficTtrcEventListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4ek */
/* loaded from: classes4.dex */
public final class C96114ek implements InterfaceC50849OfL {
    public List A01;
    public Executor A02;
    public final C0M4 A05 = new C271818c(65750);
    public final C0M4 A06 = new C271818c(131128);
    public final C0M4 A08 = new C271818c(98443);
    public final C0M4 A04 = C273518x.A00(131091);
    public final C0M4 A07 = new C271818c(49371);
    public final C0M4 A0A = new C271818c(147522);
    public final Set A0B = Collections.synchronizedSet(new HashSet());
    public final SparseArray A03 = new SparseArray();
    public final Deque A09 = new LinkedList();
    public List A00 = new ArrayList();

    public static int A00(C4N1 c4n1) {
        if (c4n1 != null) {
            return Arrays.hashCode(new Object[]{c4n1.A03, c4n1});
        }
        return 0;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.4ek) */
    public static synchronized Executor A01(C96114ek c96114ek) {
        Executor executorA00;
        synchronized (c96114ek) {
            executorA00 = c96114ek.A02;
            if (executorA00 == null) {
                executorA00 = AbstractC29461Jl.A00();
                c96114ek.A02 = executorA00;
            }
        }
        return executorA00;
    }

    public static void A02(C4N1 c4n1, C96114ek c96114ek, String str, long j) {
        int iA00 = A00(c4n1);
        C0M4 c0m4 = c96114ek.A06;
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerPoint(25821186, iA00, "onFetch", null, j, TimeUnit.MILLISECONDS);
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(25821186, iA00, "fetch_type", str);
    }

    public static void A03(C96114ek c96114ek, String str, int i, long j) {
        if (j > 0) {
            ((LightweightQuickPerformanceLogger) c96114ek.A06.get()).markerPoint(25821186, i, str, null, j, TimeUnit.MILLISECONDS);
        }
    }

    public void A04(final C4N1 c4n1) {
        synchronized (this) {
            Deque deque = this.A09;
            if (deque.contains(c4n1.A03())) {
                deque.remove(c4n1.A03());
                A01(this).execute(new Runnable() { // from class: X.6rX
                    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$6";

                    @Override // java.lang.Runnable
                    public void run() {
                        this.A08.get();
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C145986rb c145986rb = (C145986rb) C1C7.A04(C1BN.A06(interfaceC90234Iy), 49380);
                        String strA03 = c4n1.A03();
                        c145986rb.hashCode();
                        ConcurrentHashMap concurrentHashMap = c145986rb.A03;
                        List<Summary> list = (List) concurrentHashMap.get(strA03);
                        if (list == null || list.isEmpty()) {
                            return;
                        }
                        try {
                            for (Summary summary : list) {
                                GraphQLQuery graphQLQuery = summary.query;
                                if (graphQLQuery != null) {
                                    graphQLQuery.queryName();
                                }
                                C145986rb.A00(c145986rb, summary);
                            }
                            concurrentHashMap.remove(strA03);
                        } catch (Exception e) {
                            C18960nH.A0H("GraphQLAdaptivePrefetchManager", "Failed to send looper label ", e);
                        }
                    }
                });
            }
        }
    }

    public synchronized void A05(InterfaceC161557hJ interfaceC161557hJ) {
        List listA0t = this.A01;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            this.A01 = listA0t;
        }
        listA0t.add(interfaceC161557hJ);
    }

    public synchronized void A06(InterfaceC161557hJ interfaceC161557hJ) {
        List<InterfaceC161557hJ> list = this.A01;
        if (list != null) {
            this.A01 = AnonymousClass001.A0t();
            for (InterfaceC161557hJ interfaceC161557hJ2 : list) {
                if (interfaceC161557hJ2 != interfaceC161557hJ) {
                    this.A01.add(interfaceC161557hJ2);
                }
            }
        }
    }

    @Override // p000X.InterfaceC50849OfL
    public void ADy(C4N1 c4n1, final String str) {
        final int iA00 = A00(c4n1);
        final long jNow = ((C0Js) this.A05.get()).now();
        A01(this).execute(new Runnable() { // from class: X.86s
            public static final String __redex_internal_original_name = "QPLDataNavigationLogger$9";

            @Override // java.lang.Runnable
            public void run() {
                C96114ek c96114ek = this.A02;
                SparseArray sparseArray = c96114ek.A03;
                int i = iA00;
                sparseArray.remove(i);
                C0M4 c0m4 = c96114ek.A06;
                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(25821186, i, "PRODUCT_TAG", str);
                ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(25821186, i, (short) 4, jNow, TimeUnit.MILLISECONDS);
            }
        });
    }

    @Override // p000X.InterfaceC50849OfL
    public void AQK(C4N1 c4n1, String str) {
        A01(this).execute(new RunnableC36796HdQ(this, str, A00(c4n1), ((C0Js) this.A05.get()).now()));
    }

    @Override // p000X.InterfaceC44591KzB
    public void BzK(C4N1 c4n1, int i, int i2) {
        A01(this).execute(new KZ1(c4n1, this, i, i2, C18P.A0E(this.A05)));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x004a  */
    @Override // p000X.InterfaceC44591KzB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BzT(C4N1 c4n1, int i, boolean z) {
        String str;
        String strA00 = AbstractC36434HSp.A00(378);
        C0M4 c0m4 = this.A07;
        InterfaceC140006gt interfaceC140006gtA02 = ((C139996gs) c0m4.get()).A02(c4n1);
        if (interfaceC140006gtA02 != null) {
            interfaceC140006gtA02.markerPoint(strA00);
        }
        C139996gs c139996gs = (C139996gs) c0m4.get();
        if (i == 0) {
            str = z ? "late_fetch" : "parallel_fetch";
        } else if (i == 3) {
            str = "prefetch";
        }
        InterfaceC140006gt interfaceC140006gtA022 = c139996gs.A02(c4n1);
        if (interfaceC140006gtA022 != null) {
            interfaceC140006gtA022.Bia("fetch_type", str);
        }
        A01(this).execute(new KY3(c4n1, this, C18P.A0E(this.A05)));
    }

    @Override // p000X.InterfaceC50849OfL
    public void C01(C4N1 c4n1) {
        synchronized (this) {
            List list = this.A01;
            if (list == null) {
                return;
            }
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                InterfaceC161557hJ interfaceC161557hJ = (InterfaceC161557hJ) it.next();
                if (interfaceC161557hJ instanceof InterfaceC165407nu) {
                    ((InterfaceC165407nu) interfaceC161557hJ).CYk(c4n1);
                }
            }
        }
    }

    @Override // p000X.InterfaceC50849OfL
    public void C0f() {
        if (((C42411tf) this.A0A.get()).A00()) {
            synchronized (this) {
                List list = this.A01;
                if (list == null) {
                    return;
                }
                Iterator it = AnonymousClass001.A0v(list).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    @Override // p000X.InterfaceC50849OfL
    public void C0g() {
        if (((C42411tf) this.A0A.get()).A00()) {
            synchronized (this) {
                List list = this.A01;
                if (list == null) {
                    return;
                }
                Iterator it = AnonymousClass001.A0v(list).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    @Override // p000X.InterfaceC50849OfL
    public void C0h() {
        if (((C42411tf) this.A0A.get()).A00()) {
            synchronized (this) {
                List list = this.A01;
                if (list == null) {
                    return;
                }
                Iterator it = AnonymousClass001.A0v(list).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    @Override // p000X.InterfaceC50849OfL
    public void C0i() {
        if (((C42411tf) this.A0A.get()).A00()) {
            synchronized (this) {
                List list = this.A01;
                if (list == null) {
                    return;
                }
                Iterator it = AnonymousClass001.A0v(list).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    @Override // p000X.InterfaceC44591KzB
    public void CJA(C4N1 c4n1, int i) {
        A01(this).execute(new KY5(c4n1, this, i, C18P.A0E(this.A05)));
    }

    @Override // p000X.InterfaceC44591KzB
    public void CLc(C4N1 c4n1, int i) {
        A01(this).execute(new KY4(c4n1, this, i, C18P.A0E(this.A05)));
    }

    @Override // p000X.InterfaceC50849OfL
    public void CPC(C4N1 c4n1, int i) {
        C0M4 c0m4 = this.A07;
        InterfaceC140006gt interfaceC140006gtA02 = ((C139996gs) c0m4.get()).A02(c4n1);
        if (interfaceC140006gtA02 != null) {
            interfaceC140006gtA02.Bib("ui_render", true);
        }
        C139996gs c139996gs = (C139996gs) c0m4.get();
        String str = i == 1 ? "Pre_Render" : "Parallel_Render";
        String strA00 = AbstractC76793hO.A00(88);
        InterfaceC140006gt interfaceC140006gtA022 = c139996gs.A02(c4n1);
        if (interfaceC140006gtA022 != null) {
            interfaceC140006gtA022.Bia(strA00, str);
        }
    }

    @Override // p000X.InterfaceC44591KzB
    public void CVu(C4N1 c4n1, int i) {
        long jA0E = C18P.A0E(this.A05);
        C0M4 c0m4 = this.A08;
        long jA00 = AbstractC155977Tj.A00(jA0E, ((C81033pY) c0m4.get()).A05, ((C81033pY) c0m4.get()).A04);
        if (jA00 <= 0) {
            jA00 = jA0E;
        }
        A01(this).execute(new KZ0(c4n1, this, i, jA00, jA0E));
    }

    @Override // p000X.InterfaceC50849OfL
    public void CVz(C4N1 c4n1, String str) {
        String string;
        List list;
        Map map;
        synchronized (this) {
            Deque deque = this.A09;
            if (deque.contains(c4n1.A03())) {
                return;
            }
            deque.add(c4n1.A03());
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C0M4 c0m4 = this.A07;
            C139996gs c139996gs = (C139996gs) c0m4.get();
            int iA00 = C139996gs.A00(c4n1, "cold");
            C0M4 c0m42 = c139996gs.A04;
            c0m42.get();
            C4D5 c4d5A01 = C125205uu.A01(iA00);
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339223635493183L);
            Object objA02 = c4n1.A02("ttrc_use_existing_open_trace");
            if (objA02 instanceof Boolean) {
                zAc4 = AnonymousClass001.A1U(objA02);
            }
            if (c4d5A01 != null && !zAc4) {
                c4d5A01.Bia("TTRC_OVERRODE_BY", str);
                c4d5A01.Bia("TTRC_OVERRODE_BY_PROPS", c4n1.A03());
            }
            if (iA00 == 196685) {
                ((C145346qT) c139996gs.A03.get()).A00((InterfaceC164907mx) c139996gs.A02.get());
            }
            C0M4 c0m43 = c139996gs.A05;
            if (((TrafficTtrcEventListener) c0m43.get()).shouldAttachListener(iA00)) {
                ((C145346qT) c139996gs.A03.get()).A00((InterfaceC164907mx) c0m43.get());
            }
            Object objA022 = c4n1.A02("ttrc_qpl_join_id");
            if (!(objA022 instanceof UUID) || objA022 == null) {
                string = null;
            } else {
                Object objA023 = c4n1.A02("ttrc_qpl_join_id");
                if (!(objA023 instanceof UUID)) {
                    objA023 = null;
                }
                string = objA023.toString();
            }
            if (!zAc4 || c4d5A01 == null) {
                C125205uu c125205uu = (C125205uu) c0m42.get();
                c4d5A01 = C125205uu.A00(c125205uu, string, iA00, ((C0Js) c125205uu.A02.A00.get()).now(), true);
            }
            synchronized (c139996gs) {
                c139996gs.A00.A0C(iA00, c4d5A01);
            }
            c4d5A01.Bia("TTRC_CATEGORY", "cold");
            Object objA024 = c4n1.A02("ttrc_custom_annotations");
            if ((objA024 instanceof Map) && (map = (Map) objA024) != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    c4d5A01.Bia(AnonymousClass001.A0j(entryA13), entryA13.getValue().toString());
                }
            }
            Object objA025 = c4n1.A02("ttrc_custom_steps");
            if ((objA025 instanceof List) && (list = (List) objA025) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c4d5A01.A7e(AnonymousClass001.A0h(it));
                }
            }
            c4d5A01.Bia("TTRC_STARTED_AT", str);
            c4d5A01.BiZ("time_since_user_entered_app", ((C1GO) c139996gs.A01.get()).A0B());
            c4d5A01.A7e("UI_INITIAL_LOAD");
            c4n1.A02("DYNAMIC_TTRC");
            synchronized (this) {
                List list2 = this.A01;
                if (list2 != null) {
                    Iterator it2 = new ArrayList(list2).iterator();
                    while (it2.hasNext()) {
                        InterfaceC161557hJ interfaceC161557hJ = (InterfaceC161557hJ) it2.next();
                        if (interfaceC161557hJ instanceof InterfaceC165407nu) {
                            ((InterfaceC165407nu) interfaceC161557hJ).CYV(c4n1);
                        }
                    }
                }
            }
            InterfaceC140006gt interfaceC140006gtA02 = ((C139996gs) c0m4.get()).A02(c4n1);
            if (interfaceC140006gtA02 != null) {
                interfaceC140006gtA02.markerPoint("prepare_navigation");
            }
        }
    }

    @Override // p000X.InterfaceC44591KzB
    public void Cc5(C4N1 c4n1) {
        A01(this).execute(new KX4(c4n1, this, C18P.A0E(this.A05)));
    }

    @Override // p000X.InterfaceC50849OfL
    public void ClD(C4N1 c4n1) {
        final int iA00 = A00(c4n1);
        final long jNow = ((C0Js) this.A05.get()).now();
        A01(this).execute(new Runnable() { // from class: X.6ra
            public static final String __redex_internal_original_name = "QPLDataNavigationLogger$8";

            @Override // java.lang.Runnable
            public void run() {
                C96114ek c96114ek = this.A02;
                int i = iA00;
                long j = jNow;
                C96114ek.A03(c96114ek, "receiveAdditional", i, j);
                SparseArray sparseArray = c96114ek.A03;
                Set set = (Set) sparseArray.get(i);
                if (set == null || !set.isEmpty()) {
                    return;
                }
                sparseArray.remove(i);
                ((LightweightQuickPerformanceLogger) c96114ek.A06.get()).markerEnd(25821186, i, (short) 2, j, TimeUnit.MILLISECONDS);
            }
        });
    }

    @Override // p000X.InterfaceC50849OfL
    public void ClH(C4N1 c4n1, final String str) {
        final int iA00 = A00(c4n1);
        final boolean zAdd = this.A0B.add(str);
        final long jNow = ((C0Js) this.A05.get()).now();
        A01(this).execute(new Runnable() { // from class: X.6rW
            public static final String __redex_internal_original_name = "QPLDataNavigationLogger$7";

            @Override // java.lang.Runnable
            public void run() {
                C96114ek c96114ek = this.A02;
                C0M4 c0m4 = c96114ek.A06;
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m4.get();
                int i = iA00;
                lightweightQuickPerformanceLogger.markerAnnotate(25821186, i, "is_cold_start", zAdd);
                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(25821186, i, "PRODUCT_TAG", str);
                long j = jNow;
                C96114ek.A03(c96114ek, "receiveInitial", i, j);
                SparseArray sparseArray = c96114ek.A03;
                Set set = (Set) sparseArray.get(i);
                if (set == null || !set.isEmpty()) {
                    return;
                }
                sparseArray.remove(i);
                ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(25821186, i, (short) 2, j, TimeUnit.MILLISECONDS);
            }
        });
    }
}
