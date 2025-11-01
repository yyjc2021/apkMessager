package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EwK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31954EwK extends C1H4 {
    public final MigColorScheme A00;
    public final String A01;

    public C31954EwK(MigColorScheme migColorScheme, String str) {
        C24750yX.A0G(migColorScheme, 2);
        this.A01 = str;
        this.A00 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A01;
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A00;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29Y c29y = C29X.A02;
        return new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A0A, 0, AbstractC22359AkK.A07()), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, true, false);
    }
}
