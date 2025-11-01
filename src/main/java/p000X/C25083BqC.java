package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BqC */
/* loaded from: classes6.dex */
public final class C25083BqC extends C1H4 {
    public final InterfaceC30067E7e A00;
    public final Function0 A01;
    public final Function0 A02;
    public final Function0 A03;
    public final FbUserSession A04;
    public final MigColorScheme A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C25083BqC(FbUserSession fbUserSession, InterfaceC30067E7e interfaceC30067E7e, MigColorScheme migColorScheme, Function0 function0, Function0 function02, Function0 function03, boolean z, boolean z2) {
        C24750yX.A0H(fbUserSession, 1, migColorScheme);
        AbstractC22362AkN.A1U(function0, function02, function03);
        this.A04 = fbUserSession;
        this.A05 = migColorScheme;
        this.A08 = z;
        this.A07 = z2;
        this.A00 = interfaceC30067E7e;
        this.A06 = true;
        this.A02 = function0;
        this.A01 = function02;
        this.A03 = function03;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0u, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190002)), C0RG.A1O, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190004));
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0P(c29xA00, num, zA1b ? 1 : 0), num, E3Z.A00(this, 31));
        C41681s6 c41681s6 = c479229a.A06;
        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
        FbUserSession fbUserSession = this.A04;
        c79063luA05.A2R(fbUserSession);
        c79063luA05.A2S(EnumC34141dR.A1t);
        c79063luA05.A2Q();
        MigColorScheme migColorScheme = this.A05;
        c79063luA05.A2Y(migColorScheme);
        EnumC79033lr enumC79033lr = EnumC79033lr.A04;
        c79063luA05.A2X(enumC79033lr);
        AbstractC22356AkH.A1L(c79063luA05, E3Z.A00(this, 30));
        C28u c28u = C28u.CENTER;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA003 = C61682qx.A00(null, C0RG.A1G, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132030347);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        C29W c29w = C29W.A02;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA01, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, true, zA1b));
        if (this.A06) {
            AbstractC22353AkE.A1P(c79063luA05, c2h4A0V3, 2132024633);
            AbstractC22353AkE.A1L(c2h4A0V3, c79063luA05);
        }
        AbstractC165627oS.A1I(C2H5.A0W(c41681s63, c2h4A0V3, c29xA003), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        if (this.A08) {
            boolean z = this.A07;
            C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1);
            if (z) {
                C29X c29xA004 = C61682qx.A00(AbstractC165607oQ.A0d(null, c61672qwA0q), C0RG.A02, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c2h4A0V4.A00);
                c79063luA0f.A2S(EnumC34141dR.A1I);
                c79063luA0f.A2Q();
                c79063luA0f.A2Y(migColorScheme);
                c79063luA0f.A2L("");
                c79063luA0f.A2X(enumC79033lr);
                AbstractC22356AkH.A1L(c79063luA0f, E3Z.A00(this, 28));
                c79063luA0f.A2A("inbox_pymk_three_dot_menu_icon");
                AbstractC165627oS.A1I(c79063luA0f.A2O(), c41681s62, c2h4A0V4, c2h4A0V, c29xA004);
            } else {
                C29X c29xA0d = AbstractC165607oQ.A0d(null, c61672qwA0q);
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
                String strA082 = AbstractC480029j.A08(c2h4A0V5, 2132030346);
                AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, AbstractC165607oQ.A0b(E3Z.A00(this, 29)), AbstractC165637oT.A0T(AbstractC22363AkO.A0J(C61692qy.A01(null, num, c28u, 1), enumC45451zD, zA1b ? 1 : 0), C0RG.A08, "inbox_pymk_see_more_link_text"), c29w, enumC49722Gy, C29V.A07, null, c29t, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V5, c2h4A0V, c29xA0d);
            }
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0Y);
    }
}
