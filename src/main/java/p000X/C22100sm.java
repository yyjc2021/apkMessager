package p000X;

import java.util.ListIterator;

/* renamed from: X.0sm */
/* loaded from: classes.dex */
public final class C22100sm implements ListIterator, C0SI {
    public final ListIterator A00;
    public final /* synthetic */ C22190sv A01;

    public C22100sm(C22190sv c22190sv, int i) {
        this.A01 = c22190sv;
        this.A00 = c22190sv.A00.listIterator(C0X7.A0A(c22190sv, i));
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
        C22190sv c22190sv = this.A01;
        return C24750yX.A02(c22190sv) - this.A00.previousIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return this.A00.next();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        C22190sv c22190sv = this.A01;
        return C24750yX.A02(c22190sv) - this.A00.nextIndex();
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw AnonymousClass002.A0B();
    }
}
