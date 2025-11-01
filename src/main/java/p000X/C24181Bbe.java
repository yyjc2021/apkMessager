package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bbe */
/* loaded from: classes6.dex */
public final class C24181Bbe extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC36401HRb A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C93994ad c93994adA05 = C93974ab.A05(AbstractC22352AkD.A0N(c479229a));
        c93994adA05.A2P(this.A00);
        String strA08 = AbstractC480029j.A08(c479229a, 2132023824);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1)), C0RG.A0C, 1.0f, 1);
        c93994adA05.A2Q(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        c93994adA05.A2R(this.A01);
        c93994adA05.A01.A0C = true;
        c93994adA05.A2W(true);
        c93994adA05.A2T(this.A02);
        return c93994adA05.A2N();
    }
}
