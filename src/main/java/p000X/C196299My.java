package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.9My, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196299My extends C1H4 {
    public static final C53F A05;
    public static final C53F A06;
    public FbUserSession A00;
    public C21237ADs A01;
    public MigColorScheme A02;
    public static final CallerContext A04 = CallerContext.A0B("FallbackXMAPreviewComponentSpec");
    public static final int A03 = EnumC45451zD.A04.A00();

    static {
        C53F c53f = C53F.A0P;
        C53G c53gA00 = C53T.A00(c53f);
        ((HTF) c53gA00).A05 = C53U.A01(45.0f, 0.0f, 0.0f, 45.0f);
        c53gA00.A02(C01892.external_share_image_placeholder);
        A05 = new C53F(c53gA00);
        C53G c53gA002 = C53T.A00(c53f);
        ((HTF) c53gA002).A05 = C53U.A01(45.0f, 45.0f, 45.0f, 45.0f);
        c53gA002.A02(C01892.external_share_image_placeholder);
        A06 = new C53F(c53gA002);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        String str3;
        EnumC49622Gn enumC49622Gn;
        C2H1 c2h1;
        C2H1 c2h12;
        C24750yX.A0G(c479229a, 0);
        C21237ADs c21237ADs = this.A01;
        String str4 = c21237ADs.A04;
        boolean z = (str4 == null || str4.length() == 0) && ((str = c21237ADs.A03) == null || str.length() == 0) && (((str2 = c21237ADs.A02) == null || str2.length() == 0) && ((str3 = c21237ADs.A01) == null || str3.length() == 0));
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(1.0d);
        C26T c26tA0C = null;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1)), C0RG.A0C, 1.0f, 1);
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 1, jDoubleToRawLongBits);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(A03);
        C29X c29xA003 = C61682qx.A00(c29xA002, C0RG.A0G, 0, jDoubleToRawLongBits2);
        if (z) {
            enumC49622Gn = EnumC49622Gn.CENTER;
        } else {
            c29xA003 = AbstractC165637oT.A0T(c29xA003, num, AbstractC203189kL.A00(AbstractC480329m.A00(c479229a), this.A02));
            enumC49622Gn = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A0p(80.0f);
        c53eA06.A2P(c21237ADs.A00);
        c53eA06.A2R(z ? A06 : A05);
        c53eA06.A2T(A04);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        if (!z) {
            MigColorScheme migColorScheme = this.A02;
            C2H1 c2h13 = null;
            C29X c29xA004 = C61682qx.A00(null, C0RG.A06, 0, jDoubleToRawLongBits2);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            String str5 = c21237ADs.A04;
            if (str5 == null) {
                c2h1 = null;
            } else {
                c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A09, null, C29T.A0E, migColorScheme, null, str5, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
            }
            c2h4A0V2.A00(c2h1);
            String str6 = c21237ADs.A03;
            if (str6 == null) {
                c2h12 = null;
            } else {
                c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A04, migColorScheme, null, str6, null, null, 1.0f, Float.MAX_VALUE, 3, false, false, true, false, false, false, false);
            }
            c2h4A0V2.A00(c2h12);
            String str7 = c21237ADs.A02;
            if (str7 != null) {
                c2h13 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A04, migColorScheme, null, str7, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false);
            }
            c2h4A0V2.A00(c2h13);
            c26tA0C = C2H5.A0C(c41681s62, c2h4A0V2, c29xA004);
        }
        c2h4A0V.A00(c26tA0C);
        return C2H5.A0o(c41681s6, c2h4A0V, c29xA003, enumC49622Gn);
    }
}
