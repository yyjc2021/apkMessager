package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.Ewc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31972Ewc extends C1H4 {
    public FbUserSession A00;
    public C34204GCh A01;
    public MigColorScheme A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public boolean A05;
    public boolean A06;

    private final C58G A05(EnumC34141dR enumC34141dR, InterfaceC881248q interfaceC881248q, UBW ubw, S2B s2b, String str, String str2) {
        C58H c58hA05 = C58G.A05(interfaceC881248q.AgU());
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        ECG.A1N(c1083656wA0c, str);
        C5DG c5dgA01 = AbstractC113435Tt.A01(str, 3);
        if (c5dgA01 == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0c.A03(c5dgA01);
        c1083656wA0c.A01();
        MigColorScheme migColorScheme = this.A02;
        c1083656wA0c.A05(migColorScheme);
        AbstractC22355AkG.A1S(c1083656wA0c, DAC.A00(enumC34141dR, C2JK.SIZE_36, s2b, migColorScheme, str2));
        c1083656wA0c.A04 = ubw;
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
        return c58hA05.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0H;
        C26T c26tA0H2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C188458uW(this, 37));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C188458uW(this, 38));
        C2JI.A00(c479229a, new C22398Aky(49, c2jgA00, this), AbstractC93744aC.A1a(this.A05));
        C2JI.A00(c479229a, new C22490AmU(0, this, c2jgA002), AbstractC93744aC.A1a(this.A06));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(num, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A002, 2132022533);
        String strA082 = AbstractC480029j.A08(c2h4A002, 2132022531);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C41681s6 c41681s63 = c2h4A002.A00;
        C58H c58hA05 = C58G.A05(c41681s63);
        DAl dAlA0e = ECK.A0e(strA08);
        dAlA0e.A08(strA08);
        CJ8 cj8 = CJ8.REGULAR;
        dAlA0e.A06 = cj8;
        dAlA0e.A02 = AbstractC22743Aqr.A01(strA082, 3);
        MigColorScheme migColorScheme = this.A02;
        dAlA0e.A07 = migColorScheme;
        dAlA0e.A05 = D12.A00(migColorScheme, "faq_setting_toggle_transition_key", "", zA1Y);
        dAlA0e.A04 = new C35579Gug(2, c2jgA00, this, zA1Y);
        AbstractC22359AkK.A1L(c2h4A002, dAlA0e.A05(), c58hA05);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            if (C18N.A1X(C1CO.A08(), 36325184122149055L)) {
                String strA083 = AbstractC480029j.A08(c2h4A002, 2132022985);
                String strA084 = AbstractC480029j.A08(c2h4A002, 2132022984);
                boolean zA1Y2 = AbstractC165627oS.A1Y(c2jgA002);
                C58H c58hA052 = C58G.A05(c41681s63);
                DAl dAlA0e2 = ECK.A0e(strA083);
                dAlA0e2.A08(strA083);
                dAlA0e2.A06 = cj8;
                dAlA0e2.A02 = AbstractC22743Aqr.A01(strA084, 3);
                MigColorScheme migColorScheme2 = this.A02;
                dAlA0e2.A07 = migColorScheme2;
                dAlA0e2.A05 = D12.A00(migColorScheme2, "fuzzy_match_setting_toggle_transition_key", "", zA1Y2);
                dAlA0e2.A04 = new C35579Gug(3, c2jgA002, this, zA1Y2);
                AbstractC22359AkK.A1L(c2h4A002, dAlA0e2.A05(), c58hA052);
            }
            if (this.A03.isEmpty()) {
                c26tA0H = null;
            } else {
                C2H4 c2h4A003 = C1GB.A00(c41681s63);
                String strA085 = AbstractC480029j.A08(c2h4A003, 2132022526);
                String strA086 = AbstractC480029j.A08(c2h4A003, 2132022525);
                C58H c58hA053 = C58G.A05(c2h4A003.AgU());
                C27552CxL c27552CxL = new C27552CxL();
                MigColorScheme migColorScheme3 = this.A02;
                C24750yX.A0G(migColorScheme3, 0);
                c27552CxL.A04 = migColorScheme3;
                c27552CxL.A07 = strA085;
                c27552CxL.A05 = strA086;
                AbstractC22359AkK.A1L(c2h4A003, c27552CxL.A00(), c58hA053);
                C41681s6 c41681s64 = c2h4A003.A00;
                C2H4 c2h4A004 = C1GB.A00(c41681s64);
                Iterator<E> it = this.A03.iterator();
                while (it.hasNext()) {
                    AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = (AutomatedResponseCustomQuestionModel) it.next();
                    String str = automatedResponseCustomQuestionModel.A03;
                    C24750yX.A0C(str);
                    c2h4A004.A00(A05(EnumC34141dR.A2f, c2h4A004, new DRR(automatedResponseCustomQuestionModel, this, 23), new DS3(automatedResponseCustomQuestionModel, this, 31), str, AbstractC480029j.A08(c2h4A004, 2132022524)));
                }
                c26tA0H = AbstractC165617oR.A0H(C2H5.A03(c41681s64, c2h4A004), c41681s63, c2h4A003);
            }
            c2h4A002.A00(c26tA0H);
            if (this.A03.size() >= 4 || this.A04.isEmpty()) {
                c26tA0H2 = null;
            } else {
                C2H4 c2h4A005 = C1GB.A00(c41681s63);
                String strA087 = AbstractC480029j.A08(c2h4A005, 2132022529);
                String strA088 = AbstractC480029j.A08(c2h4A005, 2132022528);
                C58H c58hA054 = C58G.A05(c2h4A005.AgU());
                C27552CxL c27552CxL2 = new C27552CxL();
                MigColorScheme migColorScheme4 = this.A02;
                C24750yX.A0G(migColorScheme4, 0);
                c27552CxL2.A04 = migColorScheme4;
                c27552CxL2.A07 = strA087;
                c27552CxL2.A05 = strA088;
                AbstractC22359AkK.A1L(c2h4A005, c27552CxL2.A00(), c58hA054);
                C41681s6 c41681s65 = c2h4A005.A00;
                C2H4 c2h4A006 = C1GB.A00(c41681s65);
                Iterator<E> it2 = this.A04.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    String str2 = (String) next;
                    C24750yX.A0F(str2);
                    c2h4A006.A00(A05(EnumC34141dR.A2n, c2h4A006, new C35573Gua(this, i), new AEZ(i, 0, this), str2, AbstractC480029j.A08(c2h4A006, 2132022523)));
                    i = i2;
                }
                c26tA0H2 = AbstractC165617oR.A0H(C2H5.A03(c41681s65, c2h4A006), c41681s63, c2h4A005);
            }
            c2h4A002.A00(c26tA0H2);
        }
        C26T c26tA03 = C2H5.A03(c41681s62, c2h4A002);
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C2H4 c2h4A007 = C1GB.A00(c41681s62);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A007.A00);
        c22826AsKA05.A2R(c26tA03);
        c22826AsKA05.A2P(30.0f);
        c22826AsKA05.A01.A09 = true;
        AbstractC165627oS.A1I(c22826AsKA05.A2N(), c41681s62, c2h4A007, c2h4A00, c29xA00);
        C1GB c1gbA0Y = null;
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            ImmutableList immutableList = this.A03;
            boolean zA1U = C18O.A1U(immutableList.size(), 4);
            Integer num2 = C0RG.A0C;
            C29X c29xA002 = C61672qw.A00(null, num2, 0.0f, 1);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            C29X c29xA0K = AbstractC22363AkO.A0K(AbstractC22362AkN.A0Q(c29xA002, enumC45451zD.A00(), 0), EnumC45451zD.A04, 0);
            long jA05 = C18O.A05(enumC45451zD);
            Integer num3 = C0RG.A03;
            C29X c29xA003 = C61682qx.A00(c29xA0K, num3, 0, jA05);
            C2H4 c2h4A008 = C1GB.A00(c41681s62);
            if (zA1U) {
                C29X c29xA0c = AbstractC22362AkN.A0c(C61672qw.A00(null, num2, 0.0f, 1), EnumC45451zD.A07, num3, 0);
                C41681s6 c41681s66 = c2h4A008.A00;
                C2H4 c2h4A009 = C1GB.A00(c41681s66);
                c2h4A009.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A04, this.A02, null, AbstractC480029j.A09(c2h4A009, 4, 2132022527), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                c1gbA0Y = C2H5.A0Z(c41681s66, c2h4A009, c29xA0c);
            }
            c2h4A008.A00(c1gbA0Y);
            C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A008.A00);
            c24067BZoA05.A0T();
            c24067BZoA05.A0a(42.0f);
            c24067BZoA05.A2R(this.A02);
            c24067BZoA05.A2P(2132022522);
            c24067BZoA05.A2M(immutableList.size() < 4);
            AbstractC165617oR.A1L(c24067BZoA05, new C187458rp(this, 39));
            c1gbA0Y = AbstractC165607oQ.A0Y(c24067BZoA05.A2N(), c41681s62, c2h4A008, c29xA003);
        }
        return AbstractC165607oQ.A0Y(c1gbA0Y, c41681s6, c2h4A00, c29xA0d);
    }
}
