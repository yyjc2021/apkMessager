package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bj4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24641Bj4 extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public C29V A02;
    public C29T A03;
    public MigColorScheme A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA0Z = AbstractC10760Rg.A0Z(" \u00b7 ", this.A05);
        C29X c29x = this.A01;
        C2GO c2goA00 = C2GL.A00(c479229a.A06);
        C29T c29t = this.A03;
        C29V c29v = this.A02;
        MigColorScheme migColorScheme = this.A04;
        return AbstractC22358AkJ.A0U(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0Z, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false), c29x, c2goA00);
    }
}
