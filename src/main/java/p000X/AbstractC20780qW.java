package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC20780qW<E> extends AbstractC18270lw<E> implements Set<E>, C0SI {
    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        C24750yX.A0G(set, 1);
        if (size() == set.size()) {
            return containsAll(set);
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator<E> it = iterator();
        int iA03 = 0;
        while (it.hasNext()) {
            iA03 += AnonymousClass001.A03(it.next());
        }
        return iA03;
    }
}
