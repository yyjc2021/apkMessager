package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195519Jy extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, jA0E), C0RG.A1O, zA1b ? 1 : 0, Double.doubleToRawLongBits(44.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132035096);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        C29W c29w = C29W.A02;
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, true, zA1b));
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
