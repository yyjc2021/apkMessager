package p000X;

/* loaded from: classes9.dex */
public final class MD7 extends MD9 {
    public final transient int A00;
    public final transient int A01;
    public final transient Object[] A02;

    public MD7(Object[] objArr, int i, int i2) {
        this.A02 = objArr;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.AbstractC50298OKt
    public final boolean A07() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC48727NNs.A01(i, this.A01);
        return AbstractC44810L6p.A0f(this.A02, i + i + this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
