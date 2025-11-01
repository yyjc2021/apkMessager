package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M7S extends M7E {

    /* renamed from: $t */
    public final int f2790$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M7S(C0L8 c0l8, NOo nOo, N0O n0o, NCU ncu, C46905MVr c46905MVr, int i) {
        super(ncu);
        this.f2790$t = i;
        C24750yX.A0G(nOo, 5);
        ((M7E) this).A03 = ncu;
        this.A04 = c46905MVr;
        ((M7E) this).A02 = n0o;
        ((M7E) this).A00 = c0l8;
        ((M7E) this).A01 = nOo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
