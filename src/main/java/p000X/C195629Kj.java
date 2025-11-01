package p000X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195629Kj extends C1H4 {
    public C188138tl A00;
    public MigColorScheme A01;
    public C7pW A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C7pW c7pW;
        String strA0A;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        ColorDrawable colorDrawable = new ColorDrawable(this.A01.CsG(EnumC41021qm.A0B));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, colorDrawable, 2)), C0RG.A08, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A05));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        MigColorScheme migColorScheme = this.A01;
        gradientDrawable.setColor(migColorScheme.CsG(EnumC41021qm.A06));
        gradientDrawable.setShape(1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(48.0d);
        C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(AbstractC165647oU.A0P(null, num, zA1b ? 1 : 0, jDoubleToRawLongBits), C0RG.A0Y, zA1b ? 1 : 0, jDoubleToRawLongBits), AbstractC165607oQ.A0s(C0RG.A0u, zA1b ? 1 : 0, jDoubleToRawLongBits), num, gradientDrawable, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A04;
        String str = this.A02.A00;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(AbstractC165607oQ.A0a(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c29xA0N));
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) ((InterfaceC164647mX) this.A00.A02);
        boolean z = abstractC187088rA.A0F;
        if (z) {
            c7pW = this.A02;
            strA0A = AbstractC480029j.A09(c2h4A0V, c7pW.A00, 2132033310);
        } else {
            C5W0 c5w0 = abstractC187088rA.A05;
            String str2 = c5w0.A0A;
            if (str2 == null) {
                str2 = c5w0.A07;
                C24750yX.A0C(str2);
            }
            c7pW = this.A02;
            strA0A = AbstractC480029j.A0A(c2h4A0V, new Object[]{str2, c7pW.A00}, 2132033309);
        }
        long jA0H = AbstractC165627oS.A0H();
        C29X c29xA002 = C61672qw.A00(C61682qx.A00(null, C0RG.A04, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A04)), C0RG.A01, 1.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29T c29t2 = C29T.A03;
        C29V c29v2 = C29V.A09;
        MigColorScheme migColorScheme2 = this.A01;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v2, null, c29t2, migColorScheme2, null, c7pW.A01, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29T c29t3 = C29T.A04;
        C29V c29v3 = C29V.A0B;
        Integer num2 = C0RG.A1O;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num2, zA1b ? 1 : 0, jA0H), null, enumC49722Gy, c29v3, null, c29t3, migColorScheme2, null, strA0A, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String str3 = c7pW.A02;
        if (str3 != null && !z) {
            c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num2, zA1b ? 1 : 0, jA0H), null, enumC49722Gy, c29v3, null, c29t3, migColorScheme2, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        }
        return AbstractC165617oR.A0J(C2H5.A0F(c41681s62, c2h4A0V3, c29xA002), c41681s6, c2h4A0V, c29xA00);
    }
}
