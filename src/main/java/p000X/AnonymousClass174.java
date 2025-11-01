package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.174 */
/* loaded from: classes.dex */
public final class AnonymousClass174<E> extends AbstractC22560ta<E> implements Set<E>, C0SM {
    public C0GK A00;

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.A00.A07();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.A00.A07();
        return super.retainAll(collection);
    }

    @Override // p000X.AbstractC22560ta
    public int A01() {
        return this.A00.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.A00.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new C0GL(this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        C0GK c0gk = this.A00;
        c0gk.A07();
        int iA00 = C0GK.A00(obj, c0gk);
        if (iA00 < 0) {
            return false;
        }
        C0GK.A03(c0gk, iA00);
        return true;
    }

    @Override // p000X.AbstractC22560ta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        throw AnonymousClass001.A0p();
    }
}
