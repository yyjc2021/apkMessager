package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DJV implements E7C {
    public static final DJV A00 = new DJV();

    @Override // p000X.E7C
    public final C5XZ ALu(int i, int i2, int i3, boolean z) {
        C01 c01 = new C01(i, i2, i3, z);
        c01.A00 = 12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c01;
    }
}
