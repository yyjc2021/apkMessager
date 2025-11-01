package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9K4 */
/* loaded from: classes5.dex */
public final class C9K4 extends C1H4 {
    public FbUserSession A00;
    public C184738mV A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C5EU c5eu = (C5EU) AbstractC272018e.A05(67704);
        String strA0q = this.A01.A0q();
        if (strA0q == null) {
            throw AnonymousClass001.A0O();
        }
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66203);
        CharSequence transformation = c5eu.getTransformation(strA0q, null);
        C29T c29t = C29T.A0A;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        C29V c29v = C29V.A07;
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, AbstractC165617oR.A08(c41681s6, C01882._name_removed__res_0x7f19005b)), C0RG.A0Y, 0, AbstractC165617oR.A08(c41681s6, 2132344848)), C0RG.A1G, new ED7(46, c479229a, this));
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0T, null, enumC49722Gy, c29v, null, c29t, migColorSchemeA0Z, null, transformation, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
    }
}
