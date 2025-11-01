package p000X;

import android.content.Context;
import android.util.SparseIntArray;
import com.facebook.litho.ComponentsSystrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.25w */
/* loaded from: classes2.dex */
public final class C472525w {
    public static final C472525w A01 = new C472525w();
    public static final int A00 = AbstractC44311x6.A00;

    /* JADX WARN: Multi-variable type inference failed */
    public static final C41681s6 A00(C1GB c1gb, C41681s6 c41681s6, C466623n c466623n, C45111yW c45111yW, String str) {
        C2IG c2ig;
        Object obj;
        int iIntValue;
        if (str == null) {
            C1GB c1gb2 = c41681s6.A02;
            boolean z = c1gb.mHasManualKey;
            if (z) {
                str = AbstractC10760Rg.A0N(c1gb.getKey(), '$');
            } else {
                str = c1gb.getKey();
                C24750yX.A0C(str);
            }
            if (c1gb2 != null) {
                String keyWithSeparator = C29A.getKeyWithSeparator(c41681s6.A0O(), str);
                AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
                if (anonymousClass260A0I == null) {
                    anonymousClass260A0I = c41681s6.A0I();
                }
                if (z) {
                    C24750yX.A0G(str, 0);
                    Map map = anonymousClass260A0I.manualKeysCounter;
                    if (map == null) {
                        map = new HashMap(1);
                        anonymousClass260A0I.manualKeysCounter = map;
                    }
                    Number number = (Number) map.get(str);
                    iIntValue = number != null ? number.intValue() : 0;
                    map.put(str, Integer.valueOf(iIntValue + 1));
                    if (iIntValue != 0) {
                        String strSubstring = str.substring(1);
                        C24750yX.A0C(strSubstring);
                        C2Nt.A01(C0RG.A00, "ComponentKeyUtils:DuplicateManualKey", AbstractC10760Rg.A12("The manual key ", strSubstring, " you are setting on this ", c1gb.getSimpleName(), " is a duplicate and will be changed into a unique one. This will result in unexpected behavior if you don't change it."));
                    }
                } else {
                    C0K4 c0k4 = anonymousClass260A0I.A07;
                    iIntValue = ((SparseIntArray) c0k4.getValue()).get(c1gb.mTypeId, 0);
                    ((SparseIntArray) c0k4.getValue()).put(c1gb.mTypeId, iIntValue + 1);
                }
                C24750yX.A0G(keyWithSeparator, 0);
                if (iIntValue != 0) {
                    keyWithSeparator = AbstractC10760Rg.A0P(keyWithSeparator, '!', iIntValue);
                }
                str = keyWithSeparator;
            }
        }
        C41681s6 c41681s6A01 = C41681s6.A01(c1gb, c41681s6, str);
        if (c1gb instanceof AbstractC63432tz) {
            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
            if (abstractC63432tz.A0y()) {
                AnonymousClass260 anonymousClass260A0I2 = c41681s6A01.A0I();
                C20H c20h = c466623n.A00;
                C24750yX.A0G(str, 2);
                C20I c20i = c41681s6A01.A0A ? c20h.A03 : c20h.A04;
                synchronized (c20i) {
                    c2ig = (C2IG) c20i.A07.get(str);
                }
                if (c2ig != null) {
                    c20i.A02.add(str);
                } else {
                    C20K c20k = c20i.A00;
                    synchronized (c20k) {
                        Map map2 = c20k.A01;
                        obj = map2.get(str);
                        if (obj == null) {
                            obj = new Object();
                            map2.put(str, obj);
                        }
                    }
                    synchronized (obj) {
                        Map map3 = c20k.A02;
                        C24750yX.A0B(map3);
                        Object c2ig2 = map3.get(str);
                        if (c2ig2 == null) {
                            boolean zBc3 = ComponentsSystrace.A00.Bc3();
                            if (zBc3) {
                                C18P.A15(c1gb, "create-initial-state:");
                            }
                            AbstractC64162vT abstractC64162vTA0n = abstractC63432tz.A0n();
                            abstractC63432tz.A0w(c41681s6A01, abstractC64162vTA0n);
                            C24750yX.A0C(abstractC64162vTA0n);
                            if (zBc3) {
                                ComponentsSystrace.A00();
                            }
                            c2ig2 = new C2IG(new C1GF(c41681s6A01, (C4AQ) c1gb), abstractC64162vTA0n);
                            map3.put(str, c2ig2);
                        }
                        c2ig = (C2IG) c2ig2;
                    }
                    if (c2ig == null) {
                        C24750yX.A0L(c2ig, AbstractC93724aA.A00(241));
                        throw C0RU.createAndThrow();
                    }
                    c20i.A07(c2ig, str);
                }
                anonymousClass260A0I2.A03 = c2ig;
            }
            C45111yW c45111yW2 = c41681s6.A07;
            c41681s6A01.A06 = c45111yW2;
            if (c45111yW == null) {
                c45111yW = abstractC63432tz.A0k(c41681s6A01, c45111yW2);
            }
            c41681s6A01.A07 = c45111yW;
        }
        return c41681s6A01;
    }

