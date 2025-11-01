package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24106BaR extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str = (String) C2J4.A00(c479229a, new C29102DnB(c479229a, 6), AbstractC22352AkD.A1b(c479229a));
        String str2 = (String) C2J4.A00(c479229a, new C29102DnB(c479229a, 5), new Object[0]);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC165627oS.A0D());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        C29W c29w = C29W.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, str, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        C29T c29t2 = C29T.A04;
        return AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0K(null, 8.0d, 0), c29w, enumC49722Gy, C29V.A0B, null, c29t2, migColorScheme, null, str2, null, str2, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA00);
    }
}
