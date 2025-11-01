package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Boc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24985Boc extends C1H4 {
    public final C29X A00;
    public final C29V A01;
    public final C29T A02;
    public final MigColorScheme A03;
    public final String A04;

    public C24985Boc(C29X c29x, C29V c29v, C29T c29t, MigColorScheme migColorScheme, String str) {
        C18P.A1I(migColorScheme, str);
        this.A03 = migColorScheme;
        this.A04 = str;
        this.A02 = c29t;
        this.A01 = c29v;
        this.A00 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A04;
        C29X c29x = this.A00;
        C29T c29t = this.A02;
        return new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x, null, EnumC49722Gy.A04, this.A01, null, c29t, this.A03, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }
}