    private final C29G A01(C1GB c1gb, C41681s6 c41681s6, C29G c29g, C29G c29g2, C466623n c466623n, String str) throws CloneNotSupportedException {
        int iA02;
        C466623n c466623n2;
        int i;
        Set set = c466623n.A09;
        int i2 = 0;
        boolean z = true;
        List list = c29g.A0u;
        if (!(c29g instanceof C2GY)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (set.contains(((AnonymousClass260) it.next()).A05.A0O())) {
                }
            }
            String strA0O = ((AnonymousClass260) list.get(list.size() - 1)).A05.A0O();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (AbstractC18140lj.A0d((String) it2.next(), strA0O, false)) {
                    boolean zBc3 = ComponentsSystrace.A00.Bc3();
                    if (zBc3) {
                        C18P.A15(c1gb, "reconcile:");
                    }
                    C29G c29gClone = c29g.clone();
                    c29gClone.A0h = new ArrayList(c29g.A0h.size());
                    A08(c29g, c466623n.A00);
                    C41681s6 c41681s6A06 = c29gClone.A06();
                    int size = c29g.A0h.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        C29G c29g3 = (C29G) c29g.A0h.get(i3);
                        List list2 = c29g3.A0u;
                        int iMax = Math.max(0, list2.size() - 1);
                        C29G c29gA01 = A01(((AnonymousClass260) list2.get(iMax)).A04, c41681s6A06, c29g3, c29g, c466623n, ((AnonymousClass260) list2.get(iMax)).A05.A0O());
                        if (c29gA01 != null) {
                            c29gClone.A0h.add(c29gClone.A0h.size(), c29gA01);
                        }
                    }
                    if (zBc3) {
                        ComponentsSystrace.A00();
                    }
                    return c29gClone;
                }
            }
            A07(c29g, c466623n.A00);
            return c29g;
        }
        ThreadLocal threadLocal = c41681s6.A0F;
        Object obj = threadLocal.get();
        Object obj2 = obj instanceof C466623n ? obj : null;
        threadLocal.set(c466623n);
        try {
            int i4 = A00;
            C29G c29gA04 = A04(c1gb, c41681s6, c466623n, null, str, i4, i4, false);
            if (c29gA04 != null) {
                if (c29g2 == null) {
                    C2GR c2gr = C2GQ.A01;
                    Context context = c41681s6.A0C;
                    C24750yX.A0C(context);
                    iA02 = c2gr.A00(context);
                    c466623n2 = c466623n;
                    i = 0;
                } else {
                    iA02 = c29g2.A02();
                    int i5 = c29g2.A03;
                    C42051so c42051so = c29g2.A0M;
                    c466623n2 = c466623n;
                    i = i5;
                    i2 = c42051so != null ? c42051so.A0B : 0;
                    z = c29g2.A0n;
                }
                c29gA04.A0C(c466623n2, iA02, i, i2, z);
            }
            return c29gA04;
        } finally {
            threadLocal.set(obj2);
        }
    }

    public static final C29G A02(C1GB c1gb, C41681s6 c41681s6, C466623n c466623n) {
        C24750yX.A0G(c466623n, 0);
        C24750yX.A0G(c1gb, 2);
        int i = A00;
        return A04(c1gb, c41681s6, c466623n, null, null, i, i, false);
    }

    public static final C29G A03(C1GB c1gb, C41681s6 c41681s6, C466623n c466623n) {
        C2G5 c2g5 = c466623n.A08;
        C29G c29g = c2g5 != null ? c2g5.A03 : null;
        C472525w c472525w = A01;
        C20H c20h = c466623n.A00;
        boolean zA0B = A0B(c1gb, c29g, c20h);
        try {
            c20h.A06(c1gb, c41681s6, c29g, false);
            if (zA0B) {
                if (c29g == null) {
                    throw AnonymousClass001.A0O();
                }
                return c472525w.A01(c1gb, c41681s6, c29g, null, c466623n, ((AnonymousClass260) c29g.A0u.get(r1.size() - 1)).A05.A0O());
            }
            C29G c29gA02 = A02(c1gb, c41681s6, c466623n);
            if (c29gA02 != null) {
                if (!c466623n.A00()) {
                    C2GR c2gr = C2GQ.A01;
                    Context context = c41681s6.A0C;
                    C24750yX.A0C(context);
                    c29gA02.A0C(c466623n, c2gr.A00(context), 0, 0, true);
                }
                if (c466623n.A00()) {
                    return c29gA02;
                }
            }
            c466623n.A01 = false;
            return c29gA02;
        } catch (Exception e) {
            C82753sd.A01(c1gb, c41681s6, e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:419:0x0194, code lost:
    
        if (r22 == false) goto L586;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x019b, code lost:
    
        if (r22 == false) goto L586;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x019d, code lost:
    
        com.facebook.litho.ComponentsSystrace.A00();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:563:0x03ab A[PHI: r2 r3 r4 r8
      0x03ab: PHI (r2v16 ??) = (r2v20 ??), (r2v21 ??) binds: [B:405:0x016c, B:562:0x03a9] A[DONT_GENERATE, DONT_INLINE]
      0x03ab: PHI (r3v11 ??) = (r3v13 ??), (r3v14 ??) binds: [B:405:0x016c, B:562:0x03a9] A[DONT_GENERATE, DONT_INLINE]
      0x03ab: PHI (r4v21 ??) = (r4v23 ??), (r4v24 ??) binds: [B:405:0x016c, B:562:0x03a9] A[DONT_GENERATE, DONT_INLINE]
      0x03ab: PHI (r8v11 java.lang.String) = (r8v9 java.lang.String), (r8v12 java.lang.String) binds: [B:405:0x016c, B:562:0x03a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x03ed A[PHI: r19
      0x03ed: PHI (r19v4 X.29G) = (r19v1 X.29G), (r19v0 X.29G), (r19v0 X.29G), (r19v0 X.29G) binds: [B:584:0x03eb, B:379:0x0116, B:424:0x019d, B:339:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r23v0, types: [X.1GB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.205] */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.205] */
    /* JADX WARN: Type inference failed for: r2v11, types: [X.205] */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.205] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [X.205] */
    /* JADX WARN: Type inference failed for: r2v18, types: [X.205] */
    /* JADX WARN: Type inference failed for: r2v19, types: [X.205] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.29G] */
    /* JADX WARN: Type inference failed for: r3v10, types: [X.29G] */
    /* JADX WARN: Type inference failed for: r3v11, types: [X.29G] */
    /* JADX WARN: Type inference failed for: r3v12, types: [X.29G] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.29G] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v19, types: [X.260] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.260] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [X.260] */
    /* JADX WARN: Type inference failed for: r4v22, types: [X.260] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C29G A04(C1GB c1gb, C41681s6 c41681s6, C466623n c466623n, C45111yW c45111yW, String str, int i, int i2, boolean z) {
        ?? r3;
        ?? r2;
        boolean z2;
        C41681s6 c41681s6A05;
        C2G3 c2g3Resolve;
        C41681s6 c41681s6A052;
        C2G3 c2g3Resolve2;
        AbstractC51872Rq abstractC51872RqA0P;
        C41681s6 c41681s6A053;
        C2G3 c2g3Resolve3;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            C18P.A15(c1gb, "resolve:");
        }
        Set set = C1H9.A00;
        ?? A0I = "create-node:";
        C29G c29g = null;
        String strA0O = str;
        try {
        } catch (Exception e) {
            C82753sd.A01(c1gb, c41681s6, e);
        }
        if (set.isEmpty()) {
            if (zBc3) {
                C18P.A15(c1gb, "create-node:");
            }
            boolean zIsLayoutSpecWithSizeSpec = C1GB.isLayoutSpecWithSizeSpec(c1gb);
            boolean zHasCachedNode = C1GB.hasCachedNode(c466623n, c1gb);
            z2 = (zIsLayoutSpecWithSizeSpec || zHasCachedNode) && !z;
            try {
                if (zHasCachedNode) {
                    C29G c29gA01 = C466223j.A01(c466623n.A07, c1gb.mId);
                    if (c29gA01 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c41681s6A053 = c29gA01.A05();
                } else {
                    c41681s6A053 = A00(c1gb, c41681s6, c466623n, c45111yW, strA0O);
                }
                strA0O = c41681s6A053.A0O();
                A0I = c41681s6A053.A0I();
                if (z2) {
                    c2g3Resolve3 = c1gb.resolveDeferred(c466623n, c41681s6A053, c41681s6);
                    C24750yX.A0F(c2g3Resolve3);
                } else {
                    c2g3Resolve3 = c1gb.resolve(c466623n, A0I, i, i2);
                    C24750yX.A0F(c2g3Resolve3);
                }
                r3 = c2g3Resolve3.A01;
                r2 = c2g3Resolve3.A00;
            } catch (Exception e2) {
                C82753sd.A01(c1gb, c41681s6, e2);
            }
            if (r3 != 0) {
                if (zBc3) {
                    ComponentsSystrace.A00();
                    C18P.A15(c1gb, "after-create-node:");
                }
                if (r3.A0u.size() == 0 && ((c1gb.canMeasure() && C1GB.isMountSpec(c1gb)) || ((zIsLayoutSpecWithSizeSpec || zHasCachedNode) && !z))) {
                    InterfaceC90834Lu interfaceC90834Lu = C1GB.sMeasureFunction;
                    C24750yX.A0D(interfaceC90834Lu);
                    r3.A0X = interfaceC90834Lu;
                }
                if (r2 == 0 && (c1gb instanceof AbstractC63432tz)) {
                    r2 = ((AbstractC63432tz) c1gb).A00;
                }
                if (!(r3 instanceof C2G4) && r2 != 0 && (!zIsLayoutSpecWithSizeSpec || !z)) {
                    r2.A0T(c41681s6A053, r3);
                }
                A0I.A01 = r2;
                r3.A0F(A0I);
                if (c41681s6A053.A03.A02) {
                    boolean z3 = c1gb instanceof AbstractC63432tz;
                    if (z3) {
                        r2 = r2;
                        r3 = r3;
                        A0I = A0I;
                        if (((AbstractC63432tz) c1gb).A0g()) {
                            r3.A0E(A0I);
                        }
                    }
                    if (z3 && (abstractC51872RqA0P = ((AbstractC63432tz) c1gb).A0P(c41681s6A053)) != null) {
                        C2S2.A01(abstractC51872RqA0P, c41681s6A053.A0O());
                        r2 = r2;
                        r3 = r3;
                        A0I = A0I;
                        r3.A0G(abstractC51872RqA0P);
                    }
                }
                if (c1gb instanceof AbstractC63432tz) {
                    AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                    if (abstractC63432tz.A0a()) {
                        C2T0 c2t0 = new InterfaceC877046k(A0I, abstractC63432tz, strA0O) { // from class: X.2T0
                            public final AnonymousClass260 A00;
                            public final AbstractC63432tz A01;
                            public final String A02;

                            public C2T0(AnonymousClass260 A0I2, AbstractC63432tz abstractC63432tz2, String strA0O2) {
                                this.A02 = strA0O2;
                                this.A01 = abstractC63432tz2;
                                this.A00 = A0I2;
                            }

                            @Override // p000X.InterfaceC877046k
                            public void AAO() {
                                C41681s6 c41681s62 = this.A00.A05;
                                try {
                                    this.A01.A0T(c41681s62);
                                } catch (Exception e3) {
                                    C82753sd.A03(c41681s62, e3);
                                }
                            }

                            @Override // p000X.InterfaceC877046k
                            public void AO1() {
                                C41681s6 c41681s62 = this.A00.A05;
                                try {
                                    this.A01.A0U(c41681s62);
                                } catch (Exception e3) {
                                    C82753sd.A03(c41681s62, e3);
                                }
                            }

                            @Override // p000X.InterfaceC877046k
                            public String BLr() {
                                return this.A02;
                            }

                            @Override // p000X.InterfaceC877046k
                            public boolean D93(InterfaceC877046k interfaceC877046k) {
                                return false;
                            }

                            @Override // p000X.InterfaceC877046k
                            public boolean DK0() {
                                return true;
                            }
                        };
                        List arrayList = r3.A0d;
                        if (arrayList == null) {
                            arrayList = new ArrayList(4);
                            r3.A0d = arrayList;
                        }
                        arrayList.add(c2t0);
                    }
                }
                A0I2.A01(r3);
                if (r2 != 0) {
                    C2G8 c2g8 = r2.A07;
                    r3.A0I(c2g8 != null ? c2g8.A0L : null);
                    C2G8 c2g82 = r2.A07;
                    r3.A0H(c2g82 != null ? c2g82.A0K : null);
                }
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
                c29g = r3;
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
            } else if (zBc3) {
                ComponentsSystrace.A00();
                ComponentsSystrace.A00();
            }
        } else {
            ?? A0t = 0;
            for (Object obj : set) {
                String[] strArr = ((AnonymousClass493) obj).A00;
                if (AbstractC061004r.A0I("Litho.Resolve.ComponentResolved", strArr) || AbstractC061004r.A0I("*", strArr)) {
                    if (A0t == 0) {
                        A0t = AnonymousClass001.A0t();
                    }
                    A0t.add(obj);
                }
            }
            if (A0t == 0) {
                A0t = C17700kr.A00;
            }
            if (A0t.isEmpty()) {
                if (zBc3) {
                    C18P.A15(c1gb, "create-node:");
                }
                boolean zIsLayoutSpecWithSizeSpec2 = C1GB.isLayoutSpecWithSizeSpec(c1gb);
                boolean zHasCachedNode2 = C1GB.hasCachedNode(c466623n, c1gb);
                z2 = (zIsLayoutSpecWithSizeSpec2 || zHasCachedNode2) && !z;
                try {
                    if (zHasCachedNode2) {
                        C29G c29gA012 = C466223j.A01(c466623n.A07, c1gb.mId);
                        if (c29gA012 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c41681s6A052 = c29gA012.A05();
                    } else {
                        c41681s6A052 = A00(c1gb, c41681s6, c466623n, c45111yW, strA0O2);
                    }
                    strA0O2 = c41681s6A052.A0O();
                    A0I2 = c41681s6A052.A0I();
                    if (z2) {
                        c2g3Resolve2 = c1gb.resolveDeferred(c466623n, c41681s6A052, c41681s6);
                        C24750yX.A0F(c2g3Resolve2);
                    } else {
                        c2g3Resolve2 = c1gb.resolve(c466623n, A0I2, i, i2);
                        C24750yX.A0F(c2g3Resolve2);
                    }
                    r3 = c2g3Resolve2.A01;
                    r2 = c2g3Resolve2.A00;
                } catch (Exception e3) {
                    C82753sd.A01(c1gb, c41681s6, e3);
                }
                if (r3 != 0) {
                    if (zBc3) {
                        ComponentsSystrace.A00();
                        C18P.A15(c1gb, "after-create-node:");
                    }
                    if (r3.A0u.size() == 0 && ((c1gb.canMeasure() && C1GB.isMountSpec(c1gb)) || ((zIsLayoutSpecWithSizeSpec2 || zHasCachedNode2) && !z))) {
                        InterfaceC90834Lu interfaceC90834Lu2 = C1GB.sMeasureFunction;
                        C24750yX.A0D(interfaceC90834Lu2);
                        r3.A0X = interfaceC90834Lu2;
                    }
                    if (r2 == 0 && (c1gb instanceof AbstractC63432tz)) {
                        r2 = ((AbstractC63432tz) c1gb).A00;
                    }
                    if (!(r3 instanceof C2G4) && r2 != 0 && (!zIsLayoutSpecWithSizeSpec2 || !z)) {
                        r2.A0T(c41681s6A052, r3);
                    }
                    A0I2.A01 = r2;
                    r3.A0F(A0I2);
                    if (c41681s6A052.A03.A02) {
                        boolean z4 = c1gb instanceof AbstractC63432tz;
                        if (z4) {
                            r2 = r2;
                            r3 = r3;
                            A0I2 = A0I2;
                            if (((AbstractC63432tz) c1gb).A0g()) {
                            }
                        }
                        if (z4 && (abstractC51872RqA0P = ((AbstractC63432tz) c1gb).A0P(c41681s6A052)) != null) {
                            C2S2.A01(abstractC51872RqA0P, c41681s6A052.A0O());
                            r2 = r2;
                            r3 = r3;
                            A0I2 = A0I2;
                            r3.A0G(abstractC51872RqA0P);
                        }
                    }
                    if (c1gb instanceof AbstractC63432tz) {
                    }
                    A0I2.A01(r3);
                    if (r2 != 0) {
                    }
                    if (zBc3) {
                    }
                    c29g = r3;
                    if (zBc3) {
                    }
                } else if (zBc3) {
                    ComponentsSystrace.A00();
                    ComponentsSystrace.A00();
                }
            } else {
                ?? A0t2 = 0;
                for (Object obj2 : A0t) {
                    if (obj2 instanceof C81963r9) {
                        if (A0t2 == 0) {
                            A0t2 = AnonymousClass001.A0t();
                        }
                        A0t2.add(obj2);
                    }
                }
                if (A0t2 == 0) {
                    A0t2 = C17700kr.A00;
                }
                C24750yX.A0K(A0t2, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.rendercore.debug.TraceListener<kotlin.Any?>>");
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.put("component", c1gb.getSimpleName());
                linkedHashMapA10.put("name", AnonymousClass001.A0Y(c1gb));
                ArrayList arrayListA1R = AnonymousClass177.A1R(A0t2);
                Iterator it = A0t2.iterator();
                while (it.hasNext()) {
                    C18P.A1N("Litho.Resolve.ComponentResolved", arrayListA1R, it);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jNanoTime = System.nanoTime();
                if (zBc3) {
                    C18P.A15(c1gb, "create-node:");
                }
                boolean zIsLayoutSpecWithSizeSpec3 = C1GB.isLayoutSpecWithSizeSpec(c1gb);
                boolean zHasCachedNode3 = C1GB.hasCachedNode(c466623n, c1gb);
                z2 = (zIsLayoutSpecWithSizeSpec3 || zHasCachedNode3) && !z;
                try {
                    if (zHasCachedNode3) {
                        C29G c29gA013 = C466223j.A01(c466623n.A07, c1gb.mId);
                        if (c29gA013 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c41681s6A05 = c29gA013.A05();
                    } else {
                        c41681s6A05 = A00(c1gb, c41681s6, c466623n, c45111yW, strA0O2);
                    }
                    String strA0O2 = c41681s6A05.A0O();
                    AnonymousClass260 anonymousClass260A0I = c41681s6A05.A0I();
                    if (z2) {
                        c2g3Resolve = c1gb.resolveDeferred(c466623n, c41681s6A05, c41681s6);
                        C24750yX.A0F(c2g3Resolve);
                    } else {
                        c2g3Resolve = c1gb.resolve(c466623n, anonymousClass260A0I, i, i2);
                        C24750yX.A0F(c2g3Resolve);
                    }
                    C29G c29g2 = c2g3Resolve.A01;
                    AnonymousClass205 anonymousClass205 = c2g3Resolve.A00;
                    if (c29g2 != null) {
                        if (zBc3) {
                            ComponentsSystrace.A00();
                            C18P.A15(c1gb, "after-create-node:");
                        }
                        if (c29g2.A0u.size() == 0 && ((c1gb.canMeasure() && C1GB.isMountSpec(c1gb)) || ((zIsLayoutSpecWithSizeSpec3 || zHasCachedNode3) && !z))) {
                            InterfaceC90834Lu interfaceC90834Lu3 = C1GB.sMeasureFunction;
                            C24750yX.A0D(interfaceC90834Lu3);
                            c29g2.A0X = interfaceC90834Lu3;
                        }
                        if (anonymousClass205 == null && (c1gb instanceof AbstractC63432tz)) {
                            anonymousClass205 = ((AbstractC63432tz) c1gb).A00;
                        }
                        if (!(c29g2 instanceof C2G4) && anonymousClass205 != null && (!zIsLayoutSpecWithSizeSpec3 || !z)) {
                            anonymousClass205.A0T(c41681s6A05, c29g2);
                        }
                        anonymousClass260A0I.A01 = anonymousClass205;
                        c29g2.A0F(anonymousClass260A0I);
                        if (c41681s6A05.A03.A02) {
                            boolean z5 = c1gb instanceof AbstractC63432tz;
                            if (z5 && ((AbstractC63432tz) c1gb).A0g()) {
                                c29g2.A0E(anonymousClass260A0I);
                            } else if (z5) {
                                try {
                                    AbstractC51872Rq abstractC51872RqA0P2 = ((AbstractC63432tz) c1gb).A0P(c41681s6A05);
                                    if (abstractC51872RqA0P2 != null) {
                                        C2S2.A01(abstractC51872RqA0P2, c41681s6A05.A0O());
                                        c29g2.A0G(abstractC51872RqA0P2);
                                    }
                                } catch (Exception e4) {
                                    C82753sd.A01(c1gb, c41681s6, e4);
                                }
                            }
                        }
                        if (c1gb instanceof AbstractC63432tz) {
                            AbstractC63432tz abstractC63432tz2 = (AbstractC63432tz) c1gb;
                            if (abstractC63432tz2.A0a()) {
                                C2T0 c2t02 = new InterfaceC877046k(anonymousClass260A0I, abstractC63432tz2, strA0O2) { // from class: X.2T0
                                    public final AnonymousClass260 A00;
                                    public final AbstractC63432tz A01;
                                    public final String A02;

                                    public C2T0(AnonymousClass260 anonymousClass260A0I2, AbstractC63432tz abstractC63432tz22, String strA0O22) {
                                        this.A02 = strA0O22;
                                        this.A01 = abstractC63432tz22;
                                        this.A00 = anonymousClass260A0I2;
                                    }

                                    @Override // p000X.InterfaceC877046k
                                    public void AAO() {
                                        C41681s6 c41681s62 = this.A00.A05;
                                        try {
                                            this.A01.A0T(c41681s62);
                                        } catch (Exception e32) {
                                            C82753sd.A03(c41681s62, e32);
                                        }
                                    }

                                    @Override // p000X.InterfaceC877046k
                                    public void AO1() {
                                        C41681s6 c41681s62 = this.A00.A05;
                                        try {
                                            this.A01.A0U(c41681s62);
                                        } catch (Exception e32) {
                                            C82753sd.A03(c41681s62, e32);
                                        }
                                    }

                                    @Override // p000X.InterfaceC877046k
                                    public String BLr() {
                                        return this.A02;
                                    }

                                    @Override // p000X.InterfaceC877046k
                                    public boolean D93(InterfaceC877046k interfaceC877046k) {
                                        return false;
                                    }

                                    @Override // p000X.InterfaceC877046k
                                    public boolean DK0() {
                                        return true;
                                    }
                                };
                                List listA0u = c29g2.A0d;
                                if (listA0u == null) {
                                    listA0u = AnonymousClass001.A0u(4);
                                    c29g2.A0d = listA0u;
                                }
                                listA0u.add(c2t02);
                            }
                        }
                        anonymousClass260A0I2.A01(c29g2);
                        if (anonymousClass205 != null) {
                            C2G8 c2g83 = anonymousClass205.A07;
                            c29g2.A0I(c2g83 != null ? c2g83.A0L : null);
                            C2G8 c2g84 = anonymousClass205.A07;
                            c29g2.A0H(c2g84 != null ? c2g84.A0K : null);
                        }
                        if (zBc3) {
                            ComponentsSystrace.A00();
                        }
                        c29g = c29g2;
                    } else if (zBc3) {
                        ComponentsSystrace.A00();
                    }
                } catch (Exception e5) {
                    C82753sd.A01(c1gb, c41681s6, e5);
                    if (zBc3) {
                        ComponentsSystrace.A00();
                    }
                }
                C91774Qf c91774Qf = new C91774Qf("Litho.Resolve.ComponentResolved", String.valueOf(c466623n.A06), linkedHashMapA10, jCurrentTimeMillis, System.nanoTime() - jNanoTime);
                int i3 = 0;
                for (Object obj3 : A0t2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    ((C81963r9) obj3).A03(c91774Qf, arrayListA1R.get(i3));
                    i3 = i4;
                }
                Iterator it2 = A0t.iterator();
                while (it2.hasNext()) {
                    C18O.A1J(c91774Qf, it2);
                }
                if (zBc3) {
                }
            }
        }
        return c29g;
    }

    public static final C2JM A05(C29G c29g) {
        if (c29g != null) {
            ArrayList arrayList = new ArrayList();
            C2GX c2gx = new C2GX();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            A01.A0A(c29g, c2gx, arrayList, linkedHashMap);
            if (!arrayList.isEmpty() || !C2GZ.A00(c2gx) || !linkedHashMap.isEmpty()) {
                return new C2JM(c2gx, arrayList, linkedHashMap);
            }
        }
        return null;
    }

    public static final void A06(C29G c29g, C466623n c466623n) {
        C24750yX.A0G(c466623n, 0);
        C24750yX.A0G(c29g, 1);
        List list = c29g.A0f;
        if (list != null) {
            C41681s6 c41681s6A06 = c29g.A06();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c29g.A0D((C1GB) it.next(), c41681s6A06, c466623n);
            }
            list.clear();
        }
        int size = c29g.A0h.size();
        for (int i = 0; i < size; i++) {
            A06((C29G) c29g.A0h.get(i), c466623n);
        }
        C2GR c2gr = C2GQ.A01;
        Context context = c29g.A05().A0C;
        C24750yX.A0C(context);
        c29g.A0C(c466623n, c2gr.A00(context), 0, 0, true);
    }

    public static final void A07(C29G c29g, C20H c20h) {
        C24750yX.A0G(c29g, 1);
        int size = c29g.A0h.size();
        A08(c29g, c20h);
        for (int i = 0; i < size; i++) {
            A07((C29G) c29g.A0h.get(i), c20h);
        }
    }

    public static final void A08(C29G c29g, C20H c20h) {
        Iterator it = c29g.A0u.iterator();
        while (it.hasNext()) {
            C41681s6 c41681s6 = ((AnonymousClass260) it.next()).A05;
            (c41681s6.A0A ? c20h.A03 : c20h.A04).A02.add(c41681s6.A0O());
        }
    }

    public static final void A09(C29G c29g, C2GX c2gx, List list) {
        if (c2gx != null) {
            C2GX c2gx2 = c29g.A0Q;
            if (c2gx2 == null) {
                c2gx2 = new C2GX();
                c29g.A0Q = c2gx2;
            }
            c2gx2.A01(c2gx);
        }
        if (list != null) {
            for (Object obj : list) {
                C24750yX.A0G(obj, 0);
                List arrayList = c29g.A0d;
                if (arrayList == null) {
                    arrayList = new ArrayList(4);
                    c29g.A0d = arrayList;
                }
                arrayList.add(obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00b2 A[EDGE_INSN: B:92:0x00b2->B:103:0x0049 BREAK  A[LOOP:2: B:80:0x0063->B:93:0x00b4]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0A(C29G c29g, C2GX c2gx, List list, Map map) {
        int i;
        C2GX c2gx2;
        int size = c29g.A0h.size();
        for (int i2 = 0; i2 < size; i2++) {
            A0A((C29G) c29g.A0h.get(i2), c2gx, list, map);
        }
        List list2 = c29g.A0d;
        if (list2 != null) {
            list.addAll(list2);
        }
        C41681s6 c41681s6A06 = c29g.A06();
        if (c41681s6A06.A03.A02 && !(c29g instanceof C2GY) && (c2gx2 = c29g.A0Q) != null) {
            c2gx.A01(c2gx2);
        }
        if (AbstractC466123i.A00(c41681s6A06)) {
            for (AnonymousClass260 anonymousClass260 : c29g.A0u) {
                AbstractC56240Ryp abstractC56240Ryp = anonymousClass260.A00;
                if (abstractC56240Ryp != null) {
                    Object[] objArr = abstractC56240Ryp.A03;
                    long[] jArr = abstractC56240Ryp.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        while (true) {
                            long j = jArr[i];
                            if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - (((i - length) ^ (-1)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((255 & j) < 128) {
                                        Object obj = objArr[(i << 3) + i4];
                                        Object c2jq = map.get(obj);
                                        if (c2jq == null) {
                                            C2JQ c2jq2 = C2JP.A00;
                                            c2jq = new C2JQ(6);
                                            map.put(obj, c2jq);
                                        }
                                        ((C2JQ) c2jq).A0C(anonymousClass260.A05.A0O());
                                    }
                                    j >>= 8;
                                }
                                if (i3 == 8) {
                                    i = i != length ? i + 1 : 0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static final boolean A0B(C1GB c1gb, C29G c29g, C20H c20h) {
        if (c29g != null && (c20h.A04.A08() || c20h.A03.A08())) {
            C1GB c1gbA03 = c29g.A03();
            if (C24750yX.areEqual(c1gb.getKey(), c1gbA03.getKey()) && (c1gbA03 == c1gb || C24750yX.areEqual(c1gbA03.getClass(), c1gb.getClass()))) {
                return C82753sd.A05(c1gbA03, c1gb, AnonymousClass050.shouldCompareCommonPropsInIsEquivalentTo);
            }
        }
        return false;
    }
}
