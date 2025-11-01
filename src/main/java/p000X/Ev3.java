package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class Ev3 extends C1H4 {
    public MigColorScheme A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(10.0d);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A1G, zA1b ? 1 : 0, jDoubleToRawLongBits), zA1b ? 1 : 0, jDoubleToRawLongBits), C0RG.A02, zA1b ? 1 : 0, jDoubleToRawLongBits), C0RG.A03, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A09, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        MigColorScheme migColorScheme = this.A00;
        String strA08 = AbstractC480029j.A08(c2h4A002, 2132022850);
        C29T c29t = C29T.A02;
        C29V c29v = C29V.A0B;
        AbstractC165627oS.A1I(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, c2h4A002, c2h4A00, c29xA002);
        return C2H5.A0W(c41681s6, c2h4A00, c29xA00);
    }
}
