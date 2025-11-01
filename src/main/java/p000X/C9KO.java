package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9KO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KO extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C9HH A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(this.A01);
        C9HH c9hh = this.A02;
        boolean z = c9hh.A08;
        String str = z ? c9hh.A03 : c9hh.A06;
        C29V c29v = z ? C29V.A08 : C29V.A07;
        C29T c29t = z ? C29T.A04 : C29T.A05;
        C49332Fj c49332FjA0b = z ? null : AbstractC165607oQ.A0b(new C29974E3p(46, this, c479229a));
        C29Y c29y = C29X.A02;
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, c49332FjA0b, C61682qx.A00(C61682qx.A00(C61692qy.A01(null, C0RG.A00, C28u.FLEX_START, 1), C0RG.A0E, 0, AbstractC480029j.A05(c479229a, 2132344848)), C0RG.A07, 0, C18O.A05(EnumC45451zD.A07)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorSchemeA0m, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }
}
