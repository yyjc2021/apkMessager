package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bol */
/* loaded from: classes6.dex */
public final class C24994Bol extends C1H4 {
    public final C89744Gn A00;
    public final CLL A01;
    public final MigColorScheme A02;
    public final Function1 A03;
    public final BSb A04;

    public C24994Bol(C89744Gn c89744Gn, BSb bSb, CLL cll, MigColorScheme migColorScheme, Function1 function1) {
        AbstractC93764aE.A0k(1, migColorScheme, cll, c89744Gn);
        C24750yX.A0G(function1, 5);
        this.A02 = migColorScheme;
        this.A04 = bSb;
        this.A01 = cll;
        this.A00 = c89744Gn;
        this.A03 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0H;
        int i;
        String strA08;
        String strA082;
        int i2;
        C03R c03rA17;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0)), AbstractC22352AkD.A00(EnumC45451zD.A08), zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BSb bSb = this.A04;
        if (C18O.A1Y(bSb.A01, true) && this.A01 == CLL.A02) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            AbstractC165607oQ.A1O(c41681s62);
            C29X c29xA0V = AbstractC22360AkL.A0V(null, C29974E3p.A00(this, C273518x.A00(82999), 25));
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132030303);
            C29T c29t = C29T.A0D;
            C29V c29v = C29V.A08;
            MigColorScheme migColorScheme = this.A02;
            C29W c29w = C29W.A02;
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            long jA05 = C18O.A05(enumC45451zD);
            Integer num2 = C0RG.A03;
            C29X c29xA00 = C61682qx.A00(null, num2, zA1b ? 1 : 0, jA05);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA083, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
            String strA084 = AbstractC480029j.A08(c2h4A0V2, 2132030302);
            c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0c(null, enumC45451zD, num2, zA1b ? 1 : 0), c29w, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, strA084, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
            String strA085 = AbstractC480029j.A08(c2h4A0V2, 2132030301);
            C29T c29t2 = C29T.A03;
            c26tA0H = AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, this.A00, null, c29w, enumC49722Gy, C29V.A07, null, c29t2, migColorScheme, null, strA085, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c29xA0V);
        } else if (bSb.A0A) {
            C273418w c273418wA00 = C273518x.A00(82999);
            int iOrdinal = this.A01.ordinal();
            if (iOrdinal == 3) {
                strA082 = AbstractC480029j.A08(c2h4A0V, 2132030312);
                i2 = 2132030311;
            } else if (iOrdinal == 4) {
                strA082 = AbstractC480029j.A08(c2h4A0V, 2132030332);
                i2 = 2132030331;
            } else if (iOrdinal == 5) {
                strA082 = AbstractC480029j.A08(c2h4A0V, 2132030325);
                i2 = 2132030324;
            } else if (iOrdinal != 6) {
                c03rA17 = new C03R("", "");
                String str = (String) c03rA17.first;
                String str2 = (String) c03rA17.second;
                C29X c29xA0V2 = AbstractC22360AkL.A0V(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), C29974E3p.A00(this, c273418wA00, 26));
                C41681s6 c41681s63 = c2h4A0V.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C29T c29t3 = C29T.A0D;
                C29V c29v2 = C29V.A08;
                MigColorScheme migColorScheme2 = this.A02;
                C29W c29w2 = C29W.A02;
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                long jA052 = C18O.A05(enumC45451zD2);
                Integer num3 = C0RG.A03;
                C29X c29xA002 = C61682qx.A00(null, num3, zA1b ? 1 : 0, jA052);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku2 = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy2 = EnumC49722Gy.A04;
                c2h4A0V3.A00(new C2H1(alignment2, truncateAt2, interfaceC90634Ku2, null, c29xA002, c29w2, enumC49722Gy2, c29v2, null, c29t3, migColorScheme2, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                c2h4A0V3.A00(new C2H1(alignment2, truncateAt2, interfaceC90634Ku2, null, AbstractC22362AkN.A0c(null, enumC45451zD2, num3, zA1b ? 1 : 0), c29w2, enumC49722Gy2, c29v2, null, C29T.A04, migColorScheme2, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                String strA086 = AbstractC480029j.A08(c2h4A0V3, 2132030337);
                C29T c29t4 = C29T.A03;
                c26tA0H = AbstractC22355AkG.A0I(new C2H1(alignment2, truncateAt2, interfaceC90634Ku2, AbstractC165607oQ.A0b(C22597AoG.A00(this, 12)), null, c29w2, enumC49722Gy2, C29V.A07, null, c29t4, migColorScheme2, null, strA086, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s63, c2h4A0V3, c29xA0V2);
            } else {
                strA082 = AbstractC480029j.A08(c2h4A0V, 2132030339);
                i2 = 2132030338;
            }
            c03rA17 = C18N.A17(strA082, AbstractC480029j.A08(c2h4A0V, i2));
            String str3 = (String) c03rA17.first;
            String str22 = (String) c03rA17.second;
            C29X c29xA0V22 = AbstractC22360AkL.A0V(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), C29974E3p.A00(this, c273418wA00, 26));
            C41681s6 c41681s632 = c2h4A0V.A00;
            C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s632);
            C29T c29t32 = C29T.A0D;
            C29V c29v22 = C29V.A08;
            MigColorScheme migColorScheme22 = this.A02;
            C29W c29w22 = C29W.A02;
            EnumC45451zD enumC45451zD22 = EnumC45451zD.A05;
            long jA0522 = C18O.A05(enumC45451zD22);
            Integer num32 = C0RG.A03;
            C29X c29xA0022 = C61682qx.A00(null, num32, zA1b ? 1 : 0, jA0522);
            TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
            Layout.Alignment alignment22 = Layout.Alignment.ALIGN_NORMAL;
            InterfaceC90634Ku interfaceC90634Ku22 = AbstractC43861wL.A03;
            EnumC49722Gy enumC49722Gy22 = EnumC49722Gy.A04;
            c2h4A0V32.A00(new C2H1(alignment22, truncateAt22, interfaceC90634Ku22, null, c29xA0022, c29w22, enumC49722Gy22, c29v22, null, c29t32, migColorScheme22, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
            c2h4A0V32.A00(new C2H1(alignment22, truncateAt22, interfaceC90634Ku22, null, AbstractC22362AkN.A0c(null, enumC45451zD22, num32, zA1b ? 1 : 0), c29w22, enumC49722Gy22, c29v22, null, C29T.A04, migColorScheme22, null, str22, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
            String strA0862 = AbstractC480029j.A08(c2h4A0V32, 2132030337);
            C29T c29t42 = C29T.A03;
            c26tA0H = AbstractC22355AkG.A0I(new C2H1(alignment22, truncateAt22, interfaceC90634Ku22, AbstractC165607oQ.A0b(C22597AoG.A00(this, 12)), null, c29w22, enumC49722Gy22, C29V.A07, null, c29t42, migColorScheme22, null, strA0862, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s632, c2h4A0V32, c29xA0V22);
        } else {
            int iOrdinal2 = this.A01.ordinal();
            if (iOrdinal2 == zA1b) {
                C41681s6 c41681s64 = c2h4A0V.A00;
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                String strA087 = AbstractC480029j.A08(c2h4A0V4, 2132030305);
                C29T c29t5 = C29T.A0D;
                C29V c29v3 = C29V.A08;
                C29X c29xA0L = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, zA1b ? 1 : 0);
                MigColorScheme migColorScheme3 = this.A02;
                C29W c29w3 = C29W.A02;
                TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku3 = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy3 = EnumC49722Gy.A04;
                c2h4A0V4.A00(new C2H1(alignment3, truncateAt3, interfaceC90634Ku3, null, c29xA0L, c29w3, enumC49722Gy3, c29v3, null, c29t5, migColorScheme3, null, strA087, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                c26tA0H = AbstractC165617oR.A0H(new C2H1(alignment3, truncateAt3, interfaceC90634Ku3, null, null, c29w3, enumC49722Gy3, c29v3, null, C29T.A04, migColorScheme3, null, AbstractC480029j.A08(c2h4A0V4, 2132030304), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s64, c2h4A0V4);
            } else if (iOrdinal2 == 1) {
                C41681s6 c41681s65 = c2h4A0V.A00;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
                String strA088 = AbstractC480029j.A08(c2h4A0V5, 2132030309);
                C29T c29t6 = C29T.A0D;
                C29V c29v4 = C29V.A08;
                C29X c29xA0L2 = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, zA1b ? 1 : 0);
                MigColorScheme migColorScheme4 = this.A02;
                C29W c29w4 = C29W.A02;
                TextUtils.TruncateAt truncateAt4 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment4 = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku4 = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy4 = EnumC49722Gy.A04;
                c2h4A0V5.A00(new C2H1(alignment4, truncateAt4, interfaceC90634Ku4, null, c29xA0L2, c29w4, enumC49722Gy4, c29v4, null, c29t6, migColorScheme4, null, strA088, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                c26tA0H = AbstractC165617oR.A0H(new C2H1(alignment4, truncateAt4, interfaceC90634Ku4, null, null, c29w4, enumC49722Gy4, c29v4, null, C29T.A04, migColorScheme4, null, AbstractC480029j.A08(c2h4A0V5, 2132030308), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s65, c2h4A0V5);
            } else if (iOrdinal2 != 2) {
                C29X c29xA003 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
                C41681s6 c41681s66 = c2h4A0V.A00;
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
                String strA089 = AbstractC480029j.A08(c2h4A0V6, 2132030330);
                C29T c29t7 = C29T.A0D;
                C29V c29v5 = C29V.A08;
                C29X c29xA0L3 = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, zA1b ? 1 : 0);
                MigColorScheme migColorScheme5 = this.A02;
                C29W c29w5 = C29W.A02;
                TextUtils.TruncateAt truncateAt5 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment5 = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku5 = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy5 = EnumC49722Gy.A04;
                c2h4A0V6.A00(new C2H1(alignment5, truncateAt5, interfaceC90634Ku5, null, c29xA0L3, c29w5, enumC49722Gy5, c29v5, null, c29t7, migColorScheme5, null, strA089, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                if (iOrdinal2 == 3) {
                    i = 2132030313;
                } else if (iOrdinal2 == 4) {
                    i = 2132030333;
                } else if (iOrdinal2 == 5) {
                    i = 2132030326;
                } else if (iOrdinal2 != 6) {
                    strA08 = "";
                    c26tA0H = AbstractC22355AkG.A0I(new C2H1(alignment5, truncateAt5, interfaceC90634Ku5, null, null, c29w5, enumC49722Gy5, c29v5, null, C29T.A04, migColorScheme5, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s66, c2h4A0V6, c29xA003);
                } else {
                    i = 2132030338;
                }
                strA08 = AbstractC480029j.A08(c2h4A0V6, i);
                c26tA0H = AbstractC22355AkG.A0I(new C2H1(alignment5, truncateAt5, interfaceC90634Ku5, null, null, c29w5, enumC49722Gy5, c29v5, null, C29T.A04, migColorScheme5, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s66, c2h4A0V6, c29xA003);
            } else {
                C41681s6 c41681s67 = c2h4A0V.A00;
                C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s67);
                String strA0810 = AbstractC480029j.A08(c2h4A0V7, 2132030321);
                C29T c29t8 = C29T.A0D;
                C29X c29xA0L4 = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, zA1b ? 1 : 0);
                C29V c29v6 = C29V.A08;
                MigColorScheme migColorScheme6 = this.A02;
                C29W c29w6 = C29W.A02;
                TextUtils.TruncateAt truncateAt6 = TextUtils.TruncateAt.END;
                Layout.Alignment alignment6 = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku6 = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy6 = EnumC49722Gy.A04;
                c2h4A0V7.A00(new C2H1(alignment6, truncateAt6, interfaceC90634Ku6, null, c29xA0L4, c29w6, enumC49722Gy6, c29v6, null, c29t8, migColorScheme6, null, strA0810, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                c26tA0H = AbstractC165617oR.A0H(new C2H1(alignment6, truncateAt6, interfaceC90634Ku6, null, null, c29w6, enumC49722Gy6, c29v6, null, C29T.A04, migColorScheme6, null, AbstractC480029j.A08(c2h4A0V7, 2132030322), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s67, c2h4A0V7);
            }
        }
        return AbstractC165607oQ.A0a(c26tA0H, c41681s6, c2h4A0V, c29xA0P);
    }
}
