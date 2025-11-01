package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bad, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24118Bad extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        D9f d9fA0T = AbstractC22359AkK.A0T();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A01;
        c2h4A0V.A00(new C24935Bno(AbstractC165637oT.A0J(null, 200.0d, 0), 1.5f, d9fA0T.A03(COA.A11, migColorScheme), 0));
        C29T c29t = C29T.A0C;
        C29V c29v = C29V.A09;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132030548);
        C29X c29xA0L = AbstractC22363AkO.A0L(null, EnumC45451zD.A05, 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0L, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        C29T c29t2 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        return AbstractC165607oQ.A0a(new C2H1(Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0I(null, 60.0d, 0), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, AbstractC480029j.A08(c2h4A0V, 2132030547), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA0d);
    }
}
