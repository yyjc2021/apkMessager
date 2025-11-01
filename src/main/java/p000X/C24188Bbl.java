package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bbl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24188Bbl extends C1H4 {
    public FbUserSession A00;
    public C4N A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        C4N c4n = this.A01;
        int i = c4n.A02.A01;
        String strValueOf = i > 99 ? "99+" : String.valueOf(i);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C58H c58hA05 = C58G.A05(c41681s6);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = -189208833L;
        AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, 2132030299);
        c1083656wA0c.A01();
        c1083656wA0c.A07(AbstractC480029j.A09(c2h4A0V, strValueOf, 2132030300));
        MigColorScheme migColorScheme = this.A02;
        c1083656wA0c.A05(migColorScheme);
        float fA04 = AbstractC81593qX.A04(AbstractC22358AkJ.A0E(c41681s6), 10.0f);
        int iBCk = this.A02.BCk();
        float f = fA04;
        if (c4n.A02.A00 > 0) {
            f = 0.0f;
        }
        c1083656wA0c.A02(new C5EA(iBCk, fA04, f));
        ImmutableList.Builder builder = ImmutableList.builder();
        C24750yX.A0G(migColorScheme, 0);
        AbstractC22601AoK.A02(c58hA05, c1083656wA0c, migColorScheme, builder, "");
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c58hA05, enumC45451zD);
        AbstractC165617oR.A1L(c58hA05, new C22732Aqe(33, c2h4A0V, this, fbUserSession));
        c58hA05.A1d(AbstractC165607oQ.A0b(new C29969E3k(30, fbUserSession, this)));
        c2h4A0V.A00(c58hA05.A2N());
        if (this.A01.A02.A00 > 0) {
            C58H c58hA052 = C58G.A05(c41681s6);
            LightColorScheme.A00();
            MigColorScheme migColorScheme2 = this.A02;
            C24750yX.A0G(migColorScheme2, 0);
            c58hA052.A2P(new C1087458v(migColorScheme2, 0, 0, 0, 0));
            AbstractC165617oR.A1H(c58hA052, enumC45451zD);
            c2h4A0V.A00(c58hA052.A2N());
        }
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
