package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31924Evq extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public InterfaceC36305HNg A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = C18O.A05(EnumC45451zD.A06);
        long jA052 = C18O.A05(EnumC45451zD.A05);
        Integer num = C0RG.A06;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, jA052);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        MigColorScheme migColorScheme = this.A03;
        int i = this.A00;
        C29T c29t = C29T.A04;
        C29V c29v = C29V.A0B;
        String strA0C = c41681s62.A0E.A0C(i);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A00.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA0C, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        if (!this.A04) {
            EFW efwA0p = AbstractC165627oS.A0p();
            Context contextA00 = C41681s6.A00(c41681s62);
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, new ViewOnClickListenerC34508Gag(c41681s62, this, 51), this.A03, efwA0p);
            C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
            c0dkA0H.A05(abstractC30254EFdA0h, 33);
            c0dkA0H.A02(2132032707);
            c0dkA0H.A01();
            SpannableString spannableStringA00 = c0dkA0H.A00();
            c2h4A00.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0c(null, EnumC45451zD.A07, num, zA1b ? 1 : 0), null, enumC49722Gy, C29V.A09, null, c29t, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        }
        return C2H5.A0Z(c41681s6, c2h4A00, c29xA0L);
    }
}
