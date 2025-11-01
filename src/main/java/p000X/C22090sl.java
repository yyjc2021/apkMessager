package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.0sl */
/* loaded from: classes.dex */
public final class C22090sl<T> extends C0NM<T> {
    public final List A00;

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000X.C0NM
    public int A0N() {
        return this.A00.size();
    }

    @Override // p000X.C0NM
    public Object A0O(int i) {
        return this.A00.remove(C0X7.A09(this, i));
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        this.A00.add(C0X7.A0A(this, i), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        return this.A00.get(C0X7.A09(this, i));
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        return new C21650s0(this, i);
    }

    @Override // p000X.C0NM, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        return this.A00.set(C0X7.A09(this, i), obj);
    }

    public C22090sl(List list) {
        this.A00 = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }
}
