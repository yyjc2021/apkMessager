package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BiC */
/* loaded from: classes6.dex */
public final class C24587BiC extends C1H4 {
    public FbUserSession A00;
    public C23351B4x A01;
    public MigColorScheme A02;
    public InterfaceC36401HRb A03;
    public InterfaceC78183kB A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), C29803Dyk.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        DBA dbaA00 = DBA.A00();
        MigColorScheme migColorScheme = this.A02;
        dbaA00.A0B(migColorScheme);
        DBA.A06(dbaA00, c2h4A0V, 2132020378);
        dbaA00.A05 = true;
        DBA.A05(c93934aXA0X, dbaA00, this, 41);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2a(zA1b);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0X, this.A03);
        InterfaceC78183kB interfaceC78183kB = this.A04;
        if (interfaceC78183kB != null) {
            FbUserSession fbUserSession = this.A00;
            C53292Zf c53292Zf = AbstractC53282Ze.A00;
            C24750yX.A0D(c53292Zf);
            MigColorScheme migColorScheme2 = this.A02;
            C29X c29xA0I = AbstractC22363AkO.A0I(C61692qy.A01(null, num, C28u.CENTER, 1), EnumC45451zD.A06, zA1b ? 1 : 0);
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            c2h4A0V.A00(new C53312Zh(fbUserSession, c29xA0I, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme2, interfaceC78183kB, null, null, null));
        }
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2h(2132020379);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1F(c2heA05, enumC45451zD);
        AbstractC93744aC.A1D(c2heA05, enumC45451zD);
        c2heA05.A2Q();
        c2heA05.A2p(this.A02);
        c2heA05.A2U();
        c2heA05.A2D(true);
        c2heA05.A2a();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, zA1b ? 1 : 0);
        c2heA0e.A2h(2132020375);
        AbstractC165617oR.A1F(c2heA0e, EnumC45451zD.A04);
        AbstractC93744aC.A1D(c2heA0e, enumC45451zD);
        c2heA0e.A2Q();
        c2heA0e.A2p(this.A02);
        c2heA0e.A2V();
        c2heA0e.A2D(true);
        c2heA0e.A2Z();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        C24073BZu c24073BZuA05 = C25502Bxe.A05(c41681s62);
        c24073BZuA05.A2U(this.A00);
        c24073BZuA05.A2W(EnumC25925CJx.A02);
        c24073BZuA05.A2X(this.A02);
        c24073BZuA05.A01.A02 = 16385;
        c24073BZuA05.A2M(true);
        c24073BZuA05.A2Z(AbstractC480029j.A08(c2h4A0V, 2132020377));
        AbstractC93744aC.A1D(c24073BZuA05, enumC45451zD);
        c24073BZuA05.A2Y(this.A05);
        C24073BZu.A0B(c24073BZuA05, C29968E3j.A00(this, 3));
        C24073BZu.A07(c2h4A0V, c24073BZuA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0W);
    }
}
