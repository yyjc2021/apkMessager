package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DJU implements E7C {
    public final /* synthetic */ int A00;

    public DJU(int i) {
        this.A00 = i;
    }

    @Override // p000X.E7C
    public final C5XZ ALu(int i, int i2, int i3, boolean z) {
        int i4 = this.A00;
        C00 c00 = new C00(i, i2, i3, z);
        c00.A00 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c00;
    }
}
