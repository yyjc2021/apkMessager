package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MCY extends AbstractC46508MCa {
    public static final AbstractC46508MCa A02;
    public transient int A00;
    public transient Object[] A01;

    static {
        MCY mcy = new MCY();
        mcy.A01 = new Object[0];
        mcy.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = mcy;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHX.A01(i, this.A00);
        return AbstractC44810L6p.A0f(this.A01, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }
}
