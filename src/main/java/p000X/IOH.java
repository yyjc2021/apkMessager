package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IOH extends C1H4 {
    public float A00 = 50.0f;

    public IOH() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, this.A00, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0X;
        return AbstractC36439HSu.A0R(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39688ItG.A00(AbstractC165627oS.A0F()), "Something went wrong. Please try again later.", null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}
