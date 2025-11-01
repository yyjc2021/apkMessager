package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.4fO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96424fO extends AbstractC50920Oh2 {
    @Override // p000X.AbstractC50920Oh2
    public QI2 A00(C96224f2 c96224f2) {
        Pb1 pb1 = new Pb1(AbstractC93764aE.A0T(this, c96224f2), c96224f2);
        pb1.A01 = c96224f2;
        pb1.A00 = AbstractC93734aB.A0X();
        pb1.A02 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pb1;
    }

    @Override // p000X.AbstractC50920Oh2
    public boolean A01(C52617PqO c52617PqO) {
        C24750yX.A0G(c52617PqO, 0);
        if (this.A00.A03) {
            return AbstractC16250gj.A1H(EnumC96304fB.A0m, EnumC96304fB.A0p, EnumC96304fB.A0k, EnumC96304fB.A0l).contains(c52617PqO.A01);
        }
        return false;
    }
}
