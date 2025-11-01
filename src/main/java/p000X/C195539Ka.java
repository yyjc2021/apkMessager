package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195539Ka extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A02;
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, C28u.CENTER, 1)), C0RG.A0A, 0, Double.doubleToRawLongBits(-8.0d)), C0RG.A0j, Integer.valueOf(EnumC49692Gu.A06.asInt), 0), C0RG.A0u, true);
        if (str != null) {
            c29xA0T = AbstractC165637oT.A0U(c29xA0T, str, 0);
        }
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0T, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
    }
}
