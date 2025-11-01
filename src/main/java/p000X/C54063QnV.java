package p000X;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.QnV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54063QnV {
    public static final C54063QnV A00 = new C54063QnV();

    public static final int A00(List list) {
        int iMax = 0;
        if (!list.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C51764P1g c51764P1g = (C51764P1g) list.get(i);
                TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                long jA02 = c51764P1g.A02(timeUnit);
                long jA01 = c51764P1g.A01(timeUnit);
                if (jA02 != -1 && jA01 != -1) {
                    AbstractC22356AkH.A1V(Long.valueOf(jA02), AbstractC36436HSr.A0m(), arrayListA0t);
                    AbstractC22356AkH.A1V(Long.valueOf(jA01), AbstractC22354AkF.A0r(), arrayListA0t);
                }
            }
            C0VB.A02(arrayListA0t, new RX9((Function2) C55370Rgj.A00, 7));
            Iterator it = arrayListA0t.iterator();
            int iA04 = 0;
            while (it.hasNext()) {
                iA04 += AbstractC22356AkH.A04((C03R) it.next());
                iMax = Math.max(iMax, iA04);
            }
        }
        return iMax;
    }

    public static final C51851P6i A01(InterfaceC55730RnV interfaceC55730RnV, InterfaceC55731RnW interfaceC55731RnW, QSX qsx, Map map) {
        AbstractC93754aD.A1L(map, qsx);
        HashMap mapA0w = AnonymousClass001.A0w();
        Map mapA12 = C18N.A12(PfR.A05, map);
        if (mapA12 != null) {
            Iterator itA12 = AnonymousClass001.A12(mapA12);
            while (itA12.hasNext()) {
                AbstractC93754aD.A1P(mapA0w, AnonymousClass001.A13(itA12));
            }
        }
        return new C51851P6i(qsx, interfaceC55731RnW, interfaceC55730RnV, mapA0w, 1);
    }

    public static final C51852P6j A02(C54044Qmv c54044Qmv, InterfaceC55728RnT interfaceC55728RnT, InterfaceC55729RnU interfaceC55729RnU, QSX qsx) {
        C24750yX.A0G(qsx, 3);
        HashMap mapA0w = AnonymousClass001.A0w();
        PfR pfR = PfR.A05;
        Iterator itA10 = AnonymousClass001.A10(c54044Qmv.A0D(pfR));
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            AbstractMap abstractMap = (AbstractMap) entryA13.getValue();
            C24750yX.A0F(abstractMap);
            Iterator itA102 = AnonymousClass001.A10(abstractMap);
            int i = 0;
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                Object key = entryA132.getKey();
                C53906QiN c53906QiN = (C53906QiN) entryA132.getValue();
                c54044Qmv.A05(pfR, strA0j);
                C24750yX.A0F(strA0j);
                C24750yX.A0F(c53906QiN);
                C24750yX.A0G(strA0j, 2);
                C24750yX.A0G(c53906QiN, 3);
                C52606PqD c52606PqD = new C52606PqD();
                c52606PqD.A03 = strA0j;
                c52606PqD.A00 = i;
                c52606PqD.A01 = c53906QiN.A00;
                c52606PqD.A02 = c53906QiN.A01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA0w.put(key, c52606PqD);
                i++;
            }
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        Iterator itA103 = AnonymousClass001.A10(mapA0w);
        while (itA103.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(itA103);
            mapA0w2.put(entryA133.getKey(), ((C52606PqD) entryA133.getValue()).A01);
        }
        return new C51852P6j(interfaceC55728RnT, interfaceC55729RnU, qsx, mapA0w2, mapA0w);
    }

    public static final InterfaceC56028RuZ A03(C53926Qj3 c53926Qj3, PfR pfR, C54044Qmv c54044Qmv, QZ6 qz6, InterfaceC55826RqM interfaceC55826RqM, C53980QkI c53980QkI, String str, Map map, ExecutorService executorService, long j, boolean z) {
        C24750yX.A0G(c53980QkI, 2);
        AbstractC22363AkO.A0u(3, qz6, executorService, interfaceC55826RqM, c53926Qj3);
        C24750yX.A0G(map, 9);
        C53778Qax c53778QaxA08 = c54044Qmv.A08(PfR.A05, str);
        AnonymousClass066.A02(c53778QaxA08, "mc: %s", c54044Qmv);
        C24750yX.A0C(c53778QaxA08);
        return c53980QkI.A03(c53926Qj3, (C52891PvD) AnonymousClass001.A0v(c53778QaxA08.A04).get(0), qz6, interfaceC55826RqM, executorService, j, z, A05(pfR, qz6.A0E, str, map));
    }

    public static final LinkedHashMap A04(InterfaceC56077RvR interfaceC56077RvR, PfR pfR, QZ6 qz6) throws P6I {
        HashMap mapA0w;
        Object obj;
        C18P.A1I(qz6, interfaceC56077RvR);
        C54044Qmv c54044Qmv = qz6.A0C;
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E == null) {
            if (pfR == PfR.A05) {
                throw new P6I();
            }
            return C18N.A10();
        }
        Map map = (Map) c54044Qmv.A02.get(pfR);
        if (map == null) {
            mapA0w = null;
        } else {
            mapA0w = AnonymousClass001.A0w();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                mapA0w.put(entryA13.getValue(), entryA13.getKey());
            }
        }
        boolean zA2I = qz6.A0E.A2I();
        ArrayList<C03R> arrayListA0u = AnonymousClass001.A0u(mapA0E.size());
        Iterator itA10 = AnonymousClass001.A10(mapA0E);
        while (itA10.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA10);
            Object key = entryA132.getKey();
            C53778Qax c53778Qax = (C53778Qax) entryA132.getValue();
            if (mapA0w == null || (obj = mapA0w.get(key)) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C24750yX.A0F(c53778Qax);
            C24750yX.A0G(c53778Qax, 0);
            long jA00 = AbstractC54082QoB.A00(null, interfaceC56077RvR, c53778Qax, zA2I);
            long j = c53778Qax.A00;
            AbstractC22356AkH.A1V(obj, new C51764P1g(TimeUnit.MICROSECONDS, j, j + jA00), arrayListA0u);
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0u);
        for (C03R c03r : arrayListA0u) {
            arrayListA1R.add(linkedHashMapA10.put(c03r.first, c03r.second));
        }
        return linkedHashMapA10;
    }

    public static final boolean A05(PfR pfR, QSX qsx, String str, Map map) {
        C24750yX.A0J(qsx, str);
        if (!qsx.A1f() || !map.containsKey(pfR)) {
            return !qsx.A2H();
        }
        Object obj = map.get(pfR);
        AnonymousClass066.A00(obj);
        C24750yX.A0C(obj);
        Map map2 = (Map) obj;
        Object obj2 = map2.get(str);
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        C51764P1g c51764P1g = (C51764P1g) obj2;
        Iterator itA12 = AnonymousClass001.A12(map2);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            C51764P1g c51764P1g2 = (C51764P1g) entryA13.getValue();
            if (!C24750yX.areEqual(key, str)) {
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (c51764P1g.A01(timeUnit) != -1 && c51764P1g.A01(timeUnit) == c51764P1g2.A02(timeUnit)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final ArrayList A06(PfR pfR, QSX qsx, Map map, long j) {
        C24750yX.A0J(map, qsx);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map mapA12 = C18N.A12(pfR, map);
        if (mapA12 != null) {
            Iterator itA12 = AnonymousClass001.A12(mapA12);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                if (((C51764P1g) entryA13.getValue()).A05(TimeUnit.MICROSECONDS, j, !A05(pfR, qsx, strA0j, map))) {
                    arrayListA0t.add(strA0j);
                }
            }
        }
        return arrayListA0t;
    }
}
