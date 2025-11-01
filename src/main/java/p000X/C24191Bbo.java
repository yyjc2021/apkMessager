package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bbo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24191Bbo extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public C52082Sn A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C22539AnJ c22539AnJA0c = AbstractC22358AkJ.A0c();
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        C27792D4l c27792D4lA03 = c22539AnJA0c.A03(this.A00);
        c27792D4lA03.A01 = EnumC26023CNx.A05;
        c27792D4lA03.A00 = CO3.A01;
        c27792D4lA03.A01();
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165627oS.A0E()), 0, Double.doubleToRawLongBits(76.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0j = AbstractC22359AkK.A0j(c41681s62, false);
        AbstractC165607oQ.A1S(c2heA0j, c2h4A0V, 2132032078);
        c2heA0j.A2Y();
        c2heA0j.A2V();
        c2heA0j.A2R();
        c2heA0j.A2D(true);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j);
        C2HE c2heA0j2 = AbstractC22359AkK.A0j(c41681s62, false);
        AbstractC165607oQ.A1S(c2heA0j2, c2h4A0V, 2132032083);
        c2heA0j2.A2c();
        c2heA0j2.A2V();
        c2heA0j2.A2R();
        c2heA0j2.A2D(true);
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0j2);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132032088);
        C89744Gn c89744GnA0b = this.A01;
        if (c89744GnA0b == null) {
            c89744GnA0b = AbstractC165607oQ.A0b(new C29706Dwz(21, c2h4A0V, this));
        }
        return AbstractC165607oQ.A0Z(new C25096BqP(null, c89744GnA0b, AbstractC22362AkN.A0K(null, 16.0d, 0), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, strA08, null, true), c41681s6, c2h4A0V, c29xA0L);
    }
}
