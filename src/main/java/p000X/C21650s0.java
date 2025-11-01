package p000X;

import java.util.ListIterator;

/* renamed from: X.0s0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21650s0 implements ListIterator, C0SI {
    public final ListIterator A00;
    public final /* synthetic */ C22090sl A01;

    public C21650s0(C22090sl c22090sl, int i) {
        this.A01 = c22090sl;
        this.A00 = c22090sl.A00.listIterator(C0X7.A0A(c22090sl, i));
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        ListIterator listIterator = this.A00;
        listIterator.add(obj);
        listIterator.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasPrevious();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.A00.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        return this.A00.previous();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        C22090sl c22090sl = this.A01;
        return C24750yX.A02(c22090sl) - this.A00.previousIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return this.A00.next();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        C22090sl c22090sl = this.A01;
        return C24750yX.A02(c22090sl) - this.A00.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        this.A00.remove();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        this.A00.set(obj);
    }
}
