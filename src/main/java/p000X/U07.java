package p000X;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public final class U07<K, V> extends AbstractC22560ta<K> implements Set<K>, C0SM {
    public U02 A00;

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
        U02 u02 = this.A00;
        C24750yX.A0G(u02, 1);
        TxA[] txAArr = new TxA[8];
        int i = 0;
        do {
            txAArr[i] = new U5V();
            i++;
        } while (i < 8);
        return new U5Q(u02, txAArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        U02 u02 = this.A00;
        if (!u02.containsKey(obj)) {
            return false;
        }
        u02.remove(obj);
        return true;
    }
}
