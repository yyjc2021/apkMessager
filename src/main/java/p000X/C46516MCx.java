package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.MCx */
/* loaded from: classes9.dex */
public final class C46516MCx extends AbstractC46518MCz {
    public static final AbstractC46518MCz A02;
    public transient int A00;
    public transient Object[] A01;

    static {
        C46516MCx c46516MCx = new C46516MCx();
        c46516MCx.A01 = new Object[0];
        c46516MCx.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c46516MCx;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NHZ.A01(i, this.A00);
        return AbstractC44810L6p.A0f(this.A01, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A00;
    }
}
