package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24232BcT extends C1H4 {
    public FbUserSession A00;
    public C26891ClF A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = C18O.A05(EnumC45451zD.A04);
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, AbstractC22359AkK.A06());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132033751);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132033749);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132033750);
        EFW efwA0p = AbstractC165627oS.A0p();
        Context contextA09 = AbstractC22353AkE.A09(c2h4A0V);
        MigColorScheme migColorScheme2 = this.A02;
        DFH dfhA01 = DFH.A01(this, 9);
        Integer num = C0RG.A00;
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(contextA09, dfhA01, migColorScheme2, num);
        C0DK c0dkA0D = AbstractC22361AkM.A0D(contextA09, strA082);
        c0dkA0D.A03(" ");
        AbstractC165617oR.A15(c0dkA0D, strA083, abstractC30254EFdA01, 33);
        SpannableString spannableStringA00 = c0dkA0D.A00();
        C29T c29t2 = C29T.A02;
        C29V c29v2 = C29V.A0B;
        long jA0G = AbstractC165627oS.A0G();
        Integer num2 = C0RG.A0A;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num2, zA1b ? 1 : 0, jA0G), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132033748);
        return AbstractC165607oQ.A0Y(new C25098BqR(AbstractC165637oT.A0O(C61692qy.A01(null, num, C28u.CENTER, 1), num2, 24.0d, zA1b ? 1 : 0), c29v2, DSI.A01(this, 66), EnumC94054aj.A02, migColorScheme, strA084, null, null, null, true), c41681s6, c2h4A0V, c29xA0L);
    }
}
