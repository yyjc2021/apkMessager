package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bng, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24927Bng extends C1H4 {
    public static final List A03 = AbstractC16250gj.A1H(new BR4(1, 2132022735, "not_accurate"), new BR4(2, 2132022736, "not_relevant"), new BR4(3, 2132022734, "harmful_or_offensive"), new BR4(4, 2132022740, "something_else"));
    public FbUserSession A00;
    public C27018CnU A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29486DtP.A00);
        MigColorScheme migColorScheme = this.A02;
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        c33291beA0Z.A01 = false;
        boolean zA1Z = AbstractC22362AkN.A1Z(c33291beA0Z, migColorScheme);
        int iAeB = migColorScheme.AeB();
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0P = AbstractC22362AkN.A0P(C61682qx.A00(null, C0RG.A0I, 0, C18O.A05(enumC45451zD)), AbstractC22352AkD.A00(enumC45451zD), 0);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0P, num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s62, migColorScheme);
        AbstractC22354AkF.A1W(c93934aXA0l, c2h4A0V, 2132022739);
        c93934aXA0l.A2P();
        C28260DSg.A01(c93934aXA0l, this, 55);
        c93934aXA0l.A0T();
        c93934aXA0l.A2Z(false);
        c93934aXA0l.A2a(false);
        c93934aXA0l.A2b(true);
        c93934aXA0l.A01.A05 = EnumC93924aW.A02;
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0l);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022737);
        long jA05 = AbstractC22352AkD.A05(C2IH.A06.textSizeSp);
        int iAGo = AbstractC40516JHj.A00(c41681s62.A0C.getApplicationContext()).AGo(EnumC40033Iyx.A06, zA1Z);
        long jA052 = C18O.A05(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        long jA053 = C18O.A05(enumC45451zD2);
        Integer num2 = C0RG.A0G;
        C29X c29xA002 = C61682qx.A00(null, num2, 0, jA053);
        Integer num3 = C0RG.A0D;
        C29X c29xA003 = C61672qw.A00(AbstractC22361AkM.A0M(c29xA002, AbstractC165607oQ.A0s(num3, 0, jA052), num, 1.0f, 1), C0RG.A0C, 0.0f, 1);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, 0, iAGo);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA05);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        AbstractC165627oS.A1L(c2imA0Y, null, 0);
        AbstractC22358AkJ.A1M(c2imA0Y, false);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA003, c2imA0Y);
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(AbstractC22362AkN.A0c(null, enumC45451zD, num2, 0), C0RG.A0A, 0, C18O.A05(enumC45451zD)), num3, 0, C18O.A05(enumC45451zD2));
        C1287564u c1287564u = new C1287564u(c41681s62);
        c1287564u.A02(1 - num.intValue() != 0 ? 16.0f : 8.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564u.A07(anonymousClass277, AbstractC165607oQ.A02(enumC45451zD));
        c1287564u.A08(anonymousClass277, iAeB);
        C29X c29xA01 = C61692qy.A01(c29xA004, num, c1287564u.A01(), 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        for (BR4 br4 : A03) {
            C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V2);
            DAl dAlA01 = DAl.A01();
            dAlA01.A00 = br4.A01;
            dAlA01.A07 = migColorScheme;
            int i = br4.A00;
            DAl.A03(dAlA01, c2h4A0V2, i);
            dAlA01.A08 = AbstractC480029j.A08(c2h4A0V2, i);
            dAlA01.A04 = new DRR(br4, c2jgA00, 31);
            dAlA01.A06 = CJ8.REGULAR;
            String str = br4.A02;
            dAlA01.A05 = AbstractC26529CfD.A00(new DSK(c2jgA00, br4, 3), migColorScheme, "", 0, C24750yX.areEqual(str, c2jgA00.A00()));
            dAlA01.A06(new C57A(AbstractC50172Iv.A03(0.0f, iAeB, migColorScheme.BCk()), new DRR(br4, c2jgA00, 32), null, null, null, "android.widget.RadioButton", migColorScheme.hashCode(), true, C24750yX.areEqual(str, c2jgA00.A00())));
            AbstractC22359AkK.A1L(c2h4A0V2, dAlA01.A05(), c58hA0X);
        }
        AbstractC22354AkF.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s62);
        c22935Au7A05.A2Q(migColorScheme);
        c22935Au7A05.A2S(AbstractC480029j.A08(c2h4A0V, 2132022738));
        c22935Au7A05.A0Y(1.0f);
        c22935Au7A05.A2M(AnonymousClass001.A1S(c2jgA00.A00()));
        c22935Au7A05.A0Z(0.0f);
        c22935Au7A05.A01.A01 = new DS3(c2jgA00, this, 41);
        return AbstractC165607oQ.A0a(c22935Au7A05.A2N(), c41681s6, c2h4A0V, c29xA00);
    }
}
