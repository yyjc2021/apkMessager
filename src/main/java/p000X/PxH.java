package p000X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public abstract class PxH {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.AbstractCollection, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static Object A00(Object obj) {
        Object map;
        if (obj instanceof List) {
            List list = (List) obj;
            map = C18O.A0r(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                map.add(A00(it.next()));
            }
        } else if (obj instanceof Set) {
            Set set = (Set) obj;
            map = new HashSet(set.size());
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                map.add(A00(it2.next()));
            }
        } else {
            if (!(obj instanceof Map)) {
                return obj;
            }
            Map map2 = (Map) obj;
            map = new HashMap(map2.size());
            Iterator itA12 = AnonymousClass001.A12(map2);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                map.put(A00(entryA13.getKey()), A00(entryA13.getValue()));
            }
        }
        return map;
    }
}
