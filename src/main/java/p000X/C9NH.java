package p000X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NH extends C1H4 {
    public final long A00;
    public final MigColorScheme A01;
    public final String A02;
    public final FbUserSession A03;
    public final String A04;

    public C9NH(FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, String str2, long j) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, str);
        this.A03 = fbUserSession;
        this.A01 = migColorScheme;
        this.A00 = j;
        this.A04 = str;
        this.A02 = str2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A03;
        String str = this.A04;
        MigColorScheme migColorScheme = this.A01;
        C18Q.A0W(fbUserSession, str, migColorScheme);
        C195539Ka c195539Ka = new C195539Ka();
        c195539Ka.A00 = fbUserSession;
        c195539Ka.A02 = str;
        c195539Ka.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c195539Ka);
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        C29Y c29y = C29X.A02;
        long jA0E = AbstractC165627oS.A0E();
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0E);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long j = this.A00;
        boolean zA1T = C18O.A1T((j > interfaceC17960lNA0P.now() ? 1 : (j == interfaceC17960lNA0P.now() ? 0 : -1)));
        String str2 = this.A02;
        if (str2 != null) {
            C0DK c0dkA0H = AbstractC165637oT.A0H(c2h4A0V2.A00.A0C);
            c0dkA0H.A03(AbstractC480029j.A08(c2h4A0V2, 2132032798));
            SpannableString spannableStringValueOf = SpannableString.valueOf(str2);
            C24750yX.A0F(spannableStringValueOf);
            if (spannableStringValueOf.length() > 0) {
                spannableStringValueOf.setSpan(new StyleSpan(1), 0, spannableStringValueOf.length(), 33);
            }
            c0dkA0H.A07("[[subject]]", spannableStringValueOf);
            C29X c29xA0U = AbstractC165637oT.A0U(AbstractC165637oT.A0T(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), num, 0, Double.doubleToRawLongBits(-8.0d)), C0RG.A0D, 0, zA1T ? AbstractC165627oS.A0F() : jA0E), C0RG.A0j, Integer.valueOf(EnumC49692Gu.A06.asInt), 0), C0RG.A0u, true), str2, 0);
            SpannableString spannableStringA00 = c0dkA0H.A00();
            C29T c29t = C29T.A02;
            C29V c29v = C29V.A0B;
            c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0U, C29W.A02, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        if (zA1T) {
            C78543ks c78543ks = (C78543ks) C272118f.A01(32777);
            String strA0U = c78543ks.A0U(C0RG.A0P, j);
            C24750yX.A0C(strA0U);
            String strA0U2 = c78543ks.A0U(C0RG.A0Q, j);
            C24750yX.A0C(strA0U2);
            C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(AbstractC165637oT.A0U(C61682qx.A00(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), C0RG.A0D, 0, jA0E), AbstractC480029j.A09(c2h4A0V2, strA0U2, 2132032799), 0), C0RG.A0j, Integer.valueOf(EnumC49692Gu.A06.asInt), 0), C0RG.A0u, true);
            String strA09 = AbstractC480029j.A09(c2h4A0V2, strA0U, 2132032799);
            C29T c29t2 = C29T.A02;
            C29V c29v2 = C29V.A0B;
            c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0T, C29W.A02, EnumC49722Gy.A04, c29v2, null, c29t2, migColorScheme, null, strA09, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        return AbstractC165617oR.A0H(C2H5.A0F(c41681s62, c2h4A0V2, c29xA00), c41681s6, c2h4A0V);
    }
}
