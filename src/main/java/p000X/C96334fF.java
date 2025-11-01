package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.4fF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96334fF extends AbstractC50920Oh2 {
    @Override // p000X.AbstractC50920Oh2
    public QI2 A00(C96224f2 c96224f2) {
        Paw paw = new Paw(AbstractC93764aE.A0T(this, c96224f2), c96224f2);
        paw.A00 = C273518x.A00(65750);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paw;
    }

    @Override // p000X.AbstractC50920Oh2
    public boolean A01(C52617PqO c52617PqO) {
        C24750yX.A0G(c52617PqO, 0);
        EnumC96304fB enumC96304fB = c52617PqO.A01;
        C24750yX.A0G(enumC96304fB, 0);
        return enumC96304fB == EnumC96304fB.A0f || enumC96304fB == EnumC96304fB.A0Z || AbstractC156497Vj.A00(enumC96304fB);
    }
}
