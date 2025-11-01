package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.view.ViewOutlineProvider;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.SimpleDateFormat;

/* renamed from: X.BrQ */
/* loaded from: classes6.dex */
public final class C25159BrQ extends C1H4 {
    public PeerDevice A00;
    public FbUserSession A01;
    public C26929Cls A02;
    public MigColorScheme A03;

    public static final C2H1 A05(C29T c29t, MigColorScheme migColorScheme, CharSequence charSequence) {
        C29V c29v = C29V.A09;
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC22363AkO.A0J(C61682qx.A00(null, C0RG.A0D, 0, C18O.A05(EnumC45451zD.A06)), EnumC45451zD.A03, 0);
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0J, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }

    private final boolean A06() {
        return this.A00.A00() == C0RG.A01;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C113415Tr c113415TrA2N;
        CharSequence charSequenceA00;
        String str;
        CharSequence charSequenceA002;
        int i;
        C2H1 c2h1;
        C26T c26tA0Y;
        C24750yX.A0G(c479229a, 0);
        C2JB.A00(c479229a, C29344Dr7.A00);
        C2JB.A00(c479229a, C29345Dr8.A00);
        D4I d4i = (D4I) AbstractC272018e.A05(82127);
        C29X c29xA0P = null;
        if (!A06() && !this.A00.A0E) {
            C29Y c29y = C29X.A02;
            c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = null;
        if (!A06() && !this.A00.A0E) {
            C29Y c29y2 = C29X.A02;
            c29xA00 = C61672qw.A00(null, C0RG.A01, 60.0f, 0);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A01;
        if (this.A00.A07 == null) {
            c113415TrA2N = null;
        } else {
            boolean zA06 = A06();
            MigColorScheme migColorScheme = this.A03;
            String strA08 = AbstractC480029j.A08(c2h4A0V2, zA06 ? 2132030660 : 2132018727);
            C113425Ts c113425TsA05 = C113415Tr.A05(c2h4A0V2.A00);
            c113425TsA05.A2S(strA08);
            c113425TsA05.A2R(migColorScheme);
            c113415TrA2N = c113425TsA05.A2N();
            C24750yX.A0C(c113415TrA2N);
        }
        c2h4A0V2.A00(c113415TrA2N);
        if (A06()) {
            charSequenceA00 = new SimpleDateFormat("dd MMM, yyyy", AbstractC22364AkP.A0E().A04()).format(this.A00.A06);
        } else {
            PeerDevice peerDevice = this.A00;
            if (peerDevice.A07 == null) {
                Integer numA01 = peerDevice.A01();
                charSequenceA00 = (numA01 == C0RG.A00 || (str = peerDevice.A0C) == null) ? AbstractC480029j.A08(c2h4A0V2, 2132018734) : AbstractC10760Rg.A0k(AbstractC26226CZi.A00(numA01), " \u00b7 ", str);
            } else {
                charSequenceA00 = D4I.A00(c2h4A0V2.A00, d4i, peerDevice.A05);
            }
        }
        MigColorScheme migColorScheme2 = this.A03;
        C24750yX.A0F(charSequenceA00);
        c2h4A0V2.A00(A05(C29T.A09, migColorScheme2, charSequenceA00));
        MigColorScheme migColorScheme3 = this.A03;
        C29Y c29y3 = C29X.A02;
        Integer num = C0RG.A0C;
        AbstractC22356AkH.A1F(c2h4A0V2, C61672qw.A00(null, num, 100.0f, 0), migColorScheme3, 0);
        MigColorScheme migColorScheme4 = this.A03;
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132018726);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C113425Ts c113425TsA052 = C113415Tr.A05(c41681s63);
        c113425TsA052.A2S(strA082);
        c113425TsA052.A2R(migColorScheme4);
        C113415Tr c113415TrA2N2 = c113425TsA052.A2N();
        C24750yX.A0C(c113415TrA2N2);
        c2h4A0V2.A00(c113415TrA2N2);
        MigColorScheme migColorScheme5 = this.A03;
        String str2 = this.A00.A08;
        C24750yX.A0C(str2);
        c2h4A0V2.A00(A05(C29T.A0D, migColorScheme5, AbstractC33410FpB.A00(AbstractC29151Hw.A01.A05(str2))));
        if (A06()) {
            c2h1 = null;
        } else {
            PeerDevice peerDevice2 = this.A00;
            boolean zA1T = AnonymousClass001.A1T(peerDevice2.A07);
            MigColorScheme migColorScheme6 = this.A03;
            if (zA1T) {
                charSequenceA002 = D4I.A00(c41681s63, d4i, peerDevice2.A04);
                i = 2132030645;
            } else {
                charSequenceA002 = D4I.A00(c41681s63, d4i, peerDevice2.A06);
                i = 2132030646;
            }
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22363AkO.A0J(null, EnumC45451zD.A03, 0), null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A02, migColorScheme6, null, StringLocaleUtil.A00(AbstractC480029j.A08(c2h4A0V2, i), charSequenceA002), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        }
        c2h4A0V2.A00(c2h1);
        MigColorScheme migColorScheme7 = this.A03;
        C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165627oS.A1I(new C22721AqR(AbstractC22363AkO.A0I(c29xA002, enumC45451zD, 0), migColorScheme7, 0), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        if (this.A00.A0E || A06()) {
            c26tA0Y = null;
        } else {
            MigColorScheme migColorScheme8 = this.A03;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C22383Akj.A0B(c2h4A0V, this, 49));
            long jA05 = C18O.A05(enumC45451zD);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
            C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0Q(AbstractC165637oT.A0K(AbstractC22360AkL.A0T(null, 0, jA05), AbstractC165607oQ.A0s(C0RG.A07, 0, C18O.A05(enumC45451zD2)), 0, C2H6.A03(C18O.A05(enumC45451zD), 2)), C0RG.A00, migColorScheme8.BHB(), 2), C0RG.A0Y, C2GD.ABSOLUTE, 1);
            Integer num2 = C0RG.A1O;
            C29X c29xA012 = C61692qy.A01(C80U.A00(AbstractC22360AkL.A0U(c29xA01, num2, 1), num2, C18O.A05(enumC45451zD2)), C0RG.A05, ViewOutlineProvider.BOUNDS, 2);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C22830AsO c22830AsOA06 = C22830AsO.A06(c41681s64);
            c22830AsOA06.A2P(fbUserSession);
            c22830AsOA06.A2Q(EnumC44601xd.A03);
            c22830AsOA06.A2R(C29V.A06);
            c22830AsOA06.A2S(migColorScheme8);
            c22830AsOA06.A2U(c41681s64.A0K(2132018729));
            c22830AsOA06.A1a(c49332FjA0b);
            c26tA0Y = AbstractC165607oQ.A0Y(c22830AsOA06.A2N(), c41681s62, c2h4A0V3, c29xA012);
        }
        c2h4A0V.A00(c26tA0Y);
        return C2H5.A0G(c41681s6, c2h4A0V, c29xA0P);
    }
}
