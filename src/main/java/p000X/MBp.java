package p000X;

/* loaded from: classes9.dex */
public final class MBp extends MBq {
    public static final MBq A02 = new MBp(new Object[0], 0);
    public final transient int A00;
    public final transient Object[] A01;

    public MBp(Object[] objArr, int i) {
        this.A01 = objArr;
        this.A00 = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHW.A01(i, this.A00);
        return AbstractC44810L6p.A0f(this.A01, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }
}
