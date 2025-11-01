package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SS2 extends SS4 {
    public static final SS4 A02;
    public transient int A00;
    public transient Object[] A01;

    static {
        SS2 ss2 = new SS2();
        ss2.A01 = new Object[0];
        ss2.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = ss2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHY.A01(i, this.A00);
        Object obj = this.A01[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }
}
