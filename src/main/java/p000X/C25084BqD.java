package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BqD */
/* loaded from: classes6.dex */
public final class C25084BqD extends C1H4 {
    public final View.OnClickListener A00;
    public final FbUserSession A01;
    public final C29X A02;
    public final MigColorScheme A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public C25084BqD(View.OnClickListener onClickListener, FbUserSession fbUserSession, C29X c29x, MigColorScheme migColorScheme, Integer num, String str, String str2, String str3, boolean z) {
        C18P.A1J(fbUserSession, migColorScheme);
        this.A01 = fbUserSession;
        this.A00 = onClickListener;
        this.A03 = migColorScheme;
        this.A07 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A04 = num;
        this.A08 = z;
        this.A02 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C49302Fg c49302FgA2N;
        C29T c29t;
        C29V c29v;
        C1GB c1gbA2N;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 100.0f, zA1b ? 1 : 0));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, zA1b ? 1 : 0).A00(this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA01 = C61692qy.A01(null, num, C28u.CENTER, 1);
        boolean z = this.A08;
        C29X c29xA002 = C61682qx.A00(c29xA01, num, zA1b ? 1 : 0, z ? Double.doubleToRawLongBits(370.0d) : Double.doubleToRawLongBits(300.0d));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Integer num2 = this.A04;
        if (num2 != null) {
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V2, zA1b ? 1 : 0);
            c49312FhA0V.A2R(num2.intValue());
            c49312FhA0V.A0p(108.0f);
            c49312FhA0V.A0a(80.0f);
            AbstractC93744aC.A1E(c49312FhA0V, EnumC45451zD.A04);
            AbstractC165617oR.A1G(c49312FhA0V, z ? EnumC45451zD.A09 : EnumC45451zD.A05);
            c49312FhA0V.A2T(ImageView.ScaleType.CENTER_INSIDE);
            c49302FgA2N = c49312FhA0V.A2N();
        } else {
            c49302FgA2N = null;
        }
        c2h4A0V2.A00(c49302FgA2N);
        String str = this.A07;
        if (z) {
            c29t = C29T.A07;
            c29v = C29V.A09;
        } else {
            c29t = C29T.A08;
            c29v = C29V.A0B;
        }
        MigColorScheme migColorScheme = this.A03;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jA06 = AbstractC22359AkK.A06();
        Integer num3 = C0RG.A0D;
        C29X c29xA003 = C61682qx.A00(null, num3, zA1b ? 1 : 0, jA06);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String str2 = this.A05;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(AbstractC165637oT.A0M(null, AbstractC22354AkF.A0o(zA1b ? 1 : 0, AbstractC22352AkD.A04(z ? 52.0f : 0.0f)), zA1b ? 1 : 0, AbstractC22352AkD.A04(z ? 52.0f : 0.0f)), num3, zA1b ? 1 : 0, AbstractC22359AkK.A08(EnumC45451zD.A06)), null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c2h4A0V2);
        if (z) {
            C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6A0M);
            c22824AsIA05.A2T(this.A06);
            c22824AsIA05.A2R(migColorScheme);
            c22824AsIA05.A01.A03 = this.A00;
            c1gbA2N = c22824AsIA05.A2N();
        } else {
            C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6A0M);
            c24067BZoA05.A2T(this.A06);
            c24067BZoA05.A2R(migColorScheme);
            c24067BZoA05.A2Q(this.A00);
            c24067BZoA05.A0Y(0.0f);
            c1gbA2N = c24067BZoA05.A2N();
            C24750yX.A0C(c1gbA2N);
        }
        AbstractC22359AkK.A1K(c1gbA2N, c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0C(c41681s6, c2h4A0V, c29xA00);
    }
}
