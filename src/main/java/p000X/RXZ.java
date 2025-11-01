package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class RXZ<T> implements List<T>, C0KQ {
    public final int A00;
    public final /* synthetic */ C06E A01 = new C06E();

    public RXZ(int i) {
        this.A00 = i;
    }

    public final void A00(Object obj) {
        if (size() >= this.A00) {
            remove(0);
        }
        add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        return this.A01.add(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return this.A01.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.A01.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.A01.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return this.A01.containsAll(collection);
    }

    @Override // java.util.List
    public Object get(int i) {
        return this.A01.get(i);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.A01.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.A01.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.A01.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.A01.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        return this.A01.listIterator(i);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i) {
        return this.A01.remove(i);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return this.A01.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return this.A01.retainAll(collection);
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        return this.A01.set(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return this.A01.size();
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        return this.A01.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C24750yX.A0X(this, objArr);
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        this.A01.add(i, obj);
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        C24750yX.A0G(collection, 1);
        return this.A01.addAll(i, collection);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return this.A01.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        return this.A01.remove(obj);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
