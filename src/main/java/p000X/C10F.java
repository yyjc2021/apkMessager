package p000X;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* renamed from: X.10F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C10F implements ListIterator, C0SI {
    public int A00;
    public int A01;
    public int A02;
    public C10J A03;

    private final void A00() {
        if (((AbstractList) this.A03.root).modCount != this.A00) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.A01 < this.A03.length;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.A01 > 0;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.A01;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.A01 - 1;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        A00();
        C10J c10j = this.A03;
        int i = this.A01;
        this.A01 = i + 1;
        c10j.add(i, obj);
        this.A02 = -1;
        this.A00 = ((AbstractList) c10j).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        A00();
        int i = this.A01;
        C10J c10j = this.A03;
        if (i >= c10j.length) {
            throw AnonymousClass001.A14();
        }
        this.A01 = i + 1;
        this.A02 = i;
        return c10j.backing[c10j.offset + i];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        A00();
        int i = this.A01;
        if (i <= 0) {
            throw AnonymousClass001.A14();
        }
        int i2 = i - 1;
        this.A01 = i2;
        this.A02 = i2;
        C10J c10j = this.A03;
        return c10j.backing[c10j.offset + i2];
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        A00();
        int i = this.A02;
        if (i == -1) {
            throw AnonymousClass001.A0P("Call next() or previous() before removing element from the iterator.");
        }
        C10J c10j = this.A03;
        c10j.remove(i);
        this.A01 = this.A02;
        this.A02 = -1;
        this.A00 = ((AbstractList) c10j).modCount;
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        A00();
        int i = this.A02;
        if (i == -1) {
            throw AnonymousClass001.A0P("Call next() or previous() before replacing element from the iterator.");
        }
        this.A03.set(i, obj);
    }
}
