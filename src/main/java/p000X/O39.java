package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O39 implements OVQ {
    public static final O39 A01 = new O39();
    public final OVQ A00;

    public O39() {
        NC8 nc8 = new NC8();
        O3A o3a = new O3A();
        o3a.zza = nc8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = o3a;
    }

    @Override // p000X.OVQ
    public final /* bridge */ /* synthetic */ void DNf() {
        throw C0RU.createAndThrow();
    }
}
