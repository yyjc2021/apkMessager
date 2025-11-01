package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bab */
/* loaded from: classes6.dex */
public final class C24116Bab extends C1H4 {
    public C89744Gn A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A01, zA1b ? 1 : 0)), AbstractC22352AkD.A00(EnumC45451zD.A08), zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132030320);
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A08;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num = C0RG.A03;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA05);
        MigColorScheme migColorScheme = this.A01;
        C29W c29w = C29W.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132030319);
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0c(null, enumC45451zD, num, zA1b ? 1 : 0), c29w, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132030318);
        C29T c29t2 = C29T.A03;
        AbstractC165627oS.A1G(new C2H1(alignment, truncateAt, interfaceC90634Ku, this.A00, null, c29w, enumC49722Gy, C29V.A07, null, c29t2, migColorScheme, null, strA083, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c2h4A0V);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0P);
    }
}
