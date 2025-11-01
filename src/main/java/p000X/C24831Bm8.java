package p000X;

import android.net.Uri;
import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import java.util.List;

/* renamed from: X.Bm8 */
/* loaded from: classes6.dex */
public final class C24831Bm8 extends C1H4 {
    public Uri A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C26794Cjf A03;
    public MigColorScheme A04;
    public InterfaceC36401HRb A05;
    public Boolean A06;
    public Long A07;
    public Long A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX WARN: Removed duplicated region for block: B:69:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0283  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA08;
        int i;
        Boolean bool;
        String str;
        String str2;
        C24750yX.A0G(c479229a, 0);
        C52712Wn c52712Wn = (C52712Wn) AbstractC29061Hl.A06(this.A02, 67855);
        Long l = this.A08;
        if (l != null) {
            if (C1289065j.A01(this.A07, l.longValue())) {
                strA08 = AbstractC480029j.A08(c479229a, 2132033388);
                i = 2132033382;
            } else {
                strA08 = AbstractC480029j.A08(c479229a, 2132020449);
                i = 2132020380;
            }
        }
        String strA082 = AbstractC480029j.A08(c479229a, i);
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0V(C0RG.A00, AbstractC165607oQ.A0f(this.A04.BHB()), 2), C29801Dyi.A00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132020382);
        int i2 = AbstractC93944aY.A00;
        DBA dba = new DBA("");
        dba.A04 = "customize_button";
        dba.A0C(strA083);
        dba.A0B(this.A04);
        dba.A05 = this.A0B && ((str = this.A0A) == null || str.length() <= 75) && ((str2 = this.A09) == null || str2.length() <= 3000);
        List listA07 = C24750yX.A07(DBA.A03(dba, this, 39));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2T(this.A04);
        c93934aXA0X.A2S(2132020384);
        c93934aXA0X.A2V(this.A05);
        c93934aXA0X.A2Y(listA07);
        c93934aXA0X.A2P();
        c93934aXA0X.A2a(false);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Uri uri = this.A00;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C57392hg c57392hgA05 = C56852gf.A05(c41681s63);
        c57392hgA05.A2Q(AbstractC53282Ze.A00);
        c57392hgA05.A2R(this.A04);
        c57392hgA05.A2P(uri);
        c57392hgA05.A01.A04 = EnumC53302Zg.ROUND_RECT;
        c57392hgA05.A1o(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c57392hgA05.A1s(anonymousClass277, 56.0f);
        c57392hgA05.A0p(140.0f);
        c57392hgA05.A0a(140.0f);
        c2h4A0V2.A00(c57392hgA05.A2N());
        String strA084 = AbstractC480029j.A08(c2h4A0V2, 2132020490);
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A2p(this.A04);
        c2heA05.A2q(strA084);
        c2heA05.A2S();
        c2heA05.A0s(-AbstractC165607oQ.A00());
        c2heA05.A2b();
        AbstractC22352AkD.A1N(c2heA05);
        AbstractC22361AkM.A1H(c2h4A0V2, c2heA05, new C29971E3m(46, c2h4A0V2, this));
        String str3 = this.A0A;
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s63);
        AbstractC93744aC.A1E(c24072BZtA05, EnumC45451zD.A06);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        C18O.A13(c24072BZtA05, enumC45451zD, anonymousClass2772);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        AbstractC165617oR.A1J(c24072BZtA05, enumC45451zD2, anonymousClass277);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A04 = 16385;
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A02;
        c25503Bxf.A0I = enumC25925CJx;
        c25503Bxf.A0U = true;
        c24072BZtA05.A2T(strA08);
        c25503Bxf.A0M = str3;
        C24072BZt.A08(c24072BZtA05, C29968E3j.A00(this, 1));
        c24072BZtA05.A2S(this.A04);
        c24072BZtA05.A01.A05 = 75;
        c24072BZtA05.A2Q(new InputFilter.LengthFilter(75));
        c24072BZtA05.A0q(90.0f);
        c2h4A0V2.A00(C24072BZt.A06(c24072BZtA05));
        String str4 = this.A09;
        C24073BZu c24073BZuA05 = C25502Bxe.A05(c41681s63);
        c24073BZuA05.A2U(this.A02);
        AbstractC165617oR.A1J(c24073BZuA05, enumC45451zD2, anonymousClass277);
        AbstractC93744aC.A1E(c24073BZuA05, enumC45451zD);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
        AbstractC165617oR.A1J(c24073BZuA05, enumC45451zD3, anonymousClass2772);
        c24073BZuA05.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24073BZuA05.A2W(enumC25925CJx);
        c24073BZuA05.A2b(true);
        c24073BZuA05.A2Z(strA082);
        c24073BZuA05.A2Y(str4);
        C24073BZu.A0B(c24073BZuA05, C29968E3j.A00(this, 0));
        c24073BZuA05.A2X(this.A04);
        C24073BZu.A09(c24073BZuA05, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS);
        c24073BZuA05.A0q(90.0f);
        c24073BZuA05.A2Q(3);
        C24073BZu.A07(c2h4A0V2, c24073BZuA05);
        if (this.A0C && (bool = this.A06) != null) {
            boolean zBooleanValue = bool.booleanValue();
            C26794Cjf c26794Cjf = this.A03;
            String str5 = this.A09;
            if (str5 != null) {
                boolean z = str5.length() > 0;
                C58H c58hA05 = C58G.A05(c41681s63);
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A00 = -842404525L;
                AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V2, 2132020499);
                AbstractC22743Aqr.A02(c1083656wA0c, AbstractC480029j.A08(c2h4A0V2, 2132020498));
                boolean z2 = z ? zBooleanValue : false;
                MigColorScheme migColorScheme = this.A04;
                AbstractC22355AkG.A1S(c1083656wA0c, D12.A01(migColorScheme, "pin_community_intro_toggle_id", "", z2, z));
                c1083656wA0c.A05(migColorScheme);
                c1083656wA0c.A0A = AbstractC480029j.A08(c2h4A0V2, zBooleanValue ? 2132020497 : 2132020496);
                c1083656wA0c.A04 = new DRE(3, c26794Cjf, zBooleanValue);
                AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
                C18O.A13(c58hA05, enumC45451zD3, anonymousClass277);
                c2h4A0V2.A00(c58hA05.A2N());
            }
        }
        Long l2 = this.A07;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            C24750yX.A0G(c52712Wn, 1);
            if (!(!c52712Wn.A00(3, jLongValue))) {
                String strA085 = AbstractC480029j.A08(c2h4A0V2, 2132021957);
                C2HE c2heA052 = C2H9.A05(c41681s63, 0);
                c2heA052.A2p(this.A04);
                c2heA052.A2q(strA085);
                c2heA052.A2S();
                c2heA052.A2W();
                c2heA052.A2V();
                AbstractC93744aC.A1H(c2h4A0V2, c2heA052);
            }
        }
        C22826AsK.A07(C2H5.A01(c41681s62, c2h4A0V2), c2h4A0V, c22826AsKA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0W);
    }
}
