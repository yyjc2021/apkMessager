package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R$color.C01872;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bnz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24946Bnz extends C1H4 {
    public final Function0 A00;
    public final Function0 A01;
    public final int A02;
    public final Integer A03;

    public C24946Bnz(Integer num, Function0 function0, Function0 function02) {
        C24750yX.A0G(function0, 2);
        this.A02 = 2132034604;
        this.A00 = function0;
        this.A03 = num;
        this.A01 = function02;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0H, zA1b ? 1 : 0, AbstractC22358AkJ.A08());
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA0P = AbstractC165637oT.A0P(C61692qy.A01(c29xA00, num, c2gd, 1), C0RG.A00, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A08;
        C29X c29xA002 = C61682qx.A00(null, num2, zA1b ? 1 : 0, jA06);
        C29965E3g c29965E3gA00 = C29965E3g.A00(this, 41);
        Integer num3 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA002, num3, c29965E3gA00, 2);
        String strA08 = AbstractC480029j.A08(c2h4A0V, this.A02);
        long jA0A = AbstractC165637oT.A0A(16.0f);
        C24750yX.A0G(c2h4A0V, 0);
        int iA03 = c2h4A0V.BAl().A03(C01872._name_removed__res_0x7f180052);
        long jA0H = AbstractC165627oS.A0H();
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s62, strA08, zA1b ? 1 : 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(-1);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0h, zA1b ? 1 : 0, jA0A);
        c2imA0h.A2v(typeface);
        c2imA0h.A2n(iA03);
        AbstractC22363AkO.A1K(c2h4A0V, c2imA0h, jA0H);
        c2imA0h.A2b(AbstractC22358AkJ.A01(c2h4A0V, jA04));
        c2imA0h.A30(null);
        AbstractC165647oU.A18(c2imA0h, zA1b);
        AbstractC165647oU.A17(c2imA0h, AbstractC165627oS.A07(c2h4A0V, c2imA0h, jA04), true, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA01, c2imA0h);
        Integer num4 = this.A03;
        if (num4 != null && this.A01 != null) {
            C29X c29xA012 = C61692qy.A01(C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num, c2gd, 1), num, 1, jA04), num2, zA1b ? 1 : 0, jA06), num3, C29965E3g.A00(this, 42), 2);
            String strA082 = AbstractC480029j.A08(c2h4A0V, num4.intValue());
            int iA032 = c2h4A0V.BAl().A03(C01872._name_removed__res_0x7f180052);
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA082, zA1b ? 1 : 0, -1);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, jA0A);
            c2imA0Y.A2v(typeface);
            c2imA0Y.A2n(iA032);
            AbstractC22363AkO.A1K(c2h4A0V, c2imA0Y, jA0H);
            c2imA0Y.A2b(AbstractC22358AkJ.A01(c2h4A0V, jA04));
            c2imA0Y.A30(null);
            AbstractC165647oU.A18(c2imA0Y, zA1b);
            AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, zA1b);
            AbstractC165637oT.A14(null, c2h4A0V, c29xA012, c2imA0Y);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0P);
    }
}
