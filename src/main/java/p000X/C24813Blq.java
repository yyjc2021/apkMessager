package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* renamed from: X.Blq */
/* loaded from: classes6.dex */
public final class C24813Blq extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C22833AsR A02;
    public EAV A03;
    public C26896ClL A04;
    public C21D A05;
    public MigColorScheme A06;
    public ImmutableList A07;
    public Integer A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        Integer num;
        Integer num2;
        C24750yX.A0G(c479229a, 0);
        C37601jo c37601jo = (C37601jo) C272118f.A01(66943);
        C29Y c29y = C29X.A02;
        int iBHB = this.A06.BHB();
        Integer num3 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num3, AbstractC165607oQ.A0f(iBHB), 2)), num3, E3Z.A00(this, 9));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        MigColorScheme migColorScheme = this.A06;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2S(2132030347);
        c93934aXA05.A2Q();
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ("");
        c141436jZ.A00(migColorScheme);
        AbstractC22353AkE.A1E(EnumC34131dQ.A4V, c45761zkA0O, c141436jZ);
        c93934aXA05.A2W(DSI.A00(c141436jZ, this, 67));
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA05, C28261DSh.A00(this, 147), false);
        FbUserSession fbUserSession = this.A01;
        boolean zA1P = AnonymousClass001.A1P(C18N.A08(C37601jo.A00(c37601jo), 36605061371272651L), 1);
        if (this.A0A || (zA1P && this.A08 == C0RG.A01)) {
            int i2 = 0;
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            C120905mt c120905mt = new C120905mt();
            do {
                long jA05 = AbstractC165617oR.A05();
                long jA052 = AbstractC22357AkI.A05();
                C29X c29xA0J = AbstractC22362AkN.A0J(null, 2.0d, 0);
                Integer num4 = C0RG.A03;
                C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA0J, num4, 0, jA052), C0RG.A04, 0, jA05);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                BZJ bzjA05 = C25379Bvf.A05(c41681s63);
                C27773D3j c27773D3j = D50.A04;
                bzjA05.A2Q(c27773D3j.A01(i2));
                bzjA05.A2R(EnumC25909CJh.A02);
                bzjA05.A0p(40.0f);
                bzjA05.A0a(40.0f);
                c2h4A0V2.A00(bzjA05.A2N());
                C29X c29xA002 = C61682qx.A00(AbstractC22360AkL.A0T(null, 0, jA052), num4, 0, jA052);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                C41681s6 c41681s64 = c2h4A0V3.A00;
                BZJ bzjA052 = C25379Bvf.A05(c41681s64);
                bzjA052.A2Q(c27773D3j.A01(i2));
                EnumC25909CJh enumC25909CJh = EnumC25909CJh.A04;
                bzjA052.A2R(enumC25909CJh);
                bzjA052.A0p(211.0f);
                bzjA052.A0a(20.0f);
                bzjA052.A2P(8.0f);
                c2h4A0V3.A00(bzjA052.A2N());
                BZJ bzjA053 = C25379Bvf.A05(c41681s64);
                bzjA053.A2Q(c27773D3j.A01(i2));
                bzjA053.A2R(enumC25909CJh);
                bzjA053.A0p(103.0f);
                bzjA053.A0a(12.0f);
                bzjA053.A2P(8.0f);
                bzjA053.A0s(5.0f);
                AbstractC165627oS.A1I(bzjA053.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
                c120905mt.A00(C2H5.A0Y(c41681s62, c2h4A0V2, c29xA00));
                i2++;
            } while (i2 < 7);
            c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        } else {
            if (C18N.A08(C37601jo.A00((C37601jo) C272118f.A01(66943)), 36605061371272651L) == 2 && ((num = this.A08) == (num2 = C0RG.A01) || num == C0RG.A0C)) {
                long jA0E = AbstractC165627oS.A0E();
                Integer num5 = C0RG.A0C;
                C29X c29xA0L = AbstractC22362AkN.A0L(C61692qy.A01(C61682qx.A00(null, num5, 0, jA0E), num3, C28u.CENTER, 1), 10.0d, 0);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                Integer num6 = this.A08;
                if (num6 == num2) {
                    MigColorScheme migColorScheme2 = this.A06;
                    c2h4A0V4.A00(new C24936Bnp(AbstractC22362AkN.A0O(null, 4.0d, 0), EnumC45781zm.A0J, migColorScheme2, Float.valueOf(16.0f)));
                    String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132030363);
                    C29T c29t = C29T.A04;
                    c2h4A0V4.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A02, EnumC49722Gy.A04, C29V.A09, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                }
                if (num6 == num5) {
                    String strA0M = AbstractC10760Rg.A0M(AbstractC480029j.A08(c2h4A0V4, 2132030362), ' ');
                    C29T c29t2 = C29T.A04;
                    C29V c29v = C29V.A09;
                    MigColorScheme migColorScheme3 = this.A06;
                    C29W c29w = C29W.A02;
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                    EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                    c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, c29t2, migColorScheme3, null, strA0M, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                    c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22360AkL.A0W(null, E3Z.A00(this, 8), 2), c29w, enumC49722Gy, C29V.A07, null, C29T.A05, migColorScheme3, null, AbstractC480029j.A08(c2h4A0V4, 2132030361), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                }
                AbstractC22353AkE.A1J(c41681s62, c2h4A0V4, c2h4A0V, c29xA0L);
            }
            if (C18N.A1X(C37601jo.A00(c37601jo), 36323586394771796L)) {
                C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
                C22827AsL c22827AsL = c22826AsKA05.A01;
                c22827AsL.A07 = true;
                c22827AsL.A08 = false;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
                DNU dnu = new DNU(fbUserSession, this, 1);
                C4GG c4ggA0e = C18N.A0e(this.A07);
                while (c4ggA0e.hasNext()) {
                    C22614AoY c22614AoY = (C22614AoY) c4ggA0e.next();
                    C24750yX.A0F(c22614AoY);
                    c2h4A0V5.A00(new C25219BsW(fbUserSession, this.A03, c22614AoY, this.A05, dnu, this.A06, C0RG.A0Y, -1));
                }
                C22826AsK.A07(C2H5.A03(c41681s62, c2h4A0V5), c2h4A0V, c22826AsKA05);
            } else {
                long jA042 = AbstractC165617oR.A04();
                C4FK c4fk2 = C120885mr.A0S;
                AnonymousClass050 anonymousClass0502 = c41681s62.A03.A01;
                C77983jn c77983jn2 = anonymousClass0502.A02;
                boolean z2 = anonymousClass0502.A0Y;
                C120905mt c120905mt2 = new C120905mt();
                DNU dnu2 = new DNU(fbUserSession, this, 0);
                C4GG c4ggA0e2 = C18N.A0e(this.A07);
                while (c4ggA0e2.hasNext()) {
                    C22614AoY c22614AoY2 = (C22614AoY) c4ggA0e2.next();
                    c120905mt2.A02(new C25219BsW(fbUserSession, this.A03, c22614AoY2, this.A05, dnu2, this.A06, C0RG.A0Y, -1), c22614AoY2.A06);
                }
                c2h4A0V.A00(new C120995n2(c4fk2, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn2, AbstractC165617oR.A02(c2h4A0V, jA042), z2), c120905mt2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
            }
        }
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132030358);
        C29T c29t3 = C29T.A04;
        C29V c29v2 = C29V.A0B;
        MigColorScheme migColorScheme4 = this.A06;
        C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0G(null, AbstractC22353AkE.A02(), 0), C29W.A02, EnumC49722Gy.A04, c29v2, null, c29t3, migColorScheme4, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        C22824AsI c22824AsIA06 = C22824AsI.A06(c41681s62, migColorScheme4);
        c22824AsIA06.A2T(AbstractC480029j.A08(c2h4A0V, 2132030357));
        E3Z e3zA00 = E3Z.A00(this, 6);
        Integer num7 = C0RG.A1G;
        AbstractC22361AkM.A1D(c22824AsIA06, null, num7, e3zA00, 2);
        ImmutableList immutableList = this.A07;
        if (immutableList.size() >= 1 && C18N.A1X(C37601jo.A00(c37601jo), 36323586394837333L)) {
            String quantityString = AbstractC480329m.A01(c2h4A0V).A02.getQuantityString(R.plurals._name_removed__res_0x7f1200e6, immutableList.size(), Arrays.copyOf(AnonymousClass001.A1Z(immutableList.size()), 1));
            if (quantityString == null) {
                quantityString = "";
            }
            c22824AsIA06.A2T(quantityString);
        }
        if (this.A09) {
            c22824AsIA06.A01.A05 = EnumC94054aj.A03;
        }
        C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s62);
        c24068BZpA06.A2R(migColorScheme4);
        c24068BZpA06.A2T(AbstractC480029j.A08(c2h4A0V, 2132030360));
        AbstractC22361AkM.A1D(c24068BZpA06, null, num7, E3Z.A00(this, 7), 2);
        C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
        C24750yX.A0C(c25458BwwA2N);
        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s62);
        AbstractC165617oR.A1H(c22790ArhA05, EnumC45451zD.A06);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC165617oR.A1F(c22790ArhA05, enumC45451zD);
        c22790ArhA05.A0x(30.0f);
        c22790ArhA05.A2O(AbstractC165607oQ.A02(enumC45451zD));
        c22790ArhA05.A2Q(c2h1);
        boolean zA1P2 = AnonymousClass001.A1P(C18N.A08(C37601jo.A00(c37601jo), 36605061371272651L), 1);
        if (!this.A0A && ((!zA1P2 || this.A08 != C0RG.A01) && !immutableList.isEmpty())) {
            c22790ArhA05.A2Q(c22824AsIA06.A2N());
        }
        C22789Arg c22789ArgA06 = C22790Arh.A06(c25458BwwA2N, c22790ArhA05);
        C24750yX.A0C(c22789ArgA06);
        return AbstractC165607oQ.A0Y(c22789ArgA06, c41681s6, c2h4A0V, c29xA0Y);
    }
}
