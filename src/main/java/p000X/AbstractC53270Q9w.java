package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Q9w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53270Q9w {
    public static boolean A00(Collection collection, Set set) {
        boolean zRemove;
        if (collection == null) {
            throw null;
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            zRemove = false;
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
        } else {
            Iterator it2 = set.iterator();
            zRemove = false;
            while (it2.hasNext()) {
                if (collection.contains(it2.next())) {
                    it2.remove();
                    zRemove = true;
                }
            }
        }
        return zRemove;
    }
}
