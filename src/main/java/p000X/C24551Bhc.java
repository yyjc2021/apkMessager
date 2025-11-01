package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bhc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24551Bhc extends C1H4 {
    public FbUserSession A00;
    public C29V A01;
    public C29T A02;
    public MigColorScheme A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA0Z = AbstractC10760Rg.A0Z(" \u00b7 ", this.A04);
        C29T c29t = this.A02;
        C29V c29v = this.A01;
        MigColorScheme migColorScheme = this.A03;
        return AbstractC165607oQ.A0Y(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0Z, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA1b, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}
