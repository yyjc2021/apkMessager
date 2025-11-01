package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: X.0kr */
/* loaded from: classes.dex */
public final class C17700kr implements List, Serializable, RandomAccess, C0SI {
    public static final C17700kr A00 = new C17700kr();
    public static final long serialVersionUID = -7390468764508069838L;

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return collection.isEmpty();
    }

    private final Object readResolve() {
        return A00;
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return (obj instanceof List) && ((List) obj).isEmpty();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0R("Empty list doesn't contain element at index ", '.', i));
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return 1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return C08550Fv.A00;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        if (i == 0) {
            return C08550Fv.A00;
        }
        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0V("Index: ", i));
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return 0;
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return this;
        }
        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(i, i2, "fromIndex: ", ", toIndex: "));
    }

    public String toString() {
        return "[]";
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int i) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C24750yX.A0X(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        return false;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        return -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return C08550Fv.A00;
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
