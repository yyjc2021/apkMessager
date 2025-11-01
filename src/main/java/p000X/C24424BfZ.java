package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BfZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24424BfZ extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        AnonymousClass271 anonymousClass271A0T = C2H5.A0T(c41681s6A0N, AbstractC165627oS.A0V(c41681s6A0N));
        String strA0t = AbstractC22355AkG.A0t(c479229a, this.A00, 2132021074);
        C29T c29t = C29T.A0C;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, 0);
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        C2H1 c2h1 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0P, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA0t, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
        String strA08 = AbstractC480029j.A08(c479229a, 2132018532);
        C29T c29t2 = C29T.A03;
        C29V c29v2 = C29V.A07;
        MigColorScheme migColorScheme2 = this.A02;
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
        C29W c29w = C29W.A07;
        C2H1 c2h12 = new C2H1(alignment2, truncateAt2, interfaceC90634Ku, C22540AnK.A00(this, 40), C61682qx.A00(null, C0RG.A05, 0, AbstractC165627oS.A0B()), c29w, enumC49722Gy, c29v2, null, c29t2, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, true, false, false, false);
        C24279BdE c24279BdE = new C24279BdE();
        c24279BdE.A01 = anonymousClass271A0T;
        c24279BdE.A02 = c2h1;
        c24279BdE.A00 = c2h12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24279BdE;
    }
}
