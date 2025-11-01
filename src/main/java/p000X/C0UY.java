package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.0UY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UY extends AbstractC09230Jo {
    public int A00;
    public InterfaceC17500kW A01;

    @Override // p000X.AbstractC09230Jo
    public Object A05(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg) {
        OQZ oqzA00 = AbstractC42931uZ.A00(this.A00);
        Object objCollect = this.A01.collect(new C0UZ((InterfaceC880948m) interfaceC09350Kg.getContext().get(InterfaceC880948m.A00), c4ky, new C0BA(c4ky), oqzA00), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }

    @Override // p000X.AbstractC09230Jo
    public String A06() {
        return AbstractC10760Rg.A0V("concurrency=", this.A00);
    }

    @Override // p000X.AbstractC09230Jo
    public C4CZ A07(C4D0 c4d0) {
        return AbstractC85313yE.A01(this.A02, new C07390Aq(null, this), c4d0, super.A00);
    }

    @Override // p000X.AbstractC09230Jo
    public AbstractC09230Jo A09(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        InterfaceC17500kW interfaceC17500kW = this.A01;
        int i2 = this.A00;
        C0UY c0uy = new C0UY(num, interfaceC09530Lf, i);
        c0uy.A01 = interfaceC17500kW;
        c0uy.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0uy;
    }
}
