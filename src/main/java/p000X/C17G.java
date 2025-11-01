package p000X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.17G */
/* loaded from: classes.dex */
public final class C17G<V> extends AbstractC21160rC<V> implements Collection<V>, C0SL {
    public C0GK A00;

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.A00.A07();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.A00.A07();
        return super.retainAll(collection);
    }

    @Override // p000X.AbstractC21160rC
    public int A00() {
        return this.A00.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.A00.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new C16I(this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        C0GK c0gk = this.A00;
        c0gk.A07();
        int i = c0gk.length;
        while (true) {
            i--;
            if (i < 0) {
                return false;
            }
            if (c0gk.presenceArray[i] >= 0) {
                Object[] objArr = c0gk.valuesArray;
                C24750yX.A0F(objArr);
                if (C24750yX.areEqual(objArr[i], obj)) {
                    C0GK.A03(c0gk, i);
                    return true;
                }
            }
        }
    }

    @Override // p000X.AbstractC21160rC, java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        throw AnonymousClass001.A0p();
    }
}
