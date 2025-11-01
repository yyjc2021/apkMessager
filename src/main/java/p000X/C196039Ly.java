package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Spanned;
import android.view.ActionMode;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196039Ly extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public BOZ A02;
    public C137236bs A03;
    public AnonymousClass705 A04;
    public C146356sR A05;
    public C147186tn A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        AnonymousClass271 anonymousClass271A0c;
        BOY boyA0w;
        C23672BHh c23672BHhA0w;
        HT4 ht4;
        String strA0t;
        int i = 0;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        byte b5 = 0;
        byte b6 = 0;
        byte b7 = 0;
        byte b8 = 0;
        byte b9 = 0;
        byte b10 = 0;
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C41681s6 c41681s6 = c479229a.A06;
        ActionMode.Callback callback = null;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        byte b19 = 0;
        byte b20 = 0;
        byte b21 = 0;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        float fA02 = AbstractC165607oQ.A02(EnumC45451zD.A07);
        C24750yX.A0G(c26uA01, 0);
        c26uA01.A0l(fA02);
        AbstractC1283062i.A00(c26uA01);
        C29Y c29y = C29X.A02;
        C147186tn c147186tn = this.A06;
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        Integer num = C0RG.A0u;
        int iCsH = interfaceC22548AnS.CsH(num);
        Integer num2 = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num2, AbstractC165607oQ.A0f(iCsH), 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BOZ boz = this.A02;
        if (boz == null || (boyA0w = boz.A0w()) == null || (c23672BHhA0w = boyA0w.A0w()) == null || (ht4 = (HT4) c23672BHhA0w.A0N(C9G2.class, -1761395294)) == null || (strA0t = ht4.A0t(1565793390)) == null) {
            anonymousClass271A0c = null;
        } else {
            InterfaceC22548AnS interfaceC22548AnS2 = this.A06.A03;
            C24750yX.A0K(interfaceC22548AnS2, "null cannot be cast to non-null type com.facebook.xapp.bolt.theme.mds.MdsBoltTheme");
            Integer num3 = C0RG.A01;
            C29X c29xA0P = AbstractC165637oT.A0P(C61672qw.A00(null, num3, 1.0f, 1), num2, 0);
            long jA05 = C18O.A05(EnumC45451zD.A04);
            long jA052 = C18O.A05(EnumC45451zD.A05);
            C29X c29xA00 = C61682qx.A00(c29xA0P, C0RG.A08, 0, jA05);
            Integer num4 = C0RG.A03;
            C29X c29xA002 = C61682qx.A00(c29xA00, num4, 0, jA052);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C29X c29xA0R = AbstractC165637oT.A0R(C61672qw.A00(null, num3, 1.0f, 1), num, 2, true);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C29X c29xA0O = AbstractC165637oT.A0O(null, num4, EnumC45451zD.A09.A00(), 0);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            Context context = c41681s64.A0C;
            Spanned spannedA00 = C0WA.A00(context.getResources(), new String[]{strA0t}, 2132030990);
            int iCsH2 = ((C5NW) interfaceC22548AnS2).CsH(C0RG.A0c);
            C29T c29t = C29T.A02;
            long jA0A = AbstractC165637oT.A0A(AbstractC165607oQ.A03(c29t));
            Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(context);
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s64, spannedA00, 0, iCsH2);
            AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, jA0A);
            AbstractC165647oU.A0r(typefaceA00, c2h4A0V3, c2imA0Y, jA04);
            AbstractC165637oT.A1G(c2imA0Y, null, false);
            c2imA0Y.A2l(1);
            c2imA0Y.A33(null);
            AbstractC165637oT.A1E(c2h4A0V3, c2imA0Y, jA04);
            AbstractC165637oT.A1J(c2imA0Y, true, false);
            AbstractC165637oT.A14(interfaceC90634Ku, c2h4A0V3, c29xA0O, c2imA0Y);
            anonymousClass271A0c = AbstractC165607oQ.A0c(C2H5.A06(c41681s63, c2h4A0V3, c29xA0R), c41681s62, c2h4A0V2, c29xA002);
        }
        c2h4A0V.A00(anonymousClass271A0c);
        C29X c29xA0K = AbstractC165637oT.A0K(C61692qy.A01(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), num2, C28u.STRETCH, 1), AbstractC165607oQ.A0r(0, AbstractC480029j.A03(c2h4A0V)), 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190008));
        C41681s6 c41681s65 = c2h4A0V.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s66 = c2h4A0V4.A00;
        C137236bs c137236bs = this.A03;
        C146356sR c146356sR = this.A05;
        AnonymousClass705 anonymousClass705 = this.A04;
        C89744Gn c89744Gn = this.A01;
        String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132023842);
        int i2 = C01882._name_removed__res_0x7f19001b;
        c2h4A0V4.A00(new C168937v6(callback, b21 == true ? 1 : 0, fbUserSession, b20 == true ? 1 : 0, b19 == true ? 1 : 0, b18 == true ? 1 : 0, b17 == true ? 1 : 0, c41681s66, c89744Gn, b16 == true ? 1 : 0, b15 == true ? 1 : 0, c137236bs, anonymousClass705, c146356sR, c147186tn, b14 == true ? 1 : 0, b13 == true ? 1 : 0, strA08, b12 == true ? 1 : 0, b11 == true ? 1 : 0, i, b10 == true ? 1 : 0, b9 == true ? 1 : 0, b8 == true ? 1 : 0, i2, i2, C01882._name_removed__res_0x7f19000c, b7 == true ? 1 : 0, b6 == true ? 1 : 0, b5 == true ? 1 : 0, b4 == true ? 1 : 0, -3670528, 7, b3 == true ? 1 : 0, b2 == true ? 1 : 0, b == true ? 1 : 0));
        C80W c80wA05 = C80V.A05(c41681s66);
        c80wA05.A2R(fbUserSession);
        AbstractC49322Fi.A00(c80wA05, C61672qw.A00(null, C0RG.A01, 0.0f, 1));
        c80wA05.A1Q(AbstractC168877uz.A00(C41681s6.A00(c41681s66)));
        c80wA05.A2S(anonymousClass705.A03);
        C80W.A06(c45761zkA0O, interfaceC22548AnS, c80wA05).A06 = c89744Gn;
        AbstractC165627oS.A1H(c80wA05.A2N(), c41681s65, c2h4A0V4, c2h4A0V, c29xA0K);
        return AbstractC165607oQ.A0X(c26uA01, C2H5.A0F(c41681s6, c2h4A0V, c29xA0d));
    }
}
