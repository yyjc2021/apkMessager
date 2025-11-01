package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class ILH extends C1H4 {
    public int A00;
    public NG9 A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(null, C0RG.A02, 1, AbstractC165627oS.A0B()), new C43985Koc(this, 33));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        NG9 ng9 = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        JV7 jv7 = ng9.A0G;
        long jA06 = AbstractC165617oR.A06();
        EnumC41571rt enumC41571rt = EnumC41571rt.A1H;
        Context context = jv7.A00;
        C41611rx c41611rx = C41601rw.A02;
        c2h4A0V.A00(AbstractC41926Jrr.A03(ng9, c41681s62, Integer.valueOf(c41611rx.A03(context, enumC41571rt)), null, 0.0f, C01892.fb_ic_plus_filled_24, jA06, jA06));
        String strA08 = AbstractC480029j.A08(c2h4A0V, this.A00);
        long jA0A = AbstractC165637oT.A0A(15.0f);
        int iA03 = c41611rx.A03(jv7.A00, enumC41571rt);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, zA1b ? 1 : 0, iA03);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 1, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0P);
    }
}
