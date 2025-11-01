package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bha */
/* loaded from: classes6.dex */
public final class C24549Bha extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public MigColorScheme A02;
    public Function0 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0F = AbstractC22355AkG.A0F();
        C29X c29x = this.A01;
        Integer num = C0RG.A01;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 1.0f, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        long jA08 = AbstractC22358AkJ.A08();
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0N = AbstractC22362AkN.A0N(c29xA0d, 4.0d, 0);
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0U(c29xA0N, AbstractC165607oQ.A0s(num2, 0, jA08), 0, jA0G), num2, C22540AnK.A01(this, 29), 2);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        Drawable drawableA09 = AbstractC22356AkH.A09(EnumC34131dQ.A5o, c45761zkA0F, migColorScheme);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C79083lw c79083lwA05 = C79073lv.A05(c41681s62);
        c79083lwA05.A2S(drawableA09);
        c79083lwA05.A2T(migColorScheme);
        c79083lwA05.A2P(36.0f);
        c79083lwA05.A2U("");
        C79073lv c79073lvA2O = c79083lwA05.A2O();
        Integer num3 = C0RG.A00;
        AbstractC165627oS.A1I(c79073lvA2O, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61692qy.A01(null, num3, c28u, 1));
        C28u c28u2 = C28u.STRETCH;
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0q(num, 1.0f, 1), num3, 0), 24.0d, 0);
        Integer num4 = C0RG.A0u;
        C29X c29xA012 = C61692qy.A01(c29xA0I, num4, true, 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132034156);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(17.0d);
        int iB7S = migColorScheme.B7S();
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA08, 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jDoubleToRawLongBits);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC22364AkP.A14(c2imA0Y, true);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1J(c2imA0Y, true, false);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132034155);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(13.0d);
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s63, strA082, 0, migColorScheme.BCT());
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, 0, jDoubleToRawLongBits2);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, false);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, false);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y2);
        c2h4A0V.A00(C2H5.A0L(c41681s62, c2h4A0V2, c29xA012, c28u2, enumC49622Gn2));
        Drawable drawableA0A = AbstractC22355AkG.A0F().A0A(EnumC34131dQ.A1u, 0);
        C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1), num4, true, 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c2h4A0V3.A00, 0);
        AbstractC22356AkH.A1C(c49312FhA0g);
        c49312FhA0g.A17(2132018534);
        c49312FhA0g.A1s(AnonymousClass277.LEFT, 4.0f);
        c49312FhA0g.A2Q();
        AbstractC165627oS.A1H(c49312FhA0g.A2N(), c41681s62, c2h4A0V3, c2h4A0V, c29xA0N2);
        AnonymousClass271 anonymousClass271A0k = C2H5.A0k(c41681s6, c2h4A0V, c29xA01, c28u, c28u, enumC49622Gn);
        if (this.A04) {
            AbstractC37926I0w abstractC37926I0wA0q = AbstractC40391JCi.A00(c41681s6).A0q(anonymousClass271A0k);
            abstractC37926I0wA0q.A06 = C22540AnK.A00(this, 28);
            abstractC37926I0wA0q.A08 = "empty-state-row-component";
            C37911I0e c37911I0eA00 = AbstractC41931Jrw.A00(c41681s6);
            c37911I0eA00.A02 = EnumC39736Iu5.A03;
            abstractC37926I0wA0q.A0s(c37911I0eA00);
            abstractC37926I0wA0q.A09 = "android.widget.Button";
            C1GB c1gbA0T = abstractC37926I0wA0q.A0T(CallerContext.A08);
            if (c1gbA0T != null) {
                return c1gbA0T;
            }
        }
        return anonymousClass271A0k;
    }
}
