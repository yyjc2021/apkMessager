package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BdR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24292BdR extends C1H4 {
    public CYT A00;
    public MigColorScheme A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        long jA052 = C18O.A05(EnumC45451zD.A06);
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA05);
        Integer num2 = C0RG.A07;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jA052);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        CYT cyt = this.A00;
        String str = cyt.A02;
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        C24750yX.A0D(interfaceC90634Ku);
        MigColorScheme migColorScheme = this.A01;
        long jA06 = AbstractC22359AkK.A06();
        Integer num3 = C0RG.A03;
        C29X c29xA003 = C61682qx.A00(null, num3, zA1b ? 1 : 0, jA06);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        CharSequence charSequence = cyt.A00;
        C29T c29t2 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, true, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA002), c41681s6);
        String str2 = cyt.A03;
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            AbstractC22356AkH.A1F(c2h4A0O, null, migColorScheme, zA1b ? 1 : 0);
            c2h4A0O.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(AbstractC22362AkN.A0c(null, enumC45451zD, num, zA1b ? 1 : 0), num2, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A04)), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        }
        C26T c26tA03 = C2H5.A03(c41681s6, c2h4A0O);
        Integer num4 = C0RG.A00;
        C29X c29xA004 = C61672qw.A00(null, num4, 100.0f, zA1b ? 1 : 0);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        C29X c29xA0c = AbstractC22362AkN.A0c(c29xA004, enumC45451zD2, num3, zA1b ? 1 : 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C22826AsK.A07(c26tA03, c2h4A0V2, C22827AsL.A05(c41681s62));
        C29X c29xA005 = C61672qw.A00(null, num4, 100.0f, zA1b ? 1 : 0);
        long jA053 = C18O.A05(enumC45451zD2);
        C2H6 c2h6A0f = (str2 == null || AbstractC18130li.A0Q(str2)) ? AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)) : null;
        C29X c29xA006 = C61682qx.A00(c29xA005, num, zA1b ? 1 : 0, jA053);
        if (c2h6A0f != null) {
            c29xA006 = C61682qx.A00(c29xA006, C0RG.A1O, zA1b ? 1 : 0, c2h6A0f.A00);
        }
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        String str3 = cyt.A01;
        C24750yX.A0C(str3);
        AbstractC165627oS.A1I(new C25080Bq9(AbstractC22359AkK.A0L(this, 6), null, EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, str3, str3, true), c41681s62, c2h4A0V3, c2h4A0V2, c29xA006);
        return C2H5.A0F(c41681s6, c2h4A0V2, c29xA0c);
    }
}
