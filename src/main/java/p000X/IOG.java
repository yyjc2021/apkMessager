package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IOG extends C1H4 {
    public C29X A00;

    public IOG() {
        C29Y c29y = C29X.A02;
        C24750yX.A0G(c29y, 1);
        this.A00 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A00;
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3l, null);
        Integer num = C0RG.A00;
        C61692qy c61692qyA0n = AbstractC22358AkJ.A0n(num, iA03);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0n);
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC36439HSu.A0R(new C38527IOu(AbstractC22363AkO.A0Q(null, num, 100.0f, 0), KP6.A00, false), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0d);
    }
}
