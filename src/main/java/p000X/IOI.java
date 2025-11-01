package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IOI extends C1H4 {
    public float A00 = 50.0f;

    public IOI() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, this.A00, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iA03 = AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2W, null);
        long jA07 = AbstractC22357AkI.A07();
        C29X c29xA00 = C61682qx.A00(AbstractC36438HSt.A0i(null, zA1b ? 1 : 0, jA07), C0RG.A00, zA1b ? 1 : 0, jA07);
        C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V.A00, zA1b ? 1 : 0);
        c1071951tA05.A2P(iA03);
        AbstractC49322Fi.A00(c1071951tA05, c29xA00);
        c1071951tA05.A0D();
        C1071851s c1071851s = c1071951tA05.A01;
        C24750yX.A0C(c1071851s);
        return AbstractC36439HSu.A0R(c1071851s, c41681s6, c2h4A0V, c29xA0d);
    }
}
