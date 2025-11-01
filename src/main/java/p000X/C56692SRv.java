package p000X;

/* renamed from: X.SRv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56692SRv extends AbstractC56693SRw {
    public int A00;
    public final int A01;
    public final SS4 A02;

    public C56692SRv(SS4 ss4, int i) {
        int size = ss4.size();
        if (i > size) {
            throw new IndexOutOfBoundsException(NHY.A00(i, size, "index"));
        }
        this.A01 = size;
        this.A00 = i;
        this.A02 = ss4;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.A00 < this.A01;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.A00 > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        int i = this.A00;
        this.A00 = i + 1;
        return this.A02.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.A00;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        int i = this.A00 - 1;
        this.A00 = i;
        return this.A02.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.A00 - 1;
    }
}
