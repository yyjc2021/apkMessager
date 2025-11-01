package p000X;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* renamed from: X.09N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09N implements ListIterator, C0SI {
    public int A00;
    public int A01;
    public int A02 = -1;
    public final C09H A03;

    private final void A00() {
        if (((AbstractList) this.A03).modCount != this.A00) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        int i = this.A01;
        C09H c09h = this.A03;
        C09H c09h2 = C09H.A00;
        return i < c09h.length;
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

    public C09N(C09H c09h, int i) {
        this.A03 = c09h;
        this.A01 = i;
        this.A00 = ((AbstractList) c09h).modCount;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        A00();
        C09H c09h = this.A03;
        int i = this.A01;
        this.A01 = i + 1;
        c09h.add(i, obj);
        this.A02 = -1;
        this.A00 = ((AbstractList) c09h).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        A00();
        int i = this.A01;
        C09H c09h = this.A03;
        C09H c09h2 = C09H.A00;
        if (i >= c09h.length) {
            throw AnonymousClass001.A14();
        }
        this.A01 = i + 1;
        this.A02 = i;
        return c09h.backing[i];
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
        C09H c09h = this.A03;
        C09H c09h2 = C09H.A00;
        return c09h.backing[i2];
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        A00();
        int i = this.A02;
        if (i == -1) {
            throw AnonymousClass001.A0P("Call next() or previous() before removing element from the iterator.");
        }
        C09H c09h = this.A03;
        c09h.remove(i);
        this.A01 = this.A02;
        this.A02 = -1;
        this.A00 = ((AbstractList) c09h).modCount;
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
