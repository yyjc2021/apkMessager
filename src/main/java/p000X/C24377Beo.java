package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Beo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24377Beo extends C1H4 {
    public FbUserSession A00;
    public C27572Cxq A01;
    public MigColorScheme A02;
    public EFW A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0T = AbstractC22360AkL.A0T(c29xA0d, zA1b ? 1 : 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, zA1b ? 1 : 0);
        c49312FhA05.A2R(C01892.live_location_epd_nux_illustration);
        c49312FhA05.A0a(132.0f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132024766);
        long jA08 = AbstractC22358AkJ.A08();
        Integer num = C0RG.A1O;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA08);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132024764);
        String strA09 = AbstractC480029j.A09(c2h4A0V, strA082, 2132024761);
        EFW efw = this.A03;
        Context contextA00 = C41681s6.A00(c41681s62);
        SpannableString spannableStringA09 = AbstractC22364AkP.A09(AbstractC22361AkM.A0D(contextA00, strA09), AbstractC22352AkD.A0h(contextA00, DFI.A01(c2h4A0V, this, 36), this.A02, efw), strA082);
        C29T c29t2 = C29T.A09;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num, zA1b ? 1 : 0, jA06), null, enumC49722Gy, C29V.A0B, null, c29t2, migColorScheme, null, spannableStringA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        return AbstractC165607oQ.A0Z(new C25080Bq9(AbstractC165607oQ.A0b(C22383Akj.A0B(c2h4A0V, this, 32)), AbstractC22362AkN.A0N(AbstractC22362AkN.A0K(null, 32.0d, zA1b ? 1 : 0), 8.0d, zA1b ? 1 : 0), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132024763), null, true), c41681s6, c2h4A0V, c29xA0T);
    }
}
