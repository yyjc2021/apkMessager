package p000X;

import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U08<K, V> extends AbstractC22560ta<K> implements Set<K>, C0SM {
    public U01 A00;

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
        U01 u01 = this.A00;
        C24750yX.A0G(u01, 1);
        Tx2 tx2 = new Tx2();
        tx2.A00 = new TxD(u01.A00, u01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tx2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        U01 u01 = this.A00;
        if (!u01.containsKey(obj)) {
            return false;
        }
        u01.remove(obj);
        return true;
    }
}
