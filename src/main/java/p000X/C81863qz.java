package p000X;

import androidx.collection.SetWrapper$iterator$1;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.3qz */
/* loaded from: classes3.dex */
public class C81863qz<E> implements Set<E>, C0SI {
    public final AbstractC56240Ryp A00;

    public C81863qz(AbstractC56240Ryp abstractC56240Ryp) {
        this.A00 = abstractC56240Ryp;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        throw AnonymousClass001.A0q(AnonymousClass000.A00(11));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw AnonymousClass001.A0q(AnonymousClass000.A00(11));
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw AnonymousClass001.A0q(AnonymousClass000.A00(11));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.A00.A05(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            if (!this.A00.A05(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C81863qz) obj).A00);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.A00.A01 == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return C0KN.A0E(new SetWrapper$iterator$1(this, null));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw AnonymousClass001.A0q(AnonymousClass000.A00(11));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw AnonymousClass001.A0q(AnonymousClass000.A00(11));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass001.A0q(AnonymousClass000.A00(11));
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return this.A00.A01;
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        return C04q.A01(this, objArr);
    }

    public String toString() {
        return this.A00.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
