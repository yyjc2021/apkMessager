package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BgA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24461BgA extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function1 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        int i = AbstractC93944aY.A00;
        DBA dbaA01 = DBA.A01(c2h4A0V, 2132018457);
        DBA.A07(dbaA01, this, 15);
        MigColorScheme migColorScheme = this.A01;
        dbaA01.A0B(migColorScheme);
        dbaA01.A05 = true;
        C93954aZ c93954aZA09 = dbaA01.A09();
        C41681s6 c41681s6 = c2h4A0V.A00;
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
        c93934aXA0l.A2a(false);
        c93934aXA0l.A2W(c93954aZA09);
        c93934aXA0l.A2b(true);
        AbstractC22354AkF.A1W(c93934aXA0l, c2h4A0V, 2132031051);
        C28261DSh.A01(c2h4A0V, c93934aXA0l, this, 14);
        C29Y c29y = C29X.A02;
        AnonymousClass271 anonymousClass271A0J = null;
        C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0)), AbstractC165607oQ.A0r(0, AbstractC22357AkI.A05()), 0, AbstractC165627oS.A0E());
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V2);
        c53eA0L.A2S(new C5M2(AbstractC480029j.A07(c2h4A0V2, C01892.f3532xc74d1ead)));
        c53eA0L.A0V(1.9f);
        AbstractC22358AkJ.A1D(AbstractC22352AkD.A0F(c53eA0L), c41681s6, c2h4A0V2, c2h4A0V, c29xA0L);
        FbUserSession fbUserSession = this.A00;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031050);
        boolean z = this.A04;
        if (strA08.length() != 0) {
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0E;
            MigColorScheme migColorScheme2 = this.A01;
            C57C c57cA02 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme2, "Icon for AI profile", 0);
            C5BJ c5bjA00 = D12.A00(migColorScheme2, strA08, "Toggle to enable an AI profile", z);
            DAl dAlA01 = DAl.A01();
            dAlA01.A03 = c57cA02;
            dAlA01.A08(strA08);
            dAlA01.A05 = c5bjA00;
            C25292Btt c25292BttA00 = C1086558m.A00(fbUserSession, c41681s6, DAl.A02(dAlA01, migColorScheme2));
            C24750yX.A0C(c25292BttA00);
            C57A c57aA0V = AbstractC22364AkP.A0V(new DRE(1, this, z), migColorScheme2);
            C29X c29xA0U = AbstractC22360AkL.A0U(null, C0RG.A01, 1);
            anonymousClass271A0J = AbstractC165617oR.A0J(C5E0.A00(fbUserSession, c25292BttA00, c57aA0V), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0U);
        }
        c2h4A0V.A00(anonymousClass271A0J);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031047);
        C2HE c2heA0X = AbstractC22364AkP.A0X(c2h4A0V);
        AbstractC22364AkP.A17(this.A01, c2heA0X, strA082);
        c2heA0X.A10(62.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1B(c2heA0X, enumC45451zD);
        c2h4A0V.A00(c2heA0X.A2N());
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132031048);
        C2HE c2heA0X2 = AbstractC22364AkP.A0X(c2h4A0V);
        AbstractC22364AkP.A17(this.A01, c2heA0X2, strA083);
        c2heA0X2.A10(62.0f);
        AbstractC165617oR.A1B(c2heA0X2, enumC45451zD);
        C2HE c2heA0e = AbstractC22353AkE.A0e(c2heA0X2.A2N(), c41681s6, c2h4A0V, 0);
        c2heA0e.A2p(this.A01);
        AbstractC165627oS.A1O(c2heA0e, AbstractC480029j.A08(c2h4A0V, 2132031049));
        c2heA0e.A10(62.0f);
        AbstractC165617oR.A1D(c2heA0e, EnumC45451zD.A06);
        c2heA0e.A0x(100.0f);
        c2heA0e.A2S();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
