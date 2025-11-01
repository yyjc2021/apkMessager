package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.EvM */
/* loaded from: classes7.dex */
public final class C31895EvM extends C1H4 {
    public FbUserSession A00;
    public C32995Fgu A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C56822gc c56822gc;
        C24750yX.A0G(c479229a, 0);
        C32995Fgu c32995Fgu = this.A01;
        if (c32995Fgu == null) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A00;
        List list = c32995Fgu.A08;
        if (list == null) {
            c56822gc = null;
        } else {
            C56812gb c56812gb = new C56812gb(null, list);
            MigColorScheme migColorScheme = this.A02;
            Float fValueOf = Float.valueOf(60.0f);
            C29Y c29y = C29X.A02;
            c56822gc = new C56822gc(fbUserSession, AbstractC22363AkO.A0K(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), EnumC45451zD.A06, 0), migColorScheme, c56812gb, fValueOf, null, null, null, 3, 0, true, false);
        }
        c2h4A00.A00(c56822gc);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2q(c32995Fgu.A07);
        c2heA05.A2D(true);
        c2heA05.A2Y();
        c2heA05.A2U();
        c2heA05.A2p(this.A02);
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c2heA05, enumC45451zD);
        AbstractC165617oR.A1F(c2heA05, EnumC45451zD.A04);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s62, 0);
        c2heA052.A2s(true);
        AbstractC22358AkJ.A1P(c2heA052, c32995Fgu.A04);
        c2heA052.A2p(this.A02);
        c2heA052.A2Q();
        AbstractC165617oR.A1H(c2heA052, enumC45451zD);
        AbstractC165617oR.A1G(c2heA052, EnumC45451zD.A06);
        AbstractC93744aC.A1H(c2h4A00, c2heA052);
        C29Y c29y2 = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC22363AkO.A0J(null, enumC45451zD, 0), C0RG.A00, 100.0f, 0);
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C41681s6 c41681s63 = c2h4A002.A00;
        C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s63);
        c24068BZpA05.A2Q(fbUserSession);
        c24068BZpA05.A2T(c32995Fgu.A05);
        c24068BZpA05.A01.A03 = c32995Fgu.A00;
        MigColorScheme migColorScheme2 = this.A02;
        c24068BZpA05.A2R(migColorScheme2);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        AbstractC165617oR.A1G(c24068BZpA05, enumC45451zD2);
        c2h4A002.A00(c24068BZpA05.A2N());
        C24068BZp c24068BZpA052 = C25458Bww.A05(c41681s63);
        c24068BZpA052.A2Q(fbUserSession);
        c24068BZpA052.A2T(c32995Fgu.A06);
        AbstractC165607oQ.A1M(c24068BZpA052);
        EnumC112645Ps enumC112645Ps = EnumC112645Ps.A02;
        C25458Bww c25458Bww = c24068BZpA052.A01;
        c25458Bww.A05 = enumC112645Ps;
        c25458Bww.A03 = c32995Fgu.A01;
        c24068BZpA052.A2R(migColorScheme2);
        AbstractC165617oR.A1G(c24068BZpA052, enumC45451zD2);
        c2h4A002.A00(c24068BZpA052.A2N());
        return AbstractC165617oR.A0H(C2H5.A0D(c41681s62, c2h4A002, c29xA00), c41681s6, c2h4A00);
    }
}
