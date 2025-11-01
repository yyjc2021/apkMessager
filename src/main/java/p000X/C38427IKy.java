package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IKy */
/* loaded from: classes8.dex */
public final class C38427IKy extends C1H4 {
    public long A00;
    public C29X A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0Q;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A00, 100.0f, 0);
        Integer num = C0RG.A01;
        AbstractC36440HSv.A16(c2h4A0V, C61672qw.A00(c29xA00, num, 100.0f, 0), enumC40032Iyw, null);
        Integer num2 = C0RG.A0Y;
        C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(C61682qx.A00(C61672qw.A00(null, num2, 1.0f, 1), C0RG.A08, 0, this.A00), num2, C2GD.ABSOLUTE, 1), num, 0.0d, 1);
        IKM ikm = new IKM();
        ikm.A00 = c29xA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(ikm, c41681s6, c2h4A0V, c29x);
    }
}
