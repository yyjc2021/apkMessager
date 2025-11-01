package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DJT implements E7C {
    public final /* synthetic */ int A00;

    public DJT(int i) {
        this.A00 = i;
    }

    @Override // p000X.E7C
    public final C5XZ ALu(int i, int i2, int i3, boolean z) {
        int i4 = this.A00;
        C25647Bzz c25647Bzz = new C25647Bzz(i, i2, i3, z);
        c25647Bzz.A00 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25647Bzz;
    }
}
