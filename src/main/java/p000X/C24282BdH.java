package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24282BdH extends C1H4 {
    public C21n A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC30254EFd abstractC30254EFdA01;
        C0DK c0dkA0H;
        String strA08;
        String str;
        C24750yX.A0G(c479229a, 0);
        C21n c21n = this.A00;
        if (c21n != C21n.A03 && c21n != C21n.A06) {
            return AbstractC22352AkD.A0P();
        }
        C29Y c29y = C29X.A02;
        long jA05 = C18O.A05(EnumC45451zD.A06);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA05), 0, C18O.A05(enumC45451zD));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0K, num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A02;
        c2h4A0V2.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A6G, EnumC45771zl.SIZE_24, null, EnumC45781zm.A0K, migColorScheme, num));
        int iOrdinal = c21n.ordinal();
        String strA082 = AbstractC480029j.A08(c2h4A0V2, iOrdinal == 0 ? 2132033072 : 2132033075);
        C29T c29t = C29T.A0E;
        C29V c29v = C29V.A0B;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        c2h4A0V.A00(C2H5.A0U(c41681s62, c2h4A0V2));
        EFW efwA0p = AbstractC165627oS.A0p();
        Object objA05 = AbstractC272018e.A05(69401);
        Context contextA00 = C41681s6.A00(c41681s62);
        MigColorScheme migColorScheme2 = this.A02;
        Integer num2 = C0RG.A00;
        if (iOrdinal == 0) {
            abstractC30254EFdA01 = efwA0p.A01(contextA00, DFJ.A01(objA05, c2h4A0V, this, 35), migColorScheme2, num2);
            c0dkA0H = AbstractC165637oT.A0H(contextA00);
            AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132033071);
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132033073);
            str = "create-pin";
        } else {
            abstractC30254EFdA01 = efwA0p.A01(contextA00, DFJ.A01(objA05, c2h4A0V, this, 36), migColorScheme2, num2);
            c0dkA0H = AbstractC165637oT.A0H(contextA00);
            AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132033074);
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132033076);
            str = "restore-now";
        }
        c0dkA0H.A06(abstractC30254EFdA01, str, strA08, 33);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        C29T c29t2 = C29T.A04;
        return AbstractC165607oQ.A0a(new C2H1(Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0n(0, AbstractC22359AkK.A07()), 0, C18O.A05(enumC45451zD)), C29W.A02, enumC49722Gy, c29v, null, c29t2, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA00);
    }
}
