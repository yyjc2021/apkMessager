package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.4fE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96324fE extends AbstractC50920Oh2 {
    @Override // p000X.AbstractC50920Oh2
    public QI2 A00(C96224f2 c96224f2) {
        C7MW c7mw = new C7MW(AbstractC93764aE.A0T(this, c96224f2), c96224f2);
        C157277Ze c157277Ze = new C157277Ze();
        c157277Ze.A01 = null;
        c157277Ze.A02 = null;
        c157277Ze.A00 = null;
        c7mw.A00 = c157277Ze;
        c7mw.A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7mw;
    }

    @Override // p000X.AbstractC50920Oh2
    public boolean A01(C52617PqO c52617PqO) {
        C24750yX.A0G(c52617PqO, 0);
        if (this.A00.A04) {
            return AbstractC16250gj.A1H(EnumC96304fB.A0K, EnumC96304fB.A0O, EnumC96304fB.A0M, EnumC96304fB.A0N).contains(c52617PqO.A01);
        }
        return false;
    }
}
