package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bkx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24758Bkx extends C1H4 {
    public FbUserSession A00;
    public EA7 A01;
    public MigColorScheme A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C58G c58gA2N;
        int i;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C22592AoB.A00(this, 25));
        C41681s6 c41681s6 = c479229a.A06;
        C58G c58gA2N2 = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A08) {
            C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = -254298019L;
            AbstractC22354AkF.A1U(c1083656wA0c, c479229a, this.A04 ? 2132033207 : 2132025476);
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
            if (!this.A03) {
                i = 2132031668;
                if (zA1Y) {
                    i = 2132031669;
                }
            } else if (this.A04) {
                i = 2132033209;
                if (zA1Y) {
                    i = 2132033210;
                }
            } else {
                i = 2132025486;
            }
            AbstractC22743Aqr.A02(c1083656wA0c, AbstractC480029j.A08(c479229a, i));
            boolean zA1Y2 = AbstractC165627oS.A1Y(c2jgA00);
            MigColorScheme migColorScheme = this.A02;
            AbstractC22355AkG.A1S(c1083656wA0c, D12.A00(migColorScheme, "ALLOW_MEMBERS_TO_MANAGE_REQUESTS_TOGGLE_ID", "", zA1Y2));
            c1083656wA0c.A05(migColorScheme);
            DRR.A00(c1083656wA0c, c2jgA00, this, 9);
            AbstractC22354AkF.A1Q(c58hA0X, c1083656wA0c);
            C29Y c29y = C29X.A02;
            AbstractC22360AkL.A1D(c58hA0X, null, C0RG.A00, C29964E3f.A00(this, 5));
            c58gA2N = c58hA0X.A2N();
        } else {
            c58gA2N = null;
        }
        c2h4A0V.A00(c58gA2N);
        if (this.A07) {
            C58H c58hA0X2 = AbstractC22353AkE.A0X(c2h4A0V);
            C27789D4g c27789D4g = new C27789D4g();
            C27789D4g.A00(c27789D4g, c2h4A0V, 2132025484);
            c27789D4g.A03 = this.A02;
            if (this.A06) {
                c27789D4g.A04 = AbstractC480029j.A08(c2h4A0V, 2132025091);
                c27789D4g.A07 = true;
                c27789D4g.A01 = DFG.A00(this, 67);
            }
            c58hA0X2.A2P(c27789D4g.A01());
            c58gA2N2 = c58hA0X2.A2N();
        }
        return AbstractC165617oR.A0H(c58gA2N2, c41681s6, c2h4A0V);
    }
}
