package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.05A */
/* loaded from: classes.dex */
public abstract class C05A extends C03S {
    public static final Object A02(Object obj, Map map) {
        C24750yX.A0G(map, 0);
        return C0NO.A0H(obj, map);
    }

    public static final HashMap A03(C03R... c03rArr) {
        HashMap map = new HashMap(C03S.A00(c03rArr.length));
        A0G(map, c03rArr);
        return map;
    }

    @NeverInline
    public static final LinkedHashMap A04(Map map) {
        C24750yX.A0G(map, 0);
        return new LinkedHashMap(map);
    }

    public static final LinkedHashMap A05(Map map, Map map2) {
        C24750yX.A0G(map, 0);
        C24750yX.A0G(map2, 1);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final LinkedHashMap A06(C03R... c03rArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(c03rArr.length));
        A0G(linkedHashMap, c03rArr);
        return linkedHashMap;
    }

    public static final LinkedHashMap A07(C03R... c03rArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(c03rArr.length));
        A0G(linkedHashMap, c03rArr);
        return linkedHashMap;
    }

    public static final Map A08(Iterable iterable) {
        C24750yX.A0G(iterable, 0);
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            A0F(iterable, linkedHashMap);
            return A09(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C08540Fu.A00;
        }
        if (size == 1) {
            return C03S.A01((C03R) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C03S.A00(collection.size()));
        A0F(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    public static final Map A0A(Map map) {
        C24750yX.A0G(map, 0);
        int size = map.size();
        if (size == 0) {
            return C08540Fu.A00;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        C24750yX.A0C(mapSingletonMap);
        return mapSingletonMap;
    }

    @NeverInline
    public static final Map A0B(Map map, C03R c03r) {
        C24750yX.A0G(map, 0);
        if (map.isEmpty()) {
            return C03S.A01(c03r);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(c03r.first, c03r.second);
        return linkedHashMap;
    }

    public static final Map A0D(C03R... c03rArr) {
        C24750yX.A0G(c03rArr, 0);
        int length = c03rArr.length;
        if (length > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(length));
            A0G(linkedHashMap, c03rArr);
            return linkedHashMap;
        }
        C08540Fu c08540Fu = C08540Fu.A00;
        C24750yX.A0K(c08540Fu, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return c08540Fu;
    }

    public static final void A0F(Iterable iterable, Map map) {
        C24750yX.A0G(map, 0);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C03R c03r = (C03R) it.next();
            map.put(c03r.first, c03r.second);
        }
    }

    public static final void A0G(Map map, C03R[] c03rArr) {
        for (C03R c03r : c03rArr) {
            map.put(c03r.first, c03r.second);
        }
    }

    public static final Map A0C(C0MR c0mr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = c0mr.iterator();
        while (it.hasNext()) {
            C03R c03r = (C03R) it.next();
            linkedHashMap.put(c03r.first, c03r.second);
        }
        return A09(linkedHashMap);
    }

    public static final C08540Fu A0E() {
        return C08540Fu.A00;
    }

    @NeverInline
    public static final Map A09(Map map) {
        int size = map.size();
        if (size == 0) {
            return C08540Fu.A00;
        }
        if (size != 1) {
            return map;
        }
        Map.Entry entryA13 = AnonymousClass001.A13(AnonymousClass001.A12(map));
        Map mapSingletonMap = Collections.singletonMap(entryA13.getKey(), entryA13.getValue());
        C24750yX.A0C(mapSingletonMap);
        return mapSingletonMap;
    }
}
