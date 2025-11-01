package p000X;

import android.graphics.Typeface;

/* renamed from: X.9M2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9M2 extends C1H4 {
    public int A00;
    public long A01;
    public long A02;
    public Typeface A03;
    public C1GB A04;
    public C29X A05;
    public String A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA00 = AbstractC165637oT.A0P(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1)), C0RG.A00, zA1b ? 1 : 0).A00(this.A05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0T = AbstractC165637oT.A0T(C61672qw.A00(null, num, 1.0f, 1), C0RG.A0u, true);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A03, zA1b ? 1 : 0, this.A01);
        String str = this.A06;
        int i = this.A00;
        long j = this.A02;
        Typeface typeface = this.A03;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, str, zA1b ? 1 : 0, i);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, j);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, zA1b);
        c2imA0Y.A2l(1);
        c2imA0Y.A33(null);
        AbstractC165637oT.A1E(c2h4A0V2, c2imA0Y, jA04);
        AbstractC165637oT.A1J(c2imA0Y, true, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA002, c2imA0Y);
        c2h4A0V.A00(C2H5.A06(c41681s62, c2h4A0V2, c29xA0T));
        return AbstractC165607oQ.A0c(this.A04, c41681s6, c2h4A0V, c29xA00);
    }
}
