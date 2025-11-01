package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class TIV {
    public static final boolean A00(Map.Entry entry, Map map) {
        boolean zA0Q = C24750yX.A0Q(0, map, entry);
        Object obj = map.get(entry.getKey());
        Object value = entry.getValue();
        if (obj != null) {
            return obj.equals(value);
        }
        if (value == null && map.containsKey(entry.getKey())) {
            return zA0Q;
        }
        return false;
    }

    public static final boolean A01(Map map, Map map2) {
        if (map.size() != map2.size()) {
            throw AnonymousClass001.A0L(AnonymousClass000.A00(4));
        }
        if (map2.isEmpty()) {
            return true;
        }
        Iterator itA12 = AnonymousClass001.A12(map2);
        while (itA12.hasNext()) {
            if (!A00(AnonymousClass001.A13(itA12), map)) {
                return false;
            }
        }
        return true;
    }
}
