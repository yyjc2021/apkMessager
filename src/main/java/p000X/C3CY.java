package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.3CY */
/* loaded from: classes2.dex */
public final class C3CY {
    public Map A00;

    public final HashMap A00(Collection collection) {
        Set setUnmodifiableSet;
        HashMap mapA0w = AnonymousClass001.A0w();
        Map map = this.A00;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            Object next = itA0v.next();
            if (map.containsKey(next)) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Iterator itA12 = AnonymousClass001.A12(C18N.A12(next, map));
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (collection.contains(entryA13.getKey())) {
                        hashSetA0x.add(entryA13.getValue());
                    }
                }
                setUnmodifiableSet = Collections.unmodifiableSet(hashSetA0x);
            } else {
                setUnmodifiableSet = Collections.emptySet();
            }
            mapA0w.put(next, setUnmodifiableSet);
        }
        return mapA0w;
    }
}
