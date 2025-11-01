package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bas, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24133Bas extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0I(C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, AbstractC22357AkI.A0A()), AbstractC22353AkE.A01(), zA1b ? 1 : 0), C0RG.A02, 1, AbstractC22359AkK.A08(EnumC45451zD.A04));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(360.0d);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA00, num, zA1b ? 1 : 0, jDoubleToRawLongBits), num, C28u.CENTER, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132030413);
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C2GD c2gd = C2GD.STATIC;
        Integer num2 = C0RG.A0Y;
        C29X c29xA012 = C61692qy.A01(null, num2, c2gd, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA012, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132030414);
        return AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0N(null, AbstractC22353AkE.A0m(zA1b ? 1 : 0, AbstractC22359AkK.A08(EnumC45451zD.A07)), num2, c2gd, 1), null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA01);
    }
}
