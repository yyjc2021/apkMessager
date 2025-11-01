package p000X;

import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsA */
/* loaded from: classes6.dex */
public final class C25199BsA extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public EnumC25885CIf A02;
    public AbstractC27651CzM A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;
    public List A09;
    public List A0A;
    public Function0 A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, int i) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0)), C0RG.A0C, 0.0f, 1);
        long jA07 = AbstractC22359AkK.A07();
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA00, AbstractC165607oQ.A0r(0, jA07), 0, AbstractC22359AkK.A06());
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        MigColorScheme migColorScheme = this.A04;
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        return AbstractC165617oR.A0J(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6AgU, c2h4A0V, c29xA0L);
    }

    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q, int i) {
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(enumC45451zD);
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0K(AbstractC22360AkL.A0T(c29xA0d, 0, jA05), AbstractC22353AkE.A0l(0, jA052), 0, C18O.A05(EnumC45451zD.A04)), C0RG.A0C, 0.0f, 1);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        MigColorScheme migColorScheme = this.A04;
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        return C2H5.A0d(c41681s6AgU, c2h4A0V, c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA09;
        AnonymousClass271 anonymousClass271A0J;
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29169DoG.A00, AbstractC22352AkD.A1b(c479229a));
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29693Dwm.A02(this, 41));
        MigColorScheme migColorScheme = this.A04;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z = this.A0E;
        if (z) {
            c93954aZA09 = null;
        } else {
            int i = AbstractC93944aY.A00;
            DBA dbaA01 = DBA.A01(c2h4A0V, 2132018134);
            dbaA01.A02 = migColorScheme;
            DBA.A07(dbaA01, this, 10);
            dbaA01.A05 = this.A03.A0N(this.A02);
            c93954aZA09 = dbaA01.A09();
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, false);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132018147);
        c93934aXA0f.A2Z(false);
        C2GD c2gd = C2GD.ABSOLUTE;
        c93934aXA0f.A25(c2gd);
        C28261DSh.A03(c93934aXA0f, this, 11);
        c93934aXA0f.A0q(100.0f);
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA0f, c93954aZA09);
        C29X c29xA003 = C61682qx.A00(null, C0RG.A0H, 0, Double.doubleToRawLongBits(60.0d));
        long jA04 = AbstractC165617oR.A04();
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00(A06(c2h4A0V2, 2132018142));
        c2h4A0V2.A00(A05(c2h4A0V2, 2132018140));
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132018430);
        int i2 = this.A00;
        String str = this.A05;
        AbstractC27651CzM abstractC27651CzM = this.A03;
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(abstractC27651CzM, 12);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C24073BZu c24073BZuA05 = C25502Bxe.A05(c41681s63);
        FbUserSession fbUserSession = this.A01;
        c24073BZuA05.A2U(fbUserSession);
        c24073BZuA05.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A02;
        c24073BZuA05.A2W(enumC25925CJx);
        c24073BZuA05.A2b(true);
        C24073BZu.A0B(c24073BZuA05, C29967E3i.A00(c22433AlXA0v, 18));
        c24073BZuA05.A2Z(strA08);
        c24073BZuA05.A2Y(str == null ? "" : str);
        c24073BZuA05.A2X(migColorScheme);
        c24073BZuA05.A2P(i2);
        c24073BZuA05.A1m(c57162hE);
        c24073BZuA05.A2S(new InputFilter.LengthFilter(i2));
        c24073BZuA05.A2R(1);
        c24073BZuA05.A01.A0I = AbstractC18130li.A0Q(str) ? new BRX(AbstractC480029j.A08(c2h4A0V2, 2132018141), true) : null;
        C25502Bxe c25502BxeA2N = c24073BZuA05.A2N();
        C24750yX.A0C(c25502BxeA2N);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(EnumC45451zD.A07);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        AbstractC165627oS.A1I(c25502BxeA2N, c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V2, C61672qw.A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, jA05), AbstractC22353AkE.A0m(0, jA052), 0, C18O.A05(enumC45451zD2)), num2, 0.3f, 1));
        c2h4A0V2.A00(A06(c2h4A0V2, 2132018146));
        EnumC25885CIf enumC25885CIf = this.A02;
        c2h4A0V2.A00(A05(c2h4A0V2, enumC25885CIf == EnumC25885CIf.A02 ? 2132018143 : 2132018144));
        C22433AlX c22433AlXA0v2 = AbstractC22352AkD.A0v(abstractC27651CzM, 13);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s63);
        String str2 = this.A06;
        c24073BZuA06.A2Y(str2);
        AbstractC165617oR.A1H(c24073BZuA06, enumC45451zD);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
        AbstractC22362AkN.A1N(c24073BZuA06, enumC45451zD3, enumC45451zD2);
        c24073BZuA06.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24073BZuA06.A2W(enumC25925CJx);
        c24073BZuA06.A2b(true);
        BRX brx = null;
        C24073BZu.A0B(c24073BZuA06, C29967E3i.A00(c22433AlXA0v2, 19));
        C24073BZu.A0A(c24073BZuA06, c2h4A0V2, 2132020952);
        c24073BZuA06.A2X(migColorScheme);
        C24073BZu.A09(c24073BZuA06, 200);
        c24073BZuA06.A2Q(10);
        c24073BZuA06.A2R(3);
        if (enumC25885CIf == EnumC25885CIf.A03 && AbstractC18130li.A0Q(str2)) {
            brx = new BRX(AbstractC480029j.A08(c2h4A0V2, 2132018145), true);
        }
        c24073BZuA06.A01.A0I = brx;
        c24073BZuA06.A0Z(0.0f);
        C24073BZu.A07(c2h4A0V2, c24073BZuA06);
        c2h4A0V2.A00(A06(c2h4A0V2, 2132018139));
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(A05(c2h4A0V2, 2132018138), c41681s63, c2h4A0V2);
        int i3 = 0;
        for (String str3 : this.A09) {
            C24073BZu c24073BZuA062 = C24073BZu.A06(fbUserSession, c2h4A0P.A00);
            c24073BZuA062.A2Y(str3);
            AbstractC165617oR.A1H(c24073BZuA062, enumC45451zD);
            AbstractC22362AkN.A1N(c24073BZuA062, enumC45451zD3, enumC45451zD2);
            c24073BZuA062.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            c24073BZuA062.A2W(enumC25925CJx);
            c24073BZuA062.A2b(true);
            C24073BZu.A0B(c24073BZuA062, new C22563Ani(i3, 4, this, c2jgA0T));
            C24073BZu.A0A(c24073BZuA062, c2h4A0P, 2132020949);
            c24073BZuA062.A2X(migColorScheme);
            C24073BZu.A09(c24073BZuA062, 80);
            c24073BZuA062.A2Q(3);
            c24073BZuA062.A2R(1);
            c24073BZuA062.A0Z(0.0f);
            C24073BZu.A07(c2h4A0P, c24073BZuA062);
            i3++;
        }
        AbstractC22353AkE.A1I(c41681s63, c2h4A0P, c2h4A0V2);
        boolean z2 = this.A0D;
        List list = this.A0A;
        C24750yX.A0G(fbUserSession, 1);
        int iA03 = AbstractC22357AkI.A03(abstractC27651CzM, list, 3);
        C24576Bi1 c24576Bi1 = new C24576Bi1();
        c24576Bi1.A00 = fbUserSession;
        c24576Bi1.A02 = migColorScheme;
        c24576Bi1.A01 = abstractC27651CzM;
        c24576Bi1.A04 = z2;
        c24576Bi1.A03 = list;
        c24576Bi1.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24576Bi1);
        boolean z3 = this.A0C;
        List list2 = this.A08;
        C24750yX.A0G(abstractC27651CzM, 3);
        C24750yX.A0G(list2, iA03);
        C24575Bi0 c24575Bi0 = new C24575Bi0();
        c24575Bi0.A00 = fbUserSession;
        c24575Bi0.A02 = migColorScheme;
        c24575Bi0.A01 = abstractC27651CzM;
        c24575Bi0.A04 = z3;
        c24575Bi0.A03 = list2;
        c24575Bi0.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24575Bi0);
        c2h4A0V2.A00(A06(c2h4A0V2, 2132018137));
        c2h4A0V2.A00(A05(c2h4A0V2, 2132018136));
        for (C23949BSm c23949BSm : this.A07) {
            String str4 = c23949BSm.A02;
            AbstractC165627oS.A1H(new C22721AqR(null, migColorScheme, 0), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V2, C61672qw.A00(AbstractC22363AkO.A0M(null, enumC45451zD3, 0), C0RG.A0C, 0.0f, 1));
            String str5 = c23949BSm.A01;
            if (str5 == null) {
                str5 = "";
            }
            boolean z4 = c23949BSm.A03;
            CMC cmc = (CMC) c23949BSm.A00;
            if (str4.length() == 0) {
                anonymousClass271A0J = null;
            } else {
                int iOrdinal = cmc.ordinal();
                C57C c57cA01 = AbstractC27822D5y.A01(iOrdinal != 8 ? iOrdinal != 1 ? iOrdinal != 7 ? EnumC34131dQ.A6h : EnumC34131dQ.A0P : EnumC34131dQ.A3y : EnumC34131dQ.A4s, migColorScheme, "Icon for AI Bot Capability");
                C5BJ c5bjA00 = D12.A00(migColorScheme, str4, "Toggle to allow AI Bot Capability", z4);
                DAl dAlA01 = DAl.A01();
                dAlA01.A03 = c57cA01;
                dAlA01.A08(str4);
                dAlA01.A02 = AbstractC22743Aqr.A00(str5);
                dAlA01.A05 = c5bjA00;
                C25292Btt c25292BttA00 = C1086558m.A00(fbUserSession, c41681s63, DAl.A02(dAlA01, migColorScheme));
                C24750yX.A0C(c25292BttA00);
                anonymousClass271A0J = AbstractC165617oR.A0J(C5E0.A00(fbUserSession, c25292BttA00, AbstractC22364AkP.A0V(new DRG(1, cmc, this, z4), migColorScheme)), c41681s63, AbstractC165627oS.A0V(c41681s63), C61672qw.A00(null, num2, 0.0f, 1));
            }
            c2h4A0V2.A00(anonymousClass271A0J);
        }
        c2h4A0V.A00(new C22828AsM(C2H5.A03(c41681s62, c2h4A0V2), c29xA003, null, null, null, null, jA04, jA04, false, false, false, false, true, true));
        if (z) {
            C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0V(C61672qw.A00(null, num, 100.0f, 0), AbstractC165607oQ.A0t(C0RG.A0Y, c2gd, 1), 1, jA04), num, AbstractC50172Iv.A04(0.0f, migColorScheme.BHB(), migColorScheme.BHB(), migColorScheme.BHB()), 2);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            C22935Au7 c22935Au7A05 = C22936Au8.A05(c2h4A0V3.A00);
            c22935Au7A05.A2Q(migColorScheme);
            c22935Au7A05.A2P(2132018134);
            c22935Au7A05.A01.A01 = DSI.A01(this, 9);
            c22935Au7A05.A2M(true);
            c22935Au7A05.A0Y(0.0f);
            c22935Au7A05.A17(2132018135);
            AbstractC165627oS.A1I(c22935Au7A05.A2N(), c41681s62, c2h4A0V3, c2h4A0V, c29xA01);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA002);
    }
}
