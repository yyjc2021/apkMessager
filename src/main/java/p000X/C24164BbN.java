package p000X;

import android.graphics.Typeface;

/* renamed from: X.BbN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24164BbN extends C1H4 {
    public NG9 A00;
    public String A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A01;
        NG9 ng9 = this.A00;
        JV7 jv7 = ng9.A0G;
        int iA02 = C41601rw.A02.A02(jv7.A00);
        long jA0A = AbstractC165637oT.A0A(15.0f);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Typeface typefaceA01 = jv7.A01(c41681s62);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, str, zA1b ? 1 : 0, iA02);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC165637oT.A1E(c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        c2h4A0V.A00(AbstractC41926Jrr.A02(ng9, c41681s62, AbstractC165627oS.A0E(), this.A02));
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA00);
    }
}
