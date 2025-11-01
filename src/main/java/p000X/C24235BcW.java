package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcW */
/* loaded from: classes6.dex */
public final class C24235BcW extends C1H4 {
    public MigColorScheme A00;
    public AbstractC27805D5f A01;
    public Integer A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22363AkO.A0Q(C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, AbstractC22357AkI.A0A()), C0RG.A00, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023051);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A00;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132023051);
        long jA0B = AbstractC165627oS.A0B();
        Integer num = C0RG.A0H;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA0B);
        C29W c29w = C29W.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, strA082, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, true, zA1b));
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132023049);
        C29T c29t2 = C29T.A02;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num, zA1b ? 1 : 0, jA0B), c29w, enumC49722Gy, C29V.A0B, null, c29t2, migColorScheme, null, strA083, null, AbstractC480029j.A08(c2h4A0V, 2132023049), 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, true, zA1b));
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132023050);
        String strA085 = AbstractC480029j.A08(c2h4A0V, 2132023050);
        c2h4A0V.A00(new C25096BqP(null, AbstractC165607oQ.A0b(C22383Akj.A0B(c2h4A0V, this, 4)), C61682qx.A00(null, num, zA1b ? 1 : 0, jA0B), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, strA084, strA085, true));
        return C2H5.A07(c41681s6, c2h4A0V, c29xA0Q);
    }
}
