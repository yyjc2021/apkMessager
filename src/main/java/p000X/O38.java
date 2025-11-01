package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O38 implements OVQ {
    public static final O38 A01 = new O38();
    public final OVQ A00;

    public O38() {
        NC3 nc3 = new NC3();
        O3A o3a = new O3A();
        o3a.zza = nc3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = o3a;
    }

    @Override // p000X.OVQ
    public final /* bridge */ /* synthetic */ void DNf() {
        throw C0RU.createAndThrow();
    }
}
