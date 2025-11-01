package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.4fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96354fH extends AbstractC50920Oh2 {
    @Override // p000X.AbstractC50920Oh2
    public QI2 A00(C96224f2 c96224f2) {
        Pax pax = new Pax(AbstractC93764aE.A0T(this, c96224f2), c96224f2);
        pax.A00 = AbstractC93734aB.A0X();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pax;
    }

    @Override // p000X.AbstractC50920Oh2
    public boolean A01(C52617PqO c52617PqO) {
        C24750yX.A0G(c52617PqO, 0);
        return c52617PqO.A01 == EnumC96304fB.A0P;
    }
}
