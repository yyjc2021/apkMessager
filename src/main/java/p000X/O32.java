package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O32 implements OVP {
    public static final O32 A01 = new O32();
    public final OVP A00;

    public O32() {
        C48605NBx c48605NBx = new C48605NBx();
        LG1 lg1 = new LG1();
        lg1.zza = c48605NBx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = lg1;
    }

    @Override // p000X.OVP
    public final /* bridge */ /* synthetic */ Object DNX() {
        return this.A00.DNX();
    }
}
