package p000X;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.facebook.orca.R;
import com.facebook.pando.IPandoGraphQLService;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.TreeJNI;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HYP implements InterfaceC44486KxS {
    public static final Handler A0P = AnonymousClass001.A09();
    public int A00;
    public C36903HfD A01;
    public C36604HaF A02;
    public InterfaceC44372Kva A03;
    public C36651Hb0 A05;
    public HTZ A06;
    public C41973Jsq A07;
    public HYD A09;
    public final C36704Hbr A0E;
    public volatile boolean A0O;
    public final C40704JOx A0D = new C40704JOx();
    public HYN A04 = new HYN();
    public Map A08 = Collections.emptyMap();
    public final List A0I = AnonymousClass001.A0t();
    public final Map A0L = AnonymousClass001.A0w();
    public final Map A0K = AnonymousClass001.A0w();
    public final List A0J = AnonymousClass001.A0t();
    public final List A0F = AnonymousClass001.A0t();
    public final List A0G = AnonymousClass001.A0t();
    public final List A0H = AnonymousClass001.A0t();
    public WeakReference A0A = AbstractC93734aB.A1C(null);
    public final Runnable A0N = new HYQ(this);
    public boolean A0C = false;
    public boolean A0B = false;
    public final Object A0M = AnonymousClass001.A0S();

    public HYP(HYD hyd, C36704Hbr c36704Hbr) {
        this.A06 = hyd.A02;
        this.A09 = hyd;
        this.A0E = c36704Hbr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    private Pair A00(List list) {
        Pair pairA0e;
        HYC hyc;
        boolean z;
        ArrayList arrayListA1T;
        Object objAt8;
        Runnable runnableAH2;
        List list2;
        C17700kr<C36815Hdj> c17700kr = null;
        List<C36905HfF> listA0m = null;
        AbstractC40851qU.A01("Bloks ProcessResources");
        try {
            LinkedList linkedList = new LinkedList(list);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C118825ig c118825ig = (C118825ig) this.A0A.get();
            if (c118825ig == null) {
                pairA0e = AbstractC36435HSq.A0e(false, AnonymousClass001.A0t());
            } else {
                HYN hyn = this.A04;
                while (!linkedList.isEmpty()) {
                    HYD hyd = (HYD) linkedList.poll();
                    if (hyd != null && (hyc = hyd.A01) != null) {
                        HTZ htz = hyd.A02;
                        HYN hynA05 = this.A04.A05(hyc.A06);
                        this.A04 = hynA05;
                        HYN hynA00 = hynA05.A00(hyc.A00);
                        this.A04 = hynA00;
                        HYN hynA01 = hynA00.A01(hyc.A03);
                        this.A04 = hynA01;
                        HYN hynA06 = hynA01.A06(hyc.A07);
                        this.A04 = hynA06;
                        this.A04 = hynA06.A02(hyc.A04);
                        String strA00 = (htz == null || (list2 = htz.A0A) == null) ? null : AbstractC36694Hbh.A00(C0RG.A00, list2);
                        for (C36526HXd c36526HXd : hyc.A05) {
                            String str = c36526HXd.A01;
                            String strA01 = c36526HXd.A00.booleanValue() ? AbstractC36694Hbh.A01(str, strA00) : str;
                            if (!this.A04.A08.containsKey(str)) {
                                this.A04 = this.A04.A03(Collections.singletonMap(str, c36526HXd));
                            }
                            if (!this.A04.A09.containsKey(strA01)) {
                                C36624HaZ c36624HaZ = new C36624HaZ(null, c118825ig, null, this.A04, null, null, C44871L9k.A01, HYL.A03(c118825ig), null, C0RG.A0C, (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0247), null, htz != null ? htz.A0A : null, null, null, false);
                                String str2 = c36526HXd.A02;
                                InterfaceC44485KxR interfaceC44485KxRA05 = HYL.A05(c118825ig, str2);
                                C36713Hc1 c36713Hc1A00 = HYL.A00(c118825ig, str2);
                                if (interfaceC44485KxRA05 != null) {
                                    InterfaceC44484KxQ interfaceC44484KxQ = interfaceC44485KxRA05.D73(c36624HaZ, null, c36526HXd.A03).A00;
                                    objAt8 = interfaceC44484KxQ.At8();
                                    runnableAH2 = interfaceC44484KxQ.AH2(c118825ig, this, strA01);
                                } else {
                                    if (c36713Hc1A00 == null) {
                                        throw AbstractC10760Rg.A06("Missing variable module with type: ", str2);
                                    }
                                    C40175J3p c40175J3pA01 = c36713Hc1A00.A01(c118825ig, c36624HaZ, this, c36526HXd);
                                    objAt8 = c40175J3pA01.A00;
                                    runnableAH2 = c40175J3pA01.A01;
                                }
                                this.A02.A01(runnableAH2);
                                this.A04 = this.A04.A07(Collections.singletonMap(strA01, objAt8));
                            }
                        }
                        C36624HaZ c36624HaZ2 = new C36624HaZ(null, c118825ig, null, this.A04, null, null, C44871L9k.A01, HYL.A03(c118825ig), null, C0RG.A0N, (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0247), null, htz != null ? htz.A0A : null, null, null, false);
                        List<C37000Hgp> list3 = hyc.A01;
                        if (list3 == null || list3.isEmpty()) {
                            z = false;
                            c17700kr = c17700kr;
                        } else {
                            AbstractC40851qU.A01("Initialize BloksComponentQueryManager");
                            if (this.A01 == null) {
                                C36738HcQ c36738HcQ = (C36738HcQ) c118825ig.A00(R.id._name_removed__res_0x7f0b0237);
                                if (c36738HcQ == null) {
                                    throw AnonymousClass001.A0T("Attempting to process async components but missing component query store");
                                }
                                this.A01 = new C36903HfD(this.A02, this, c36738HcQ);
                            }
                            AbstractC40851qU.A00();
                            AbstractC40851qU.A01("Bloks Setup AsyncComponentQueries");
                            C36903HfD c36903HfD = this.A01;
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            ?? A0t = 0;
                            for (C37000Hgp c37000Hgp : list3) {
                                String str3 = (String) AbstractC36987Hgb.A00(c36624HaZ2, c37000Hgp.A00, "appId");
                                if (str3 != null) {
                                    Map mapA0E = (Map) AbstractC36987Hgb.A00(c36624HaZ2, c37000Hgp.A03, "params");
                                    if (mapA0E == null) {
                                        mapA0E = C05A.A0E();
                                    }
                                    Long l = (Long) AbstractC36987Hgb.A00(c36624HaZ2, c37000Hgp.A01, "cacheTtlSeconds");
                                    if (l != null) {
                                        AbstractC40088J0c abstractC40088J0cA02 = c36903HfD.A02.A02(new C36876Hel(LEF.A02, new C36878Hen(l.longValue()), str3, mapA0E), new C36486HVd(0, c37000Hgp, c36624HaZ2, c36903HfD), c37000Hgp.A07);
                                        if (abstractC40088J0cA02 instanceof C37002Hgr) {
                                            c36903HfD.A00.A01(((C37002Hgr) abstractC40088J0cA02).A00);
                                            A0t = A0t;
                                            if (A0t == 0) {
                                                A0t = AnonymousClass001.A0t();
                                            }
                                            A0t.add(new C36815Hdj(AbstractC10760Rg.A0Z("query_info_", c37000Hgp.A04), null));
                                        } else {
                                            if (!(abstractC40088J0cA02 instanceof C39366Inn)) {
                                                throw C18N.A16();
                                            }
                                            AbstractC22356AkH.A1V(c37000Hgp, ((C39366Inn) abstractC40088J0cA02).A00, arrayListA0t2);
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            synchronized (c36903HfD.A03) {
                                try {
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t2);
                                    Iterator it = arrayListA0t2.iterator();
                                    while (it.hasNext()) {
                                        C03R c03rA12 = AbstractC22353AkE.A12(it);
                                        arrayListA1R.add(C36903HfD.A00(c36903HfD, c36624HaZ2, (AbstractC36886Hev) c03rA12.second, (C37000Hgp) c03rA12.first, C0RG.A00));
                                    }
                                    arrayListA1T = AnonymousClass177.A1T(arrayListA1R);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            listA0m = AbstractC12100Xa.A0m(arrayListA1T);
                            C17700kr c17700kr2 = A0t;
                            if (A0t == 0) {
                                c17700kr2 = C17700kr.A00;
                            }
                            z = true;
                            AbstractC40851qU.A00();
                            c17700kr = c17700kr2;
                        }
                        if (z) {
                            for (C36905HfF c36905HfF : listA0m) {
                                C36916HfQ c36916HfQ = c36905HfF.A01;
                                C36815Hdj c36815Hdj = c36905HfF.A00;
                                if (c36916HfQ != null) {
                                    linkedList.add(c36916HfQ.A00);
                                    AbstractC36437HSs.A1X(c36916HfQ.A01, c36916HfQ.A02, arrayListA0t);
                                }
                                this.A04 = this.A04.A07(C18O.A0x(c36815Hdj.A01, c36815Hdj.A00));
                            }
                            if (c17700kr != null) {
                                for (C36815Hdj c36815Hdj2 : c17700kr) {
                                    this.A04 = this.A04.A07(C18O.A0x(c36815Hdj2.A01, c36815Hdj2.A00));
                                }
                            }
                        }
                    }
                }
                pairA0e = AbstractC36435HSq.A0e(Boolean.valueOf(this.A04 != hyn), arrayListA0t);
            }
            return pairA0e;
        } catch (Throwable th2) {
            throw th2;
        } finally {
            AbstractC40851qU.A00();
        }
    }

    @NeverInline
    public static HTZ A01(HYP hyp, List list) {
        AbstractC40851qU.A01("Bloks SnapshotComponent");
        HTZ htzA00 = hyp.A06;
        try {
            if (!list.isEmpty()) {
                htzA00 = AbstractC36696Hbj.A00(null, new C36906HfG(list), htzA00);
            }
            return htzA00;
        } finally {
            AbstractC40851qU.A00();
        }
    }

    public static void A02(HYP hyp) {
        synchronized (hyp.A0M) {
            if (!hyp.A0C) {
                hyp.A0B = true;
                return;
            }
            Handler handler = A0P;
            Runnable runnable = hyp.A0N;
            handler.removeCallbacks(runnable);
            handler.post(runnable);
        }
    }

    public static void A03(HYP hyp, C36815Hdj c36815Hdj) {
        C2IO.A02("Tree operations are only supported from the UI Thread");
        Map mapA0x = C18O.A0x(c36815Hdj.A01, c36815Hdj.A00);
        hyp.A04 = hyp.A04.A07(mapA0x);
        hyp.A08.putAll(mapA0x);
    }

    public static void A04(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            A0P.post(runnable);
        }
    }

    public C36611HaM A05(C118825ig c118825ig, InterfaceC44372Kva interfaceC44372Kva, Map map) {
        HYN hyn = this.A04;
        if (!map.isEmpty() || !hyn.A04.isEmpty()) {
            hyn = new HYN(hyn.A00, hyn.A01, hyn.A08, hyn.A05, hyn.A09, map, hyn.A03, hyn.A06, hyn.A07, hyn.A02);
        }
        this.A04 = hyn;
        this.A02 = new C36604HaF(c118825ig.A00);
        this.A0A = AbstractC93734aB.A1C(c118825ig);
        this.A03 = interfaceC44372Kva;
        Pair pairA00 = A00(Collections.singletonList(this.A09));
        this.A09 = null;
        Map mapEmptyMap = (Map) c118825ig.A01.get(R.id._name_removed__res_0x7f0b023e);
        if (mapEmptyMap == null) {
            mapEmptyMap = Collections.emptyMap();
        }
        HashMap map2 = new HashMap(mapEmptyMap.size());
        Iterator itA12 = AnonymousClass001.A12(mapEmptyMap);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            C36619HaU c36619HaUBEX = ((InterfaceC44485KxR) entry.getValue()).BEX(this);
            map2.put(entry.getKey(), c36619HaUBEX != null ? c36619HaUBEX.A00 : null);
            if (c36619HaUBEX != null) {
                this.A02.A01(c36619HaUBEX.A01);
            }
        }
        this.A04 = this.A04.A04(map2);
        if (!((List) pairA00.second).isEmpty()) {
            this.A06 = A01(this, (List) pairA00.second);
        }
        if (HYL.A0A(c118825ig)) {
            HTZ htz = this.A06;
            C40704JOx c40704JOx = this.A0D;
            C24750yX.A0I(htz, c40704JOx);
            C24750yX.A0D(C36704Hbr.A00);
            try {
                AbstractC36438HSt.A1V("setCommitContainer");
                C36538HXr c36538HXr = HYU.A01;
                Integer num = (Integer) c36538HXr.A01();
                try {
                    c36538HXr.A02(AbstractC22354AkF.A0s());
                    HTZ htzA00 = AbstractC36696Hbj.A00(null, new C39356Ind(c40704JOx, htz), htz);
                    C24750yX.A0C(htzA00);
                    c36538HXr.A02(num);
                    AbstractC36438HSt.A11();
                    this.A06 = htzA00;
                } catch (Throwable th) {
                    c36538HXr.A02(num);
                    throw th;
                }
            } catch (Throwable th2) {
                AbstractC36438HSt.A11();
                throw th2;
            }
        }
        synchronized (this.A0M) {
            this.A0C = true;
            if (this.A0B) {
                A02(this);
            }
        }
        return new C36611HaM(this.A04, this.A05, this.A06);
    }

    public HYN A06() {
        C2IO.A02("Tree resources can only be read from the UI Thread");
        HYN hyn = this.A04;
        Map map = this.A08;
        if (map == null) {
            return hyn;
        }
        Map map2 = hyn.A08;
        Map map3 = hyn.A05;
        Map map4 = hyn.A04;
        Map map5 = hyn.A03;
        return new HYN(hyn.A00, hyn.A01, map2, map3, map, map4, map5, hyn.A06, hyn.A07, hyn.A02);
    }

    public Map A07() {
        HashMap map;
        if (!C2IO.A03()) {
            throw AnonymousClass001.A0T("Expanded Variables can only be read from the UI Thread");
        }
        C41973Jsq c41973Jsq = this.A07;
        if (c41973Jsq == null) {
            C36651Hb0 c36651Hb0 = this.A05;
            return c36651Hb0 != null ? c36651Hb0.A07 : Collections.emptyMap();
        }
        JA7 ja7 = c41973Jsq.A02;
        Map map2 = ja7 instanceof C39382Io3 ? ((C39382Io3) ja7).A02 : ((C39381Io2) ja7).A02;
        synchronized (map2) {
            map = new HashMap(map2);
        }
        return map;
    }

    public void A08() {
        boolean zA1U;
        if (this.A0O) {
            return;
        }
        C2IO.A02("Tree operations are only supported from the UI Thread");
        Map map = this.A0L;
        if (map.isEmpty()) {
            zA1U = false;
        } else {
            this.A04 = this.A04.A07(map);
            map.clear();
            zA1U = true;
        }
        Map map2 = this.A0K;
        if (!map2.isEmpty()) {
            this.A04 = this.A04.A04(map2);
        }
        List list = this.A0J;
        if (!list.isEmpty()) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            list.clear();
            Pair pairA00 = A00(arrayListA0v);
            zA1U |= AnonymousClass001.A1U(pairA00.first);
            this.A0I.addAll((Collection) pairA00.second);
        }
        AbstractC40851qU.A01("Bloks ModelMutation");
        List list2 = this.A0I;
        HTZ htzA01 = A01(this, list2);
        boolean z = zA1U | (this.A06 != htzA01);
        this.A06 = htzA01;
        list2.clear();
        AbstractC40851qU.A00();
        InterfaceC44372Kva interfaceC44372Kva = this.A03;
        if (interfaceC44372Kva == null || !z) {
            return;
        }
        interfaceC44372Kva.CHX(new C36611HaM(this.A04, this.A05, this.A06));
    }

    public void A09() {
        int i;
        InterfaceC44155Krz[] interfaceC44155KrzArr;
        if (this.A0O) {
            return;
        }
        List list = this.A0G;
        synchronized (list) {
            interfaceC44155KrzArr = (InterfaceC44155Krz[]) list.toArray(new InterfaceC44155Krz[0]);
        }
        for (InterfaceC44155Krz interfaceC44155Krz : interfaceC44155KrzArr) {
            C42736KJj c42736KJj = (C42736KJj) interfaceC44155Krz;
            Object obj = this.A08.get(c42736KJj.A06);
            Runnable runnable = c42736KJj.A01;
            if (runnable != null && (obj instanceof TreeJNI)) {
                c42736KJj.A00 = (TreeJNI) obj;
                runnable.run();
                c42736KJj.A01 = null;
            }
        }
    }

    public void A0A() {
        int i;
        InterfaceC44155Krz[] interfaceC44155KrzArr;
        if (this.A0O) {
            return;
        }
        List list = this.A0G;
        synchronized (list) {
            interfaceC44155KrzArr = (InterfaceC44155Krz[]) list.toArray(new InterfaceC44155Krz[0]);
        }
        for (InterfaceC44155Krz interfaceC44155Krz : interfaceC44155KrzArr) {
            C36604HaF c36604HaF = this.A02;
            C42736KJj c42736KJj = (C42736KJj) interfaceC44155Krz;
            PandoGraphQLConsistencyJNI pandoGraphQLConsistencyJNIGraphQLConsistency = c42736KJj.A04.graphQLConsistency();
            TreeJNI treeJNI = c42736KJj.A00;
            if (treeJNI != null) {
                C42627KEw c42627KEw = c42736KJj.A02;
                if (pandoGraphQLConsistencyJNIGraphQLConsistency != null) {
                    IPandoGraphQLService.Token token = pandoGraphQLConsistencyJNIGraphQLConsistency.subscribe(treeJNI, TreeJNI.class, c42627KEw, C36713Hc1.A01).cancelToken;
                    KQG kqg = new KQG();
                    kqg.A00 = token;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c42736KJj.A01 = kqg;
                    c36604HaF.A01(kqg);
                    c42736KJj.A00 = null;
                }
            }
        }
    }

    public void A0B(HYD hyd, Map map) {
        C2IO.A02("Tree operations are only supported from the UI Thread");
        this.A0I.addAll((Collection) A00(Collections.singletonList(hyd)).second);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(this.A04.A09);
        if (map != null) {
            mapA0w.putAll(map);
        }
        if (mapA0w.isEmpty()) {
            return;
        }
        this.A04 = this.A04.A07(mapA0w);
        HashMap map2 = new HashMap(this.A08);
        map2.putAll(mapA0w);
        this.A08 = map2;
    }

    public void A0C(AbstractC40087J0b abstractC40087J0b) {
        C36815Hdj c36815Hdj;
        C36811Hdf c36811Hdf;
        if (this.A0O) {
            return;
        }
        C2IO.A02("Tree operations are only supported from the UI Thread");
        boolean z = abstractC40087J0b instanceof C36815Hdj;
        if (!z) {
            if (abstractC40087J0b instanceof C36811Hdf) {
                c36811Hdf = (C36811Hdf) abstractC40087J0b;
                if (c36811Hdf != null) {
                }
            } else {
                if (!(abstractC40087J0b instanceof C36938Hfo)) {
                    throw C18N.A16();
                }
                C36938Hfo c36938Hfo = (C36938Hfo) abstractC40087J0b;
                c36811Hdf = new C36811Hdf(c36938Hfo.A02, c36938Hfo.A00);
            }
            HYM.A02.incrementAndGet();
            this.A0K.put(c36811Hdf.A01, c36811Hdf.A00);
        }
        if (z) {
            c36815Hdj = (C36815Hdj) abstractC40087J0b;
            if (c36815Hdj == null) {
                return;
            }
        } else {
            if (abstractC40087J0b instanceof C36811Hdf) {
                return;
            }
            if (!(abstractC40087J0b instanceof C36938Hfo)) {
                throw C18N.A16();
            }
            C36938Hfo c36938Hfo2 = (C36938Hfo) abstractC40087J0b;
            c36815Hdj = new C36815Hdj(c36938Hfo2.A03, c36938Hfo2.A01);
        }
        HYM.A06.incrementAndGet();
        this.A0L.put(c36815Hdj.A01, c36815Hdj.A00);
        A02(this);
    }

    public void A0D(C36651Hb0 c36651Hb0, int i) {
        int i2;
        InterfaceC44371KvZ[] interfaceC44371KvZArr;
        String strA00;
        String str;
        C2IO.A02("Committing Variables and Bound tree is only supported from the UI Thread");
        this.A05 = c36651Hb0;
        C118825ig c118825ig = (C118825ig) this.A0A.get();
        List<HYC> list = c36651Hb0.A05;
        for (HYC hyc : list) {
            List<C36526HXd> list2 = hyc.A05;
            HashMap map = new HashMap(list2.size());
            for (C36526HXd c36526HXd : list2) {
                map.put(c36526HXd.A01, c36526HXd);
            }
            this.A04 = this.A04.A05(hyc.A06).A00(hyc.A00).A01(hyc.A03).A06(hyc.A07).A02(hyc.A04).A03(map);
        }
        list.clear();
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap map2 = c36651Hb0.A03;
        Iterator itA10 = AnonymousClass001.A10(map2);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            InterfaceC44484KxQ interfaceC44484KxQ = (InterfaceC44484KxQ) entryA13.getValue();
            String strA0j = AnonymousClass001.A0j(entryA13);
            mapA0w.put(strA0j, interfaceC44484KxQ.At8());
            interfaceC44484KxQ.AH2(c118825ig, this, strA0j);
        }
        map2.clear();
        this.A04 = this.A04.A07(mapA0w);
        this.A08 = c36651Hb0.A08;
        List list3 = this.A0F;
        synchronized (list3) {
            interfaceC44371KvZArr = (InterfaceC44371KvZ[]) list3.toArray(new InterfaceC44371KvZ[0]);
        }
        for (InterfaceC44371KvZ interfaceC44371KvZ : interfaceC44371KvZArr) {
            interfaceC44371KvZ.BwJ(i, this.A08);
        }
        if (c118825ig != null) {
            for (C36698Hbl c36698Hbl : c36651Hb0.A04) {
                HTZ htz = c36698Hbl.A01;
                Object objA06 = HYL.A06(htz, c118825ig);
                if (objA06 == null) {
                    strA00 = AbstractC44809L6o.A00(193);
                    str = "Binding was targeting a controller but the returned controller was null";
                } else {
                    int i3 = htz.A05;
                    int i4 = c36698Hbl.A00;
                    Object obj = c36698Hbl.A02;
                    if (i3 != 13688) {
                        throw AbstractC22362AkN.A0v(i3);
                    }
                    C36701Hbo c36701Hbo = (C36701Hbo) objA06;
                    if (obj == null) {
                        strA00 = "ViewTransformsBindControllerOverride";
                        str = "Trying to set null value for a view transform property";
                    } else {
                        c36701Hbo.CwK(null, obj, i4);
                    }
                }
                AbstractC36971HgL.A02(strA00, str);
            }
        }
    }

    @NeverInline
    public void A0E(InterfaceC44379Kvh interfaceC44379Kvh, AbstractC36908HfI abstractC36908HfI) {
        if (this.A0O) {
            return;
        }
        C2IO.A02("Tree operations are only supported from the UI Thread");
        this.A0I.add(AbstractC36435HSq.A0e(interfaceC44379Kvh, abstractC36908HfI));
    }

    public void A0F(AbstractC36908HfI abstractC36908HfI, long j) {
        A0E(new C36915HfP(j), abstractC36908HfI);
        A08();
    }

    public void A0G(final Object obj, final Object obj2, final String str, final String str2) {
        A04(new Runnable() { // from class: X.HfT
            public static final String __redex_internal_original_name = "BloksTreeManager$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                HYP hyp = this.A00;
                String str3 = str;
                hyp.A0C(new C36938Hfo(obj, obj2, str3, str2));
            }
        });
    }

    public void A0H(final String str, final Object obj) {
        A04(new Runnable() { // from class: X.KXD
            public static final String __redex_internal_original_name = "BloksTreeManager$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0C(new C36815Hdj(str, obj));
            }
        });
    }

    @Override // p000X.InterfaceC44486KxS
    public void ABS(String str) {
        if (C2IO.A03()) {
            this.A00++;
        }
    }

    @Override // p000X.InterfaceC44486KxS
    public void ARZ() {
        int i;
        InterfaceC44156Ks0[] interfaceC44156Ks0Arr;
        if (C2IO.A03()) {
            int i2 = this.A00;
            if (i2 <= 0) {
                throw AnonymousClass001.A0P("Negative recursion level.");
            }
            int i3 = i2 - 1;
            this.A00 = i3;
            if (i3 == 0 && this.A0I.size() > 0) {
                A08();
            }
            List list = this.A0H;
            synchronized (list) {
                interfaceC44156Ks0Arr = (InterfaceC44156Ks0[]) list.toArray(new InterfaceC44156Ks0[0]);
            }
            for (InterfaceC44156Ks0 interfaceC44156Ks0 : interfaceC44156Ks0Arr) {
                C42737KJk c42737KJk = (C42737KJk) interfaceC44156Ks0;
                if (this.A00 == 0) {
                    List list2 = HYL.A04(c42737KJk.A00).A0H;
                    synchronized (list2) {
                        list2.remove(c42737KJk);
                    }
                    J8M j8m = C36687Hba.A00;
                    if (j8m != null) {
                        C06E c06e = j8m.A01;
                        Iterator<E> it = c06e.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((C41737Jmi) ((C03R) next).second).A00) {
                                if (next != null && !C24750yX.areEqual(c06e.A0R(), next)) {
                                    InterfaceC44569Kyp interfaceC44569Kyp = C36687Hba.A01;
                                    AbstractC36971HgL.A00(interfaceC44569Kyp != null ? interfaceC44569Kyp.Abs() : null, "BloksNavigationRegistry", "[Error] Invalid operation sequence. 1 or more operations were enqueued after a terminal operation.", null);
                                    c06e.clear();
                                }
                            }
                        }
                        j8m.A00 = C0RG.A0C;
                        j8m.A01();
                    }
                }
            }
        }
    }
}
