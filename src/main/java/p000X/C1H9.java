package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.1H9 */
/* loaded from: classes2.dex */
public abstract class C1H9 {
    public static final AtomicReference A03 = new AtomicReference(C1HA.A02);
    public static final Set A00 = new CopyOnWriteArraySet();
    public static final AtomicInteger A02 = new AtomicInteger(0);
    public static final Map A01 = new HashMap();

    public static final C1HA A00() {
        Object obj = A03.get();
        C24750yX.A0C(obj);
        return (C1HA) obj;
    }

    public static final Integer A01(String str) {
        Set set = A00;
        if (set.isEmpty()) {
            return null;
        }
        if ((set instanceof Collection) && set.isEmpty()) {
            return null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String[] strArr = ((AnonymousClass493) it.next()).A00;
            if (AbstractC061004r.A0I(str, strArr) || AbstractC061004r.A0I("*", strArr)) {
                return Integer.valueOf(A02.getAndIncrement());
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final void A02(int i, Map map) {
        C3Cw c3Cw = (C3Cw) A01.remove(Integer.valueOf(i));
        if (c3Cw != null) {
            String str = c3Cw.A03;
            Set set = A00;
            if (set.isEmpty()) {
                return;
            }
            ?? A0q = 0;
            for (Object obj : set) {
                String[] strArr = ((AnonymousClass493) obj).A00;
                if (AbstractC061004r.A0I(str, strArr) || AbstractC061004r.A0I("*", strArr)) {
                    A0q = C18O.A0q(A0q);
                    A0q.add(obj);
                }
            }
            if (A0q == 0) {
                A0q = C17700kr.A00;
            }
            if (A0q.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            long j = c3Cw.A01;
            C91774Qf c91774Qf = new C91774Qf(str, c3Cw.A02, C05A.A05(c3Cw.A04, map), j, jNanoTime - c3Cw.A00);
            Iterator it = A0q.iterator();
            while (it.hasNext()) {
                C18O.A1J(c91774Qf, it);
            }
        }
    }

    public static final void A03(AnonymousClass493 anonymousClass493) {
        A00.add(anonymousClass493);
    }

    @NeverInline
    public static final void A04(String str, String str2, Map map, int i) {
        Integer numValueOf = Integer.valueOf(i);
        Map map2 = A01;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jNanoTime = System.nanoTime();
        C3Cw c3Cw = new C3Cw();
        c3Cw.A03 = str;
        c3Cw.A02 = str2;
        c3Cw.A04 = map;
        c3Cw.A01 = jCurrentTimeMillis;
        c3Cw.A00 = jNanoTime;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map2.put(numValueOf, c3Cw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    public static final void A05(String str, Function0 function0, Function1 function1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1HA c1ha = C1HA.A02;
        if (c1ha.compareTo(A00()) >= 0) {
            Set set = A00;
            if (set.isEmpty()) {
                return;
            }
            ?? A0q = 0;
            for (Object obj : set) {
                String[] strArr = ((AnonymousClass493) obj).A00;
                if (AbstractC061004r.A0I(str, strArr) || AbstractC061004r.A0I("*", strArr)) {
                    A0q = C18O.A0q(A0q);
                    A0q.add(obj);
                }
            }
            if (A0q == 0) {
                A0q = C17700kr.A00;
            }
            if (A0q.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            function1.invoke(linkedHashMapA10);
            C81993rC c81993rC = new C81993rC(c1ha, str, (String) function0.invoke(), linkedHashMapA10, jCurrentTimeMillis);
            Iterator it = A0q.iterator();
            while (it.hasNext()) {
                C18O.A1J(c81993rC, it);
            }
        }
    }
}
