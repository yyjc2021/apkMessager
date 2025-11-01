package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BeG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24343BeG extends C1H4 {
    public FbUserSession A00;
    public C33731Fug A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29271Dpw.A00, AbstractC22355AkG.A1b(c479229a));
        C29Y c29y = C29X.A02;
        boolean z = this.A03;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(z ? migColorScheme.AlR() : migColorScheme.BHB()), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
        c58hA0X.A27("EXTERNAL_LINK_VIEW_TAG");
        c58hA0X.A0T();
        AbstractC165617oR.A1L(c58hA0X, C29968E3j.A00(this, 27));
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        MigColorScheme migColorScheme2 = this.A02;
        c1083656wA0c.A05(migColorScheme2);
        c1083656wA0c.A03 = AbstractC27714D0z.A01(AbstractC480029j.A08(c2h4A0V, 2132022446), c45761zk.A04(EnumC34131dQ.A4j), migColorScheme2.CsG(EnumC41021qm.A07), migColorScheme2.CsG(C29V.A09));
        AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, 2132022448);
        c1083656wA0c.A01();
        AbstractC22354AkF.A1Q(c58hA0X, c1083656wA0c);
        AbstractC165617oR.A1H(c58hA0X, EnumC45451zD.A03);
        return AbstractC165607oQ.A0Y(c58hA0X.A2N(), c41681s6, c2h4A0V, c29xA0V);
    }
}
