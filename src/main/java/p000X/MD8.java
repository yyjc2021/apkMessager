package p000X;

/* loaded from: classes9.dex */
public final class MD8 extends MD9 {
    public static final MD9 A02 = new MD8(new Object[0], 0);
    public final transient Object[] A00;
    public final transient int A01;

    public MD8(Object[] objArr, int i) {
        this.A00 = objArr;
        this.A01 = i;
    }

    @Override // p000X.AbstractC50298OKt
    public final int A04() {
        return this.A01;
    }

    @Override // p000X.AbstractC50298OKt
    public final int A05() {
        return 0;
    }

    @Override // p000X.AbstractC50298OKt
    public final Object[] A06() {
        return this.A00;
    }

    @Override // p000X.AbstractC50298OKt
    public final boolean A07() {
        return false;
    }

    @Override // p000X.MD9, p000X.AbstractC50298OKt
    public final int A08(Object[] objArr) {
        Object[] objArr2 = this.A00;
        int i = this.A01;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC48727NNs.A01(i, this.A01);
        return AbstractC44810L6p.A0f(this.A00, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A01;
    }
}
