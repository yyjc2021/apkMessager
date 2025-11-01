package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BhX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24546BhX extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132030410);
        C28260DSg c28260DSgA00 = C28260DSg.A00(this, 35);
        EnumC34121dP enumC34121dP = EnumC34121dP.A02;
        MigColorScheme migColorScheme = this.A01;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, enumC34121dP, c28260DSgA00, null, strA08, null, 0, true, false, false, true), c2h4A0V);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        int iA03 = AbstractC22359AkK.A0T().A03(COA.A10, migColorScheme);
        C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V2, 0);
        c49312FhA0V.A2T(ImageView.ScaleType.CENTER_INSIDE);
        c49312FhA0V.A2R(iA03);
        c49312FhA0V.A0p(344.0f);
        c49312FhA0V.A0a(242.0f);
        AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA0V);
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        Integer num = C0RG.A0D;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA0B);
        MigColorScheme migColorScheme2 = this.A01;
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132030419);
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A09;
        C29W c29w = C29W.A02;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA082, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA002 = C61682qx.A00(null, num, 0, jA06);
        MigColorScheme migColorScheme3 = this.A01;
        String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132030418);
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, c29w, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme3, null, strA083, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        C29X c29xA003 = C61682qx.A00(null, num, 0, jA06);
        String strA084 = AbstractC480029j.A08(c2h4A0V2, 2132030417);
        String strA085 = AbstractC480029j.A08(c2h4A0V2, 2132030416);
        c2h4A0V2.A00(new C25096BqP(null, C22540AnK.A00(this, 15), c29xA003, EnumC112645Ps.A03, EnumC94054aj.A02, this.A01, strA084, strA085, true));
        C29X c29xA004 = C61682qx.A00(null, num, 0, jA06);
        MigColorScheme migColorScheme4 = this.A01;
        String strA086 = AbstractC480029j.A08(c2h4A0V2, 2132030415);
        C29T c29t2 = C29T.A03;
        C29V c29v2 = C29V.A07;
        C49332Fj c49332FjA00 = C22540AnK.A00(this, 14);
        return AbstractC165617oR.A0H(AbstractC22354AkF.A0Y(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, interfaceC90634Ku, c49332FjA00, c29xA004, c29w, enumC49722Gy, c29v2, null, c29t2, migColorScheme4, null, strA086, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s6A0M, c2h4A0V2), c41681s6A0N, c2h4A0V);
    }
}
