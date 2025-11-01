package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bb0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24141Bb0 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01)), C0RG.A01, 1.0f, 1);
        long jA07 = AbstractC22357AkI.A07();
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA00, AbstractC165607oQ.A0s(C0RG.A1G, zA1b ? 1 : 0, jA07), zA1b ? 1 : 0, jA07);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132034203);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A01;
        C29W c29w = C29W.A02;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132034203);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, strA082, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        return AbstractC165607oQ.A0a(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, C29T.A02, this.A01, null, AbstractC480029j.A08(c2h4A0V, 2132034204), null, AbstractC480029j.A08(c2h4A0V, 2132034204), 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA0U);
    }
}
