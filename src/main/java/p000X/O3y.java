package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O3y implements OVW {
    public OVW A00;

    @Override // p000X.OVW
    public final /* bridge */ /* synthetic */ Object A3Z() {
        MTC mtc = (MTC) this.A00.A3Z();
        C49914O3w c49914O3w = new C49914O3w();
        c49914O3w.A00 = mtc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49914O3w;
    }
}
