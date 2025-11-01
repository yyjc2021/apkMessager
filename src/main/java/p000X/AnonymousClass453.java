package p000X;

import java.util.ListIterator;

/* renamed from: X.453, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class AnonymousClass453 extends AbstractC90804Lq implements ListIterator {
    @Override // java.util.ListIterator
    public void add(Object element) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.A00).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.A00).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return A00(((ListIterator) this.A00).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.A00).previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object element) {
        throw AnonymousClass001.A0p();
    }
}
