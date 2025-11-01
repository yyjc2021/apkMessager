package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24110BaV extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0E = AbstractC165627oS.A0E();
        long jA05 = C18O.A05(EnumC45451zD.A08);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, jA0E);
        Integer num = C0RG.A07;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, zA1b ? 1 : 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132024513);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A01;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132024512);
        return AbstractC165607oQ.A0a(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0O(null, num, 8.0d, zA1b ? 1 : 0), null, enumC49722Gy, c29v, null, C29T.A04, this.A01, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA002);
    }
}
