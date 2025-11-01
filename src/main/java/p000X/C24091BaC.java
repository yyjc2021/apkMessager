package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BaC */
/* loaded from: classes6.dex */
public final class C24091BaC extends C1H4 {
    public InterfaceC22548AnS A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA02 = C8t6.A02(C0RG.A00);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19000a);
        C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, zA1b ? 1 : 0, jA02), AbstractC22353AkE.A0l(zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, C8t6.A02(C0RG.A01));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132033660);
        long jA052 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19002c);
        int iCsH = this.A00.CsH(C0RG.A0e);
        C29W c29w = C29W.A08;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V.A00, strA08, zA1b ? 1 : 0, iCsH);
        c2imA0Y.A2s(AbstractC165617oR.A02(c2h4A0V, jA052));
        c2imA0Y.A2u(1);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, zA1b);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0K);
    }
}
