package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bd4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24269Bd4 extends C1H4 {
    public int A00;
    public MigColorScheme A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0)), C0RG.A00, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0T = AbstractC22360AkL.A0T(null, zA1b ? 1 : 0, AbstractC165617oR.A07(this.A00 / 2));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1c;
        MigColorScheme migColorScheme = this.A01;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        long jA0E = AbstractC165627oS.A0E();
        Integer num2 = C0RG.A0D;
        c2h4A0V2.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, enumC45771zl, C61682qx.A00(null, num2, zA1b ? 1 : 0, jA0E), EnumC45781zm.A0J, migColorScheme, num));
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132027515);
        C29T c29t = C29T.A04;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29V c29v = C29V.A09;
        c2h4A0V2.A00(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(AbstractC22362AkN.A0Q(null, 18.0d, zA1b ? 1 : 0), num2, zA1b ? 1 : 0, jA0E), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        AbstractC22358AkJ.A1C(new C25096BqP(null, C22690Apq.A00(this, 31), null, EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V2, 2132027514), null, true), c41681s62, c2h4A0V2, c2h4A0V, c29xA0T);
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA00);
    }
}
