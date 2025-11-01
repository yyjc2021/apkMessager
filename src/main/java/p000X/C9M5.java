package p000X;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9M5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9M5 extends C1H4 {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public CharSequence A04;
    public Integer A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA01;
        C24750yX.A0G(c479229a, 0);
        Function1 function1 = this.A06;
        if (function1 != null) {
            C29Y c29y = C29X.A02;
            C29X c29xA0T = AbstractC165637oT.A0T(null, C0RG.A1G, function1);
            CharSequence charSequence = this.A04;
            if (charSequence != null) {
                c29xA0T = AbstractC165637oT.A0U(c29xA0T, charSequence, 0);
            }
            c29xA01 = C61692qy.A01(C61692qy.A01(c29xA0T, C0RG.A01, "android.widget.Button", 0), C0RG.A15, C187128rE.A00(this, c479229a, 25), 0);
        } else {
            c29xA01 = null;
        }
        CharSequence charSequence2 = this.A04;
        int i = this.A01;
        long j = this.A03;
        C29Y c29y2 = C29X.A02;
        C29X c29xA00 = C61692qy.A01(AbstractC165637oT.A0K(C61682qx.A00(C61682qx.A00(null, C0RG.A0u, 0, Double.doubleToRawLongBits(36.0d)), C0RG.A06, 0, AbstractC165627oS.A0G()), AbstractC165607oQ.A0s(C0RG.A1O, 0, AbstractC165627oS.A0B()), 0, this.A02), C0RG.A00, AbstractC165607oQ.A0f(this.A00), 2).A00(c29xA01);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c479229a.A06, charSequence2, 0, i);
        AbstractC165637oT.A1D(c479229a, c2imA0Y, 2, j);
        AbstractC165647oU.A0r(typeface, c479229a, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1E(c479229a, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, false);
        return AbstractC165627oS.A0Z(c29xA00, c2imA0Y);
    }
}
