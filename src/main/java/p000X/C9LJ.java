package p000X;

import android.net.Uri;
import android.text.SpannableString;
import android.text.style.TypefaceSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9LJ */
/* loaded from: classes5.dex */
public final class C9LJ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C51162Od c51162Od;
        Uri uriA04;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, zA1b ? 1 : 0, Double.doubleToRawLongBits(66.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C6G4 c6g4A05 = C6G3.A05(c41681s62);
        c6g4A05.A0q(100.0f);
        c6g4A05.A01.A08 = ((AbstractC88894Cm) c6g4A05).A02.A01(0.0f);
        MigColorScheme migColorScheme = this.A01;
        c6g4A05.A2X(migColorScheme.BHB());
        c6g4A05.A2W(migColorScheme.BHB());
        c6g4A05.A2c(419430400);
        c6g4A05.A10(8.0f);
        c6g4A05.A2U(8.0f);
        c6g4A05.A2S(10.0f);
        c6g4A05.A0K();
        FbUserSession fbUserSession = this.A00;
        String str = this.A02;
        String str2 = this.A03;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, zA1b ? 1 : 0, C18O.A05(enumC45451zD)), zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A05));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0Q(null, num, iBHB, 2), num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        C53292Zf c53292Zf = AbstractC53282Ze.A06;
        C24750yX.A0D(c53292Zf);
        if (str2 == null) {
            str2 = "";
        }
        try {
            uriA04 = C0C4.A04(str2);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 != null) {
            c51162Od = new C51162Od();
            c51162Od.A01 = uriA04;
        } else {
            c51162Od = new C51162Od();
            c51162Od.A0A = true;
        }
        C51332Ox c51332OxA00 = c51162Od.A00();
        long jA07 = AbstractC165617oR.A07(enumC45451zD.A00());
        Integer num2 = C0RG.A1G;
        C29X c29xA003 = C61672qw.A00(C61682qx.A00(null, num2, zA1b ? 1 : 0, jA07), C0RG.A0C, 0.0f, 1);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        c2h4A0V4.A00(new C53312Zh(fbUserSession, c29xA003, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, c51332OxA00, null, null, null));
        c2h4A0V3.A00(C2H5.A0V(c41681s64, c2h4A0V4));
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
        TypefaceSpan typefaceSpan = new TypefaceSpan(AbstractC22351AkC.A00(14));
        c0dkA0H.A02(this.A04 ? 2132035328 : 2132025695);
        c0dkA0H.A04(str, "%1$s", new Object[]{typefaceSpan}, zA1b ? 1 : 0);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        C29X c29xA0O = AbstractC165637oT.A0O(null, num2, 16.0d, zA1b ? 1 : 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, zA1b);
        c2heA0o.A2q(spannableStringA00);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A0Z(0.0f);
        c2heA0o.A2g(3);
        c2heA0o.A2Z();
        c2heA0o.A2U();
        AbstractC93744aC.A1H(c2h4A0V5, c2heA0o);
        c6g4A05.A2d(AbstractC165607oQ.A0c(AbstractC165607oQ.A0c(C2H5.A0W(c41681s64, c2h4A0V5, c29xA0O), c41681s63, c2h4A0V3, c29xA002), c41681s62, c2h4A0V2, c29xA0K));
        c2h4A0V.A00(c6g4A05.A2N());
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA00);
    }
}
