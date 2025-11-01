package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.04v */
/* loaded from: classes.dex */
public abstract class AbstractC061404v {
    public static C061504w A01(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put(entry.getKey(), Collections.singleton(entry.getValue()));
        }
        return new C061504w(Collections.unmodifiableMap(map2));
    }

    public static C061504w A02(Set set) {
        HashMap map = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            map.put(it.next(), Collections.unmodifiableSet(new HashSet(Collections.singletonList("*|all_packages|*"))));
        }
        return new C061504w(Collections.unmodifiableMap(map));
    }

    public static C061704y A03() {
        C061604x c061604x = new C061604x();
        c061604x.A01 = A00();
        return c061604x.A00();
    }

    public static C061504w A00() {
        HashMap map;
        boolean z = C260713r.A00().A02;
        Set set = C0Cj.A0i;
        if (z) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Collections.singletonList("*|all_packages|*")));
            map = new HashMap();
            Set setUnmodifiableSet2 = Collections.unmodifiableSet(setUnmodifiableSet);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                map.put(it.next(), setUnmodifiableSet2);
            }
        } else {
            List list = AbstractC16210gf.A01;
            map = new HashMap();
            HashSet hashSet = new HashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                hashSet.addAll((Collection) it2.next());
            }
            Iterator it3 = set.iterator();
            while (it3.hasNext()) {
                map.put(it3.next(), hashSet);
            }
        }
        return new C061504w(Collections.unmodifiableMap(map));
    }
}
