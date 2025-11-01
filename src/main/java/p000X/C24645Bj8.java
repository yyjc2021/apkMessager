package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.Bj8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24645Bj8 extends C1H4 {
    public SpannableString A00;
    public FbUserSession A01;
    public C273418w A02;
    public BT9 A03;
    public MigColorScheme A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0A;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A04));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        c93934aXA05.A2X(this.A05);
        AbstractC22357AkI.A1M(this.A04, c93934aXA05, zA1b);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, (InterfaceC36401HRb) this.A03.A01);
        if (this.A03.A05) {
            C29X c29xA0F = AbstractC22362AkN.A0F(null);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            BZP bzpA05 = C25452Bwq.A05(c2h4A0V2.A00);
            bzpA05.A2Q(fbUserSession);
            bzpA05.A2P();
            bzpA05.A0G();
            bzpA05.A2R(this.A04);
            c1gbA0A = AbstractC22355AkG.A0I(bzpA05.A2N(), c41681s62, c2h4A0V2, c29xA0F);
        } else {
            C27464CvY c27464CvY = (C27464CvY) C273418w.A0D(this.A02);
            MigColorScheme migColorScheme = this.A04;
            DBB dbbA00 = c27464CvY.A00(c41681s62, migColorScheme);
            String str = this.A05;
            C24750yX.A0G(str, zA1b ? 1 : 0);
            BT9 bt9 = this.A03;
            UBW ubw = (UBW) bt9.A04;
            C24750yX.A0G(ubw, zA1b ? 1 : 0);
            DBB.A06(dbbA00, ubw, "", str, C18O.A1W(bt9.A02, EnumC122555pn.A05));
            int i = D9Y.A01;
            LightColorScheme.A00();
            SpannableString spannableString = this.A00;
            C24750yX.A0G(spannableString, zA1b ? 1 : 0);
            int iA01 = AbstractC22353AkE.A01();
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            int iA00 = enumC45451zD.A00();
            int iA002 = enumC45451zD.A00();
            C24750yX.A0G(migColorScheme, zA1b ? 1 : 0);
            DBB.A08(dbbA00, D9Y.A01(migColorScheme, spannableString, iA00, iA01, iA002));
            c1gbA0A = dbbA00.A0A();
        }
        return AbstractC165607oQ.A0Y(c1gbA0A, c41681s6, c2h4A0V, c29xA0d);
    }
}
