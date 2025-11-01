package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.20H */
/* loaded from: classes2.dex */
public final class C20H {
    public final C44491xS A00;
    public final C44501xT A01;
    public final C20M A02;
    public final C20I A03;
    public final C20I A04;
    public final C20L A05;
    public final C4I3 A06;

    /* JADX WARN: Removed duplicated region for block: B:54:0x0020 A[PHI: r6
      0x0020: PHI (r6v2 X.20L) = (r6v0 X.20L), (r6v3 X.20L) binds: [B:53:0x001e, B:51:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x003c A[PHI: r4
      0x003c: PHI (r4v8 X.4I3) = (r4v2 X.4I3), (r4v9 X.4I3) binds: [B:63:0x003a, B:58:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0040 A[PHI: r4
      0x0040: PHI (r4v7 X.4I3) = (r4v2 X.4I3), (r4v8 X.4I3) binds: [B:63:0x003a, B:65:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0047 A[PHI: r3 r4
      0x0047: PHI (r3v0 X.1xT) = (r3v3 X.1xT), (r3v4 X.1xT) binds: [B:67:0x0045, B:65:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r4v4 X.4I3) = (r4v7 X.4I3), (r4v8 X.4I3) binds: [B:67:0x0045, B:65:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x004b A[PHI: r3 r4
      0x004b: PHI (r3v2 X.1xT) = (r3v0 X.1xT), (r3v3 X.1xT) binds: [B:69:0x0049, B:67:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r4v6 X.4I3) = (r4v4 X.4I3), (r4v7 X.4I3) binds: [B:69:0x0049, B:67:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C20H(C20H c20h) {
        C20L c20l;
        C20M c20m;
        C4I3 c81843qx;
        C44501xT c44501xT;
        C44491xS c44491xS;
        C20I c20i = new C20I(c20h != null ? c20h.A04 : null);
        C20I c20i2 = new C20I(c20h != null ? c20h.A03 : null);
        if (c20h == null || (c20l = c20h.A05) == null) {
            c20l = new C20L();
            c20m = c20h != null ? c20h.A02 : null;
        }
        C20M c20m2 = new C20M(c20m);
        if (c20h == null || (c81843qx = c20h.A06) == null) {
            c81843qx = AnonymousClass050.defaultInstance.A0U ? new C81843qx() : new C20N();
            if (c20h != null) {
                c44501xT = c20h.A01;
                if (c44501xT == null) {
                    c44501xT = new C44501xT();
                    if (c20h != null) {
                        c44491xS = c20h.A00;
                        c44491xS = c44491xS == null ? new C44491xS() : c44491xS;
                    }
                }
            }
        }
        if (c20i.A00 == c20i2.A00) {
            throw AnonymousClass001.A0L("The same InitialState cannot be used for both resolve and layout states");
        }
        this.A04 = c20i;
        this.A03 = c20i2;
        this.A05 = c20l;
        this.A02 = c20m2;
        this.A06 = c81843qx;
        this.A01 = c44501xT;
        this.A00 = c44491xS;
    }

    public final C52052Sj A00(C57162hE c57162hE, int i) {
        C52052Sj c52052SjA00;
        C24750yX.A0G(c57162hE, 0);
        C44501xT c44501xT = this.A01;
        synchronized (c44501xT) {
            c52052SjA00 = c44501xT.A00(c57162hE, i);
        }
        return c52052SjA00;
    }

    public final C52052Sj A01(String str) {
        C52052Sj c52052Sj;
        C24750yX.A0G(str, 0);
        C44501xT c44501xT = this.A01;
        synchronized (c44501xT) {
            try {
                Map map = c44501xT.A00;
                c52052Sj = map != null ? (C52052Sj) map.get(str) : null;
            } finally {
            }
        }
        return c52052Sj;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002e A[LOOP:0: B:48:0x0028->B:50:0x002e, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC64162vT A02(AbstractC64162vT abstractC64162vT, String str, boolean z) {
        Map map;
        List list;
        Iterator it;
        C24750yX.A0G(abstractC64162vT, 1);
        C20I c20i = z ? this.A03 : this.A04;
        synchronized (c20i) {
            synchronized (c20i) {
                map = c20i.A04;
            }
            if (list != null && !list.isEmpty()) {
                abstractC64162vT = abstractC64162vT.clone();
                it = list.iterator();
                while (it.hasNext()) {
                    abstractC64162vT.A02((C52122Sr) it.next());
                }
            }
            return abstractC64162vT;
        }
        list = (List) map.get(str);
        if (list != null) {
            abstractC64162vT = abstractC64162vT.clone();
            it = list.iterator();
            while (it.hasNext()) {
            }
        }
        return abstractC64162vT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    public final Object A03(Object obj, String str, int i, boolean z) {
        C2J7 c2j7;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(obj, 2);
        C20I c20i = z ? this.A03 : this.A04;
        synchronized (c20i) {
            C2J6 c2j6 = new C2J6(str, i);
            Map map = c20i.A01;
            if (map == null || (c2j7 = (C2J7) map.get(c2j6)) == null) {
                return null;
            }
            if (!C2HV.A02(c2j7.A01, obj)) {
                return null;
            }
            if (c2j7.A00 == obj.hashCode()) {
                return c2j7.A02;
            }
            Function0 function0 = AbstractC82143rW.A06;
            C1HA c1ha = C1HA.A03;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1ha.compareTo(C1H9.A00()) >= 0) {
                Set set = C1H9.A00;
                if (!set.isEmpty()) {
                    ?? A0t = 0;
                    for (Object obj2 : set) {
                        String[] strArr = ((AnonymousClass493) obj2).A00;
                        if (AbstractC061004r.A0I("Litho.DebugInfo", strArr) || AbstractC061004r.A0I("*", strArr)) {
                            if (A0t == 0) {
                                A0t = AnonymousClass001.A0t();
                            }
                            A0t.add(obj2);
                        }
                    }
                    if (A0t == 0) {
                        A0t = C17700kr.A00;
                    }
                    if (!A0t.isEmpty()) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.put("name", "StateHandler:MutableTypeUsedAsCachedValueDep");
                        linkedHashMapA10.put("description", "Unexpected mutable value used as CachedValue dep");
                        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, AnonymousClass001.A0Y(obj));
                        C81993rC c81993rC = new C81993rC(c1ha, "Litho.DebugInfo", (String) function0.invoke(), linkedHashMapA10, jCurrentTimeMillis);
                        Iterator it = A0t.iterator();
                        while (it.hasNext()) {
                            C18O.A1J(c81993rC, it);
                        }
                    }
                }
            }
            return null;
        }
    }

    public final HashSet A04() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.A04.A02());
        hashSet.addAll(this.A03.A02());
        return hashSet;
    }

    public final void A05() {
        C44501xT c44501xT = this.A01;
        synchronized (c44501xT) {
            c44501xT.A01();
        }
        C44491xS c44491xS = this.A00;
        synchronized (c44491xS) {
            c44491xS.A00.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A06(C1GB c1gb, C41681s6 c41681s6, C29G c29g, boolean z) {
        C2JD c2jdBM9;
        Map map;
        C2IG c2ig;
        Throwable th;
        List<C52122Sr> list;
        Object obj;
        C20I c20i = z ? this.A03 : this.A04;
        synchronized (c20i) {
            Map map2 = c20i.A06;
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                try {
                    map = c20i.A07;
                    c2ig = (C2IG) map.get(str);
                } catch (Exception e) {
                    boolean z2 = c41681s6.A0A;
                    C20F c20f = c41681s6.A0D;
                    if (c20f != null) {
                        c20f.A03.CpO(str, z2);
                    }
                    if (c29g != null) {
                        C20J.A00(c29g, C20I.A0A, e, str);
                    } else {
                        C82753sd.A01(c1gb, c41681s6, e);
                    }
                }
                if (c2ig == null) {
                    C20K c20k = c20i.A00;
                    C24750yX.A0G(str, 0);
                    synchronized (c20k) {
                        try {
                            Map map3 = c20k.A01;
                            obj = map3.get(str);
                            if (obj == null) {
                                obj = new Object();
                                map3.put(str, obj);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    synchronized (obj) {
                        try {
                            c2ig = (C2IG) c20k.A02.get(str);
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    }
                    if (c2ig == null) {
                    }
                }
                AbstractC64162vT abstractC64162vTClone = c2ig.A01.clone();
                C1GF c1gf = c2ig.A00;
                C24750yX.A0G(abstractC64162vTClone, 0);
                map.put(str, new C2IG(c1gf, abstractC64162vTClone));
                C20I c20i2 = c20i;
                synchronized (c20i2) {
                    try {
                        list = (List) map2.get(str);
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (list != null) {
                    ArrayList arrayList = null;
                    InterfaceC1079254u interfaceC1079254u = abstractC64162vTClone instanceof InterfaceC1079254u ? (InterfaceC1079254u) abstractC64162vTClone : null;
                    for (C52122Sr c52122Sr : list) {
                        if (interfaceC1079254u != null) {
                            AbstractC51872Rq abstractC51872RqA9F = interfaceC1079254u.A9F(c52122Sr);
                            if (abstractC51872RqA9F != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                C2S2.A01(abstractC51872RqA9F, str);
                                arrayList.add(abstractC51872RqA9F);
                            }
                        } else {
                            abstractC64162vTClone.A02(c52122Sr);
                        }
                    }
                    AbstractC45231yj.A00.addAndGet(list.size());
                    synchronized (c20i2) {
                        c20i.A04.remove(str);
                        c20i.A03.put(str, list);
                        if (arrayList != null && !arrayList.isEmpty()) {
                            c20i.A05.put(str, arrayList);
                        }
                    }
                }
            }
            map2.clear();
            Map map4 = c20i.A09;
            for (Map.Entry entry : map4.entrySet()) {
                Object key = entry.getKey();
                List list2 = (List) entry.getValue();
                Map map5 = c20i.A07;
                C2IG c2ig2 = (C2IG) map5.get(key);
                if (c2ig2 != null && (c2jdBM9 = (C2JD) c2ig2.A01) != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        c2jdBM9 = ((C5UF) it2.next()).A00.BM9(c2jdBM9);
                    }
                    map5.put(key, new C2IG(c2ig2.A00, c2jdBM9));
                }
            }
            c20i.A08.putAll(map4);
            map4.clear();
        }
    }

    public final void A07(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, boolean z) {
        C24750yX.A0G(c2jh, 0);
        C24750yX.A0G(interfaceC76693fn, 1);
        C20I c20i = z ? this.A03 : this.A04;
        synchronized (c20i) {
            Map map = c20i.A09;
            String str = c2jh.A03;
            List arrayList = (List) map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(str, arrayList);
            }
            arrayList.add(new C5UF(interfaceC76693fn, c2jh));
        }
    }

    public final void A08(C2HB c2hb) {
        List<InterfaceC76363f9> list;
        C20M c20m = this.A02;
        C2I8 c2i8 = c2hb.A09;
        c20m.A00 = c2i8.A01;
        HashSet hashSet = new HashSet();
        C2GX c2gx = c2i8.A0B;
        if (c2gx == null || (list = c2gx.A01) == null) {
            list = C17700kr.A00;
        }
        for (InterfaceC76363f9 interfaceC76363f9 : list) {
            C179598cJ c179598cJAsG = interfaceC76363f9.AsG();
            if (!hashSet.add(c179598cJAsG)) {
                throw AbstractC10760Rg.A06("Cannot record render data for KComponent, found another Component with the same key: ", c179598cJAsG.A00);
            }
            c20m.A01.put(c179598cJAsG, interfaceC76363f9.ClY());
        }
    }

    public final void A09(C52122Sr c52122Sr, String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(c52122Sr, 1);
        C20I c20i = z2 ? this.A03 : this.A04;
        synchronized (c20i) {
            Map map = c20i.A06;
            List arrayList = (List) map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList(4);
                map.put(str, arrayList);
            }
            arrayList.add(c52122Sr);
            if (z) {
                Map map2 = c20i.A04;
                List arrayList2 = (List) map2.get(str);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(4);
                    map2.put(str, arrayList2);
                }
                arrayList2.add(c52122Sr);
            }
        }
    }

    public final void A0A(C20H c20h) {
        this.A03.A06(c20h.A03);
    }

    public final void A0B(C20H c20h) {
        this.A04.A06(c20h.A04);
    }

    public final void A0C(Object obj, Object obj2, String str, int i, boolean z) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(obj, 2);
        C20I c20i = z ? this.A03 : this.A04;
        synchronized (c20i) {
            C2J6 c2j6 = new C2J6(str, i);
            if (obj2 == null) {
                Map map = c20i.A01;
                if (map != null) {
                    map.remove(c2j6);
                }
            } else {
                if (c20i.A01 == null) {
                    c20i.A01 = new LinkedHashMap();
                }
                C2J7 c2j7 = new C2J7(obj, obj.hashCode(), obj2);
                Map map2 = c20i.A01;
                if (map2 != null) {
                    map2.put(c2j6, c2j7);
                }
            }
        }
    }

    public final void A0D(List list) {
        C2IG c2ig;
        C1GF c1gf;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C41681s6 c41681s6 = ((AnonymousClass260) it.next()).A05;
            String strA0O = c41681s6.A0O();
            C1GB c1gb = c41681s6.A02;
            if (c1gb instanceof AbstractC63432tz) {
                ((AbstractC63432tz) c1gb).A0q(c41681s6, this.A01);
            }
            C2IG c2ig2 = (C2IG) this.A04.A07.get(strA0O);
            if ((c2ig2 != null && (c1gf = c2ig2.A00) != null) || ((c2ig = (C2IG) this.A03.A07.get(strA0O)) != null && (c1gf = c2ig.A00) != null)) {
                c1gf.A00 = c41681s6;
                Cloneable cloneable = c41681s6.A02;
                if (cloneable == null) {
                    C24750yX.A0K(cloneable, "null cannot be cast to non-null type com.facebook.litho.HasEventDispatcher");
                    throw C0RU.createAndThrow();
                }
                c1gf.A01 = (C4AQ) cloneable;
            }
        }
    }

    public final boolean A0E(C2JH c2jh, Function1 function1, boolean z) {
        C24750yX.A0G(function1, 0);
        C24750yX.A0G(c2jh, 1);
        C20I c20i = z ? this.A03 : this.A04;
        String str = c2jh.A03;
        Map map = c20i.A07;
        if (map.get(str) != null) {
            synchronized (c20i) {
                C2IG c2ig = (C2IG) map.get(str);
                if (c2ig != null) {
                    AbstractC64162vT abstractC64162vT = c2ig.A01;
                    List list = (List) c20i.A09.get(str);
                    ArrayList arrayList = list != null ? new ArrayList(list) : null;
                    C2JD c2jdBM9 = (C2JD) abstractC64162vT;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            c2jdBM9 = ((C5UF) it.next()).A00.BM9(c2jdBM9);
                        }
                    }
                    if (c2jdBM9 != null) {
                        C2JF c2jf = (C2JF) AbstractC12100Xa.A0a(c2jdBM9.A00, c2jh.A01);
                        Object obj = c2jf != null ? c2jf.A00 : null;
                        Object objInvoke = function1.invoke(obj);
                        if (obj == null) {
                            if (objInvoke == null) {
                                return true;
                            }
                        } else if (obj.equals(objInvoke)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public C20H() {
        this(null);
    }
}
