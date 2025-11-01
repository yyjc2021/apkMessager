package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ew6 */
/* loaded from: classes7.dex */
public final class C31940Ew6 extends C1H4 {
    public FbUserSession A00;
    public C34212GCs A01;
    public S2B A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C93954aZ c93954aZA09;
        C24750yX.A0G(c479229a, 0);
        C34212GCs c34212GCs = this.A01;
        C32968FgF c32968FgF = c34212GCs.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        if (c32968FgF != null) {
            EnumC34121dP enumC34121dP = c32968FgF.A01 ? EnumC34121dP.A02 : EnumC34121dP.A03;
            C41681s6 c41681s62 = c2h4A00.A00;
            C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
            c93934aXA0X.A2X(c32968FgF.A00);
            c93934aXA0X.A2U(enumC34121dP);
            c93934aXA0X.A2V(this.A04);
            c93934aXA0X.A2a(!this.A05);
            MigColorScheme migColorScheme = this.A03;
            c93934aXA0X.A2T(migColorScheme);
            if (this.A06) {
                int i = AbstractC93944aY.A00;
                DBA dba = new DBA(c41681s62.A0K(2132021608));
                dba.A03 = c41681s62.A0K(2132021608);
                dba.A0B(migColorScheme);
                S2B s2b = this.A02;
                if (s2b != null) {
                    dba.A01 = s2b;
                }
                c93954aZA09 = dba.A09();
            } else {
                c93954aZA09 = null;
            }
            c93934aXA0X.A2W(c93954aZA09);
            c2h4A00.A00(c93934aXA0X.A2N());
        }
        if (c34212GCs.A04) {
            C28u c28u = C28u.CENTER;
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
            C41681s6 c41681s63 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s63);
            c2h4A002.A00(new C24936Bnp(null, EnumC45781zm.A02, this.A03, null));
            c1gbA2N = C2H5.A0l(c41681s63, c2h4A002, c29xA00, c28u, enumC49622Gn);
        } else {
            C31881Euy c31881EuyA05 = C32014Exa.A05(c2h4A00.A00);
            c31881EuyA05.A2R(this.A00);
            AbstractC22353AkE.A1G(c31881EuyA05, this.A03);
            c31881EuyA05.A2S(c34212GCs.A01);
            c31881EuyA05.A0Y(1.0f);
            c1gbA2N = c31881EuyA05.A2N();
        }
        return AbstractC165617oR.A0H(c1gbA2N, c41681s6, c2h4A00);
    }
}
