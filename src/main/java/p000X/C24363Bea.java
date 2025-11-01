package p000X;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bea, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24363Bea extends C1H4 {
    public ClickableSpan A00;
    public FbUserSession A01;
    public C26872Ckw A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A03));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, zA1b);
        MigColorScheme migColorScheme = this.A03;
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2a(zA1b);
        C28261DSh.A02(migColorScheme, c93934aXA0X, this, 134);
        DBA dbaA00 = DBA.A00();
        DBA.A06(dbaA00, c2h4A0V, 2132031489);
        dbaA00.A0B(this.A03);
        DBA.A05(c93934aXA0X, dbaA00, this, 61);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        MigColorScheme migColorScheme2 = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023625);
        CAZ cazA00 = CAZ.A00(COA.A0F, null);
        C29X c29xA0U = AbstractC22360AkL.A0U(null, num, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0L = AbstractC22362AkN.A0L(c29xA0U, AbstractC22352AkD.A00(enumC45451zD), zA1b ? 1 : 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132023620);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        Context context = c41681s63.A0C;
        SpannableString spannableStringA01 = D0T.A01(C18N.A0F(context), this.A00, AbstractC480029j.A08(c2h4A0V2, 2132023619), AbstractC480029j.A08(c2h4A0V2, 2132023622), "[[learn-more-backups]]");
        long jA05 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        long jA052 = C18O.A05(enumC45451zD2);
        Integer num2 = C0RG.A06;
        C29X c29xA002 = C61682qx.A00(null, num2, zA1b ? 1 : 0, jA05);
        Integer num3 = C0RG.A07;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, zA1b ? 1 : 0, jA052);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s64, strA082, zA1b ? 1 : 0);
        MigColorScheme migColorScheme3 = this.A03;
        AbstractC22358AkJ.A1O(migColorScheme3, c2heA0f);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A07;
        AbstractC93744aC.A1E(c2heA0f, enumC45451zD3);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s64, c2h4A0V3, c2heA0f, zA1b ? 1 : 0);
        AbstractC22360AkL.A1I(migColorScheme3, c2heA0e, spannableStringA01);
        AbstractC93744aC.A1E(c2heA0e, enumC45451zD3);
        AbstractC22361AkM.A1E(c41681s63, c2h4A0V3, c2h4A0V2, c29xA003, c2heA0e);
        String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132023621);
        String strA0Z = AbstractC10760Rg.A0Z(AbstractC22362AkN.A0x(context, c2h4A0V2, 2132023617), AbstractC480029j.A08(c2h4A0V2, 2132023618));
        C24750yX.A0G(strA0Z, zA1b ? 1 : 0);
        SpannableString spannableString = new SpannableString(Html.fromHtml(strA0Z));
        long jA053 = C18O.A05(enumC45451zD);
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA053), num3, zA1b ? 1 : 0, C18O.A05(enumC45451zD2));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s65, strA083, zA1b ? 1 : 0);
        MigColorScheme migColorScheme4 = this.A03;
        AbstractC22358AkJ.A1O(migColorScheme4, c2heA0f2);
        AbstractC93744aC.A1E(c2heA0f2, enumC45451zD3);
        C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s65, c2h4A0V4, c2heA0f2, zA1b ? 1 : 0);
        AbstractC22360AkL.A1I(migColorScheme4, c2heA0e2, spannableString);
        AbstractC93744aC.A1E(c2heA0e2, enumC45451zD3);
        AbstractC165617oR.A1J(c2heA0e2, enumC45451zD3, AnonymousClass277.LEFT);
        AbstractC22361AkM.A1E(c41681s63, c2h4A0V4, c2h4A0V2, c29xA004, c2heA0e2);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(C2H5.A09(c41681s62, c2h4A0V2, c29xA0L), BT7.A00(DFG.A00(this, 159), AbstractC480029j.A08(c2h4A0V, 2132023623), AbstractC480029j.A08(c2h4A0V, 2132023624), this, 160), null, cazA00, strA08, null, null, null, null, null, zA1b, true), migColorScheme2, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
