package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24286BdL extends C1H4 {
    public FbUserSession A00;
    public C26197CYd A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), C0RG.A01, 1.0f, 1);
        long jA07 = AbstractC22357AkI.A07();
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA00, AbstractC165607oQ.A0s(C0RG.A1G, zA1b ? 1 : 0, jA07), zA1b ? 1 : 0, jA07);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132034209);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132034209);
        C29X c29xA0Q = AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        Resources resourcesA0E = AbstractC22358AkJ.A0E(AbstractC22352AkD.A0M(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA0Q, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, strA082, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c2h4A0V));
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132034211);
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132034210);
        MigColorScheme migColorScheme2 = this.A02;
        C23030Avj c23030Avj = new C23030Avj(new C22386Akm(this, 12), migColorScheme2.AwF(), 1);
        C0DK c0dk = new C0DK(resourcesA0E);
        c0dk.A03(strA083);
        SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dk, c23030Avj, "[[thread-manager-page-try-again]]", strA084);
        C29T c29t2 = C29T.A03;
        return AbstractC165607oQ.A0a(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0Q(null, num, migColorScheme2.BHB(), 2), null, enumC49722Gy, C29V.A07, null, c29t2, migColorScheme2, null, spannableStringA0D, null, AbstractC480029j.A08(c2h4A0V, 2132034210), 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA0U);
    }
}
