package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M7T extends M7E {
    public final /* synthetic */ N0O A00;
    public final /* synthetic */ C46905MVr A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M7T(C0L8 c0l8, NOo nOo, N0O n0o, NCU ncu, C46905MVr c46905MVr) {
        super(ncu);
        this.A01 = c46905MVr;
        this.A00 = n0o;
        C24750yX.A0G(nOo, 5);
        ((M7E) this).A03 = ncu;
        this.A04 = c46905MVr;
        ((M7E) this).A02 = n0o;
        ((M7E) this).A00 = c0l8;
        ((M7E) this).A01 = nOo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
