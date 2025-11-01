package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.RXk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55023RXk<K, V> implements Set<K>, C0SI {
    public AbstractC56237Ryl A00;

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.A00.A06(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        if (!collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!this.A00.A06(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.A00.A01 == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return C0KN.A0E(new C55246Rdk(this, null, 1));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return this.A00.A01;
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C24750yX.A0X(this, objArr);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
