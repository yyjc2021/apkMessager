package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IP1 extends C1H4 {
    public String A00;
    public Set A01;
    public Function1 A02;
    public static final long A03 = AbstractC165627oS.A0F();
    public static final long A05 = AbstractC165637oT.A0A(16.0f);
    public static final long A04 = AbstractC165627oS.A0B();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C55321RfK(this, 8));
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        EnumC41571rt enumC41571rt = zA1Y ? EnumC41571rt.A1H : EnumC41571rt.A1m;
        C41611rx c41611rx = C41601rw.A02;
        AbstractC36436HSr.A0x(contextA00, gradientDrawableA0c, enumC41571rt, c41611rx);
        gradientDrawableA0c.setCornerRadius(16.0f);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A0I, 0, A03), C0RG.A08, 0, A04), C0RG.A00, gradientDrawableA0c, 2);
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(AbstractC22360AkL.A0W(AbstractC165637oT.A0R(c29xA01, num, 2, true), new C43993Koo(2, this, c2jgA00), 2), num, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A00;
        int iA03 = c41611rx.A03(AbstractC480329m.A00(c2h4A0V), AbstractC165627oS.A1Y(c2jgA00) ? EnumC41571rt.A07 : EnumC41571rt.A1X);
        Typeface typefaceA01 = C43911wQ.A01(AbstractC480329m.A00(c2h4A0V), C0RG.A0C);
        long j = A05;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, str, 0, iA03);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, j);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
