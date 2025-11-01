package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BrY */
/* loaded from: classes6.dex */
public final class C25167BrY extends C1H4 {
    public FbUserSession A00;
    public C27152Cpj A01;
    public AutomatedResponseCustomQuestionModel A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;

    public static final C24828Bm5 A05(TextWatcher textWatcher, C57162hE c57162hE, MigColorScheme migColorScheme, String str, String str2, String str3, int i) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0V(C0RG.A08, str3, 2), C0RG.A0G, 0, AbstractC22359AkK.A07());
        if (str == null) {
            str = "";
        }
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A04;
        C24750yX.A0G(migColorScheme, 1);
        C24828Bm5 c24828Bm5 = new C24828Bm5();
        c24828Bm5.A08 = migColorScheme;
        c24828Bm5.A0A = str2;
        c24828Bm5.A09 = str;
        c24828Bm5.A0B = true;
        c24828Bm5.A03 = 3;
        c24828Bm5.A02 = 6;
        c24828Bm5.A0C = true;
        c24828Bm5.A01 = i;
        c24828Bm5.A00 = 1;
        c24828Bm5.A07 = enumC25925CJx;
        c24828Bm5.A04 = textWatcher;
        c24828Bm5.A05 = c57162hE;
        c24828Bm5.A06 = c29xA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24828Bm5;
    }

    public static final C2H1 A06(MigColorScheme migColorScheme, String str) {
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        C29Y c29y = C29X.A02;
        C29X c29xA0M = AbstractC22363AkO.A0M(C61682qx.A00(null, C0RG.A0G, 0, AbstractC22359AkK.A07()), EnumC45451zD.A05, 0);
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0M, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29392Drt.A00, AbstractC22352AkD.A1b(c479229a));
        C57162hE c57162hE2 = (C57162hE) C2J4.A00(c479229a, C29393Dru.A00, new Object[0]);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, new C188458uW(this, 36));
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A03;
        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = this.A02;
        String str = automatedResponseCustomQuestionModel.A03;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132019144);
        C113425Ts c113425TsA05 = C113415Tr.A05(c2h4A0V3.A00);
        c113425TsA05.A2R(migColorScheme);
        c113425TsA05.A2S(strA08);
        C113415Tr c113415TrA2N = c113425TsA05.A2N();
        C24750yX.A0C(c113415TrA2N);
        c2h4A0V3.A00(c113415TrA2N);
        c2h4A0V3.A00(A05(new DEV(this, 5), c57162hE, migColorScheme, str, AbstractC480029j.A08(c2h4A0V3, 2132019143), "faq_question_input", 80));
        if (C24750yX.areEqual(this.A04, "message_action")) {
            c2h4A0V3.A00(A06(migColorScheme, AbstractC480029j.A08(c2h4A0V3, 2132019142)));
        }
        AbstractC22353AkE.A1I(c41681s63, c2h4A0V3, c2h4A0V2);
        String str2 = automatedResponseCustomQuestionModel.A04;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String strA082 = AbstractC480029j.A08(c2h4A0V4, 2132019147);
        C113425Ts c113425TsA052 = C113415Tr.A05(c2h4A0V4.A00);
        c113425TsA052.A2R(migColorScheme);
        c113425TsA052.A2S(strA082);
        C113415Tr c113415TrA2N2 = c113425TsA052.A2N();
        C24750yX.A0C(c113415TrA2N2);
        c2h4A0V4.A00(c113415TrA2N2);
        c2h4A0V4.A00(A05(new DEV(this, 6), c57162hE2, migColorScheme, str2, AbstractC480029j.A08(c2h4A0V4, 2132019146), "faq_response_input", 500));
        if (C24750yX.areEqual(this.A04, "message_action")) {
            c2h4A0V4.A00(A06(migColorScheme, AbstractC480029j.A08(c2h4A0V4, 2132019145)));
        }
        AbstractC22353AkE.A1I(c41681s63, c2h4A0V4, c2h4A0V2);
        String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132019141);
        String strA084 = AbstractC480029j.A08(c2h4A0V2, 2132019140);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA0T);
        C58H c58hA05 = C58G.A05(c41681s63);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = strA083.hashCode();
        c1083656wA0c.A08(strA083);
        c1083656wA0c.A01();
        c1083656wA0c.A02 = AbstractC22743Aqr.A01(strA084, 3);
        c1083656wA0c.A05(migColorScheme);
        AbstractC22355AkG.A1S(c1083656wA0c, D12.A00(migColorScheme, "add_to_menu_toggle_transition_key", "", zA1Y));
        c1083656wA0c.A04 = new DRG(3, c2jgA0T, this, zA1Y);
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
        AbstractC165617oR.A1D(c58hA05, EnumC45451zD.A05);
        AbstractC165627oS.A1I(c58hA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        if (C24750yX.areEqual(this.A05, "edit")) {
            C29X c29xA0U = AbstractC22360AkL.A0U(null, C0RG.A0C, 1);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            C29X c29xA0L = AbstractC22363AkO.A0L(AbstractC22362AkN.A0Q(c29xA0U, AbstractC22352AkD.A00(enumC45451zD), 0), enumC45451zD, 0);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
            C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V5.A00);
            c22765ArHA05.A0T();
            c22765ArHA05.A0a(42.0f);
            c22765ArHA05.A2R(migColorScheme);
            c22765ArHA05.A2P(2132019150);
            c22765ArHA05.A2A("faq_delete_button");
            AbstractC165617oR.A1L(c22765ArHA05, new C187458rp(this, 38));
            AbstractC165627oS.A1I(c22765ArHA05.A2N(), c41681s62, c2h4A0V5, c2h4A0V, c29xA0L);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
