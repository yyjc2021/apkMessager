package p000X;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9Kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195599Kg extends C1H4 {
    public int A00;
    public C1GB A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZO.A00);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            return this.A01;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A01);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(52.0d);
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, jDoubleToRawLongBits), C0RG.A0A, 0, AbstractC165627oS.A0H()), C0RG.A01, true, 2), C0RG.A1G, C187128rE.A00(this, c2jgA00, 18), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        int i = this.A00;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132019019);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA08, 0, i);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        return AbstractC165617oR.A0H(C2H5.A0d(c41681s62, c2h4A0V2, c29xA01), c41681s6, c2h4A0V);
    }
}
