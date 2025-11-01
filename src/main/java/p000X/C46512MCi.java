package p000X;

/* renamed from: X.MCi */
/* loaded from: classes9.dex */
public final class C46512MCi extends AbstractC46513MCj {
    public static final AbstractC46513MCj A02 = new C46512MCi(new Object[0], 0);
    public final transient int A00;
    public final transient Object[] A01;

    public C46512MCi(Object[] objArr, int i) {
        this.A01 = objArr;
        this.A00 = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NMk.A01(i, this.A00);
        return AbstractC44810L6p.A0f(this.A01, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }
}
