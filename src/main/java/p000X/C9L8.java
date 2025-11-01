package p000X;

import android.graphics.Typeface;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9L8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9L8 extends C1H4 {
    public InterfaceC22207Ahi A00;
    public String A01;
    public Function1 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c479929i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A01;
        InterfaceC22207Ahi interfaceC22207Ahi = this.A00;
        int iAle = interfaceC22207Ahi.Ale(AbstractC480329m.A00(c2h4A0V));
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(null, num, true, zA1b ? 1 : 0), C0RG.A0u, true, 2);
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, str, zA1b ? 1 : 0, iAle);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA01, c2imA0Y);
        if (this.A03) {
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021294);
            C29X c29xA012 = C61692qy.A01(C61692qy.A01(null, num, C28u.FLEX_END, 1), C0RG.A1G, this.A02, 2);
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s62, strA08, zA1b ? 1 : 0, interfaceC22207Ahi.AiL(AbstractC480329m.A00(c2h4A0V)));
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y2, 1, jA0A);
            AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y2, jA04);
            c2imA0Y2.A30(null);
            AbstractC165647oU.A18(c2imA0Y2, zA1b);
            AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V, c2imA0Y2, jA04), true, zA1b);
            c479929i = AbstractC165627oS.A0Z(c29xA012, c2imA0Y2);
        } else {
            c479929i = new C479929i();
        }
        c2h4A0V.A00(c479929i);
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA0d);
    }
}
