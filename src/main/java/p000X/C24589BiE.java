package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiE */
/* loaded from: classes6.dex */
public final class C24589BiE extends C1H4 {
    public FbUserSession A00;
    public C26804Cjp A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        boolean z = this.A05;
        MigColorScheme migColorScheme = this.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(C0RG.A00, z ? migColorScheme.AlR() : migColorScheme.BHB()));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c2h4A0V.A00);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c24072BZtA05, enumC45451zD);
        AbstractC165617oR.A1G(c24072BZtA05, enumC45451zD);
        c24072BZtA05.A01.A04 = 16;
        c24072BZtA05.A2S(this.A02);
        C24072BZt.A07(c24072BZtA05, c2h4A0V, 2132022449);
        C24072BZt.A08(c24072BZtA05, C29968E3j.A00(this, 25));
        c24072BZtA05.A01.A0A = AbstractC165607oQ.A0b(C29968E3j.A00(this, 26));
        BRX brx = this.A04 ? new BRX(AbstractC480029j.A08(c2h4A0V, 2132022447), true) : null;
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0J = brx;
        c25503Bxf.A0M = this.A03;
        return AbstractC165607oQ.A0Y(C24072BZt.A06(c24072BZtA05), c41681s6, c2h4A0V, c29xA0d);
    }
}
