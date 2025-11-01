package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BfW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24421BfW extends C1H4 {
    public FbUserSession A00;
    public C29T A01;
    public MigColorScheme A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A03;
        C29T c29t = this.A01;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A02;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, C18O.A05(enumC45451zD)), C0RG.A1G, 0, C18O.A05(enumC45451zD));
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false);
    }
}
