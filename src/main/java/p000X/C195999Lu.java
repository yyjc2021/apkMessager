package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.List;

/* renamed from: X.9Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195999Lu extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public String A04;
    public List A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String quantityString;
        AnonymousClass271 anonymousClass271A0J;
        C24750yX.A0G(c479229a, 0);
        int i = this.A01;
        C2O6 c2o6 = new C2O6(i, i);
        int iA06 = AbstractC43351vP.A06(i, (int) (255.0f * 1.0f));
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165637oT.A0I(C61682qx.A00(null, C0RG.A0Y, 0, Double.doubleToRawLongBits(155.0d)), 245.0d, 0), AbstractC165607oQ.A0r(0, AbstractC480029j.A04(c479229a)), 0, AbstractC480029j.A03(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A1u, iA06);
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A0N, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A04;
        C29T c29t = C29T.A05;
        MigColorScheme migColorScheme = this.A03;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MIDDLE;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c2o6, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
        Integer num = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 0.0f, 1);
        C28u c28u = C28u.FLEX_END;
        Integer num2 = C0RG.A00;
        C29X c29xA003 = C61682qx.A00(C61692qy.A01(c29xA002, num2, c28u, 1), C0RG.A09, 0, AbstractC480029j.A03(c2h4A0V2));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(c29xA003, num, 0, jA06), num2, 0, jA06);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c2h4A0V3.A00, 0);
        c49312FhA0g.A0p(16.0f);
        c49312FhA0g.A0a(16.0f);
        c49312FhA0g.A2Q();
        AbstractC165627oS.A1H(c49312FhA0g.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA004);
        c2h4A0V.A00(C2H5.A0W(c41681s62, c2h4A0V2, c29xA0P));
        int i2 = this.A00;
        if (i2 == 0) {
            quantityString = AbstractC480029j.A08(c2h4A0V, 2132034501);
        } else if (i2 > 20) {
            quantityString = AbstractC480029j.A09(c2h4A0V, 20, 2132034502);
        } else {
            quantityString = AbstractC480329m.A00(c2h4A0V).getResources().getQuantityString(R.plurals._name_removed__res_0x7f120113, i2, AnonymousClass001.A1Z(i2));
            C24750yX.A0C(quantityString);
        }
        C29X c29xA005 = C61682qx.A00(AbstractC165637oT.A0P(C61672qw.A00(null, num, 0.0f, 1), num2, 0), C0RG.A0A, 0, AbstractC480029j.A02(c2h4A0V));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        List list = this.A05;
        if (list.isEmpty()) {
            anonymousClass271A0J = null;
        } else {
            C56812gb c56812gb = new C56812gb(list, null);
            C29X c29xA006 = C61682qx.A00(null, C0RG.A0B, 0, AbstractC480029j.A02(c2h4A0V4));
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            C56842ge c56842geA05 = C56832gd.A05(c2h4A0V5.A00);
            c56842geA05.A2T(this.A02);
            c56842geA05.A2U(this.A03);
            c56842geA05.A2R(16.0f);
            c56842geA05.A2S(3);
            c56842geA05.A2V(c56812gb);
            c56842geA05.A0Z(0.0f);
            anonymousClass271A0J = AbstractC165617oR.A0J(c56842geA05.A2N(), c41681s64, c2h4A0V5, c29xA006);
        }
        c2h4A0V4.A00(anonymousClass271A0J);
        AbstractC165627oS.A1H(new C2H1(alignment, TextUtils.TruncateAt.END, interfaceC90634Ku, null, null, null, enumC49722Gy, c2o6, null, C29T.A04, this.A03, null, quantityString, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s62, c2h4A0V4, c2h4A0V, c29xA005);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0L);
    }
}
