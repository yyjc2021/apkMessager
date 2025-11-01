package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bg8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24459Bg8 extends C1H4 {
    public FbUserSession A00;
    public EnumC25886CIg A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function2 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29172DoJ.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29174DoL.A00);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29173DoK.A00, new Object[0]);
        C29Y c29y = C29X.A02;
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC22361AkM.A0d(num, iBHB), num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0V, 2132018457);
        MigColorScheme migColorScheme = this.A02;
        dbaA01.A0B(migColorScheme);
        dbaA01.A05 = AbstractC165627oS.A1Y(c2jgA00);
        DBA.A08(dbaA01, c2jgA002, this, 5);
        C93954aZ c93954aZA09 = dbaA01.A09();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2b(true);
        c93934aXA05.A2Z(false);
        AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V, 2132018460);
        c93934aXA05.A2Q();
        c93934aXA05.A2V(new C28262DSi(this.A03, 4));
        c93934aXA05.A2a(false);
        c93934aXA05.A2T(migColorScheme);
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA05, c93954aZA09);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s62);
        c24072BZtA05.A2S(this.A02);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0U = true;
        c25503Bxf.A05 = 30;
        C24072BZt.A07(c24072BZtA05, c2h4A0V, this.A01 == EnumC25886CIg.A02 ? 2132018458 : 2132018459);
        C24072BZt.A08(c24072BZtA05, new C29972E3n(45, c2jgA002, c2jgA00, this));
        c24072BZtA05.A01.A04 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24072BZtA05.A1m(c57162hE);
        AbstractC22355AkG.A1H(c24072BZtA05, C22403Al3.A02(c2h4A0V, c57162hE, 29));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c24072BZtA05.A01.A01 = enumC45451zD.A00();
        AbstractC165617oR.A1H(c24072BZtA05, enumC45451zD);
        AbstractC93744aC.A1E(c24072BZtA05, EnumC45451zD.A06);
        AbstractC165617oR.A1G(c24072BZtA05, EnumC45451zD.A04);
        return AbstractC165607oQ.A0Y(C24072BZt.A06(c24072BZtA05), c41681s6, c2h4A0V, c29xA0a);
    }
}
