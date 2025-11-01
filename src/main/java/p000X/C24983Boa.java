package p000X;

import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Boa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24983Boa extends C1H4 {
    public GradientDrawable A00;
    public C29X A01;
    public MigColorScheme A02;
    public Function0 A03;
    public boolean A04;

    private final C26T A05(InterfaceC881248q interfaceC881248q, C29V c29v, C29T c29t, String str) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        MigColorScheme migColorScheme = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        C29Y c29y = C29X.A02;
        return AbstractC22354AkF.A0Y(new C2H1(alignment, truncateAt, AbstractC43861wL.A03, null, C61672qw.A00(null, C0RG.A00, 100.0f, 0), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6AgU, c2h4A0V);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29x = this.A01;
        C28u c28u = C28u.CENTER;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, c28u, 1);
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29x, c61692qyA0t);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0L(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), 8.0d, 0), C0RG.A0N, true, 2);
        int iA05 = AbstractC165637oT.A05(c2h4A0V2, 16.0d);
        AbstractC22358AkJ.A1B(C2H5.A0Q(c2h4A0V2.A00, C61692qy.A01(C61692qy.A01(c29xA01, C0RG.A05, new C37262Hm3(iA05, iA05, iA05, iA05), 2), num, this.A00, 2)), c41681s62, c2h4A0V2, c2h4A0V, c29xA0d2);
        long jA07 = AbstractC165617oR.A07(C18O.A08(AbstractC480329m.A00(c2h4A0V)).heightPixels / 4);
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(C61682qx.A00(null, num3, 0, jA07), num3, 0.0f, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num4 = C0RG.A0A;
        C29X c29xA003 = C61682qx.A00(c29xA002, num4, 0, jA05);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V3.A00(A05(c2h4A0V3, C29V.A09, C29T.A07, this.A04 ? AbstractC480029j.A08(c2h4A0V3, 2132034754) : AbstractC480029j.A08(c2h4A0V3, 2132034753)));
        c2h4A0V3.A00(A05(c2h4A0V3, C29V.A0B, C29T.A02, AbstractC480029j.A08(c2h4A0V3, 2132034752)));
        C29X c29xA0N = AbstractC165637oT.A0N(AbstractC22362AkN.A0c(null, EnumC45451zD.A04, num4, 0), AbstractC165607oQ.A0s(C0RG.A0D, 0, C18O.A05(enumC45451zD)), num, c28u, 1);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132034751);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c2h4A0V4.A00);
        c22765ArHA05.A2T(strA08);
        c22765ArHA05.A2L(strA08);
        AbstractC165617oR.A1L(c22765ArHA05, C29967E3i.A00(this, 38));
        c22765ArHA05.A0Z(0.0f);
        c22765ArHA05.A2R(this.A02);
        AbstractC22359AkK.A1K(c22765ArHA05.A2N(), c41681s63, c2h4A0V4, c2h4A0V3, c29xA0N);
        return AbstractC165607oQ.A0Y(C2H5.A0C(c41681s62, c2h4A0V3, c29xA003), c41681s6, c2h4A0V, c29xA00);
    }
}
