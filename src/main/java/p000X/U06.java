package p000X;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public final class U06<K, V> extends AbstractC22560ta<K> implements Set<K>, C0SM {
    public U00 A00;

    @Override // p000X.AbstractC22560ta
    public int A01() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC22560ta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.A00.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        U00 u00 = this.A00;
        Tx9[] tx9Arr = new Tx9[8];
        int i = 0;
        do {
            tx9Arr[i] = new S5C();
            i++;
        } while (i < 8);
        return new S58(u00, tx9Arr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        U00 u00 = this.A00;
        if (!u00.containsKey(obj)) {
            return false;
        }
        u00.remove(obj);
        return true;
    }
}
