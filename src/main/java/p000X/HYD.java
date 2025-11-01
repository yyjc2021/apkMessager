package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class HYD {
    public final C40086J0a A00;
    public final HYC A01;
    public final HTZ A02;
    public final String A03;

    public HYD(C40086J0a c40086J0a, HTZ htz, HYE hye, String str, List list, List list2, List list3, List list4, List list5, Map map, Map map2) throws Exception {
        ArrayList arrayListA1R;
        LinkedHashMap linkedHashMap;
        C24750yX.A0G(htz, 0);
        if (list2 != null) {
            arrayListA1R = AnonymousClass177.A1R(list2);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C36998Hgn c36998Hgn = (C36998Hgn) it.next();
                HashMap map3 = c36998Hgn.A07;
                if (map3 != null) {
                    linkedHashMap = new LinkedHashMap(C03S.A00(map3.size()));
                    for (Map.Entry entry : map3.entrySet()) {
                        Object key = entry.getKey();
                        HTZ htzA01 = AbstractC36967HgH.A01(htz, new C36941Hfr((String) entry.getValue()), 2);
                        if (htzA01 == null) {
                            throw new Exception(AbstractC10760Rg.A0Z("Failed to find async component container for ", c36998Hgn.A06));
                        }
                        String id = htzA01.getId();
                        C24750yX.A0F(id);
                        int i = htzA01.A04;
                        List list6 = htzA01.A0A;
                        linkedHashMap.put(key, new C36914HfO(id, list6 != null ? AbstractC12100Xa.A0m(list6) : C17700kr.A00, i));
                    }
                } else {
                    linkedHashMap = null;
                }
                String str2 = c36998Hgn.A06;
                C24750yX.A0C(str2);
                InterfaceC44543KyP interfaceC44543KyP = c36998Hgn.A00;
                C24750yX.A0C(interfaceC44543KyP);
                InterfaceC44543KyP interfaceC44543KyP2 = c36998Hgn.A03;
                InterfaceC44543KyP interfaceC44543KyP3 = c36998Hgn.A02;
                Set set = c36998Hgn.A08;
                InterfaceC44543KyP interfaceC44543KyP4 = c36998Hgn.A01;
                Boolean bool = c36998Hgn.A04;
                C24750yX.A0C(bool);
                boolean zBooleanValue = bool.booleanValue();
                Boolean bool2 = c36998Hgn.A05;
                C24750yX.A0C(bool2);
                arrayListA1R.add(new C37000Hgp(interfaceC44543KyP, interfaceC44543KyP2, interfaceC44543KyP3, interfaceC44543KyP4, str2, linkedHashMap, set, zBooleanValue, bool2.booleanValue()));
            }
        } else {
            arrayListA1R = null;
        }
        this(c40086J0a, new HYC(hye, list, list4, arrayListA1R, list3, list5, map, map2), htz, str);
    }

    public static HYD A00(C36624HaZ c36624HaZ, HTZ htz) {
        Object hyd;
        if (htz.A05 != 13901) {
            List list = Collections.EMPTY_LIST;
            Map map = Collections.EMPTY_MAP;
            return new HYD(null, htz, HYO.A00(map), null, list, list, list, list, null, map, null);
        }
        InterfaceC44543KyP interfaceC44543KyPA0B = htz.A0B();
        if (interfaceC44543KyPA0B == null) {
            throw AnonymousClass001.A0L("ParseResultWrapper doesn't have a parse result!");
        }
        try {
            hyd = AbstractC36680HbT.A01(c36624HaZ, C44871L9k.A01, interfaceC44543KyPA0B, C0RG.A00);
        } catch (C43276Kc6 e) {
            AbstractC36971HgL.A00(c36624HaZ.A03, "BloksParseResult", "Exception executing Parse Embedded expression", e);
            HTZ htz2 = new HTZ(13320);
            List list2 = Collections.EMPTY_LIST;
            Map map2 = Collections.EMPTY_MAP;
            hyd = new HYD(null, htz2, HYO.A00(map2), null, list2, list2, list2, list2, null, map2, null);
        }
        return (HYD) hyd;
    }

    public static HYD A01(C40086J0a c40086J0a, C40830JUh c40830JUh, List list) {
        Map mapA03 = A03(c40830JUh.A07);
        HTZ htz = c40830JUh.A00;
        htz.getClass();
        List list2 = c40830JUh.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list2 != null) {
            arrayListA0t.addAll(list2);
        }
        if (list != null) {
            arrayListA0t.addAll(list);
        }
        List list3 = c40830JUh.A05;
        List list4 = c40830JUh.A08;
        if (list4 == null) {
            list4 = Collections.EMPTY_LIST;
        }
        HYE hyeA00 = c40830JUh.A02;
        if (hyeA00 == null) {
            hyeA00 = HYO.A00(Collections.EMPTY_MAP);
        }
        List listEmptyList = c40830JUh.A09;
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        Map map = c40830JUh.A0H;
        List list5 = c40830JUh.A0G;
        C40749JQt c40749JQt = c40830JUh.A01;
        return new HYD(c40086J0a, htz, hyeA00, c40749JQt != null ? c40749JQt.A00 : null, arrayListA0t, list3, list4, listEmptyList, list5, mapA03, map);
    }

    public static HashMap A02(List list, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap map2 = new HashMap(map);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C40747JQr c40747JQr = (C40747JQr) it.next();
            if (map.containsKey(c40747JQr.A01)) {
                mapA0w.put(c40747JQr.A00, map2.remove(c40747JQr.A01));
            }
        }
        mapA0w.putAll(map2);
        return mapA0w;
    }

    public static Map A03(List list) {
        if (list == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C40748JQs c40748JQs = (C40748JQs) it.next();
            map.put(c40748JQs.A01, c40748JQs);
        }
        return map;
    }

    public HYD(C40086J0a c40086J0a, HYC hyc, HTZ htz, String str) {
        this.A01 = hyc;
        this.A02 = htz;
        this.A00 = c40086J0a;
        this.A03 = str;
    }
}
