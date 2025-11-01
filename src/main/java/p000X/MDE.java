package p000X;

/* loaded from: classes9.dex */
public final class MDE extends MDF {
    public int A00;
    public final int A01;
    public final MD9 A02;

    public MDE(int i, int i2) {
        AbstractC48727NNs.A02(i2, i);
        this.A01 = i;
        this.A00 = i2;
    }

    private final Object A00(int i) {
        return this.A02.get(i);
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
        return A00(i);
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
        return A00(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.A00 - 1;
    }

    public MDE(MD9 md9, int i) {
        this(md9.size(), i);
        this.A02 = md9;
    }
}
