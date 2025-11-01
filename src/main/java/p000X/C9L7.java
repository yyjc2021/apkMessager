package p000X;

import android.graphics.Typeface;

/* renamed from: X.9L7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9L7 extends C1H4 {
    public C29X A00;
    public InterfaceC22141AgR A01;
    public InterfaceC22054Aeq A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C188018sx(2, c479229a, this));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC165637oT.A0L(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0N, 100.0f, 0)), C0RG.A00, c2jgA00.A00(), 2), AbstractC165607oQ.A0r(0, AbstractC165617oR.A03()), 0, AbstractC165627oS.A0H()).A00(this.A00);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021880);
        InterfaceC22141AgR interfaceC22141AgR = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        int iAkv = interfaceC22141AgR.Akv(C41681s6.A00(c41681s62), this.A03);
        InterfaceC22054Aeq interfaceC22054Aeq = this.A02;
        long jA05 = AbstractC480029j.A05(c2h4A0V, AbstractC49822Hj.A03(C29T.A05).textSizeResId);
        Typeface typefaceB5e = interfaceC22054Aeq.B5e();
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, 0, iAkv);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA05);
        AbstractC165647oU.A0r(typefaceB5e, c2h4A0V, c2imA0Y, jA04);
        AbstractC165627oS.A1L(c2imA0Y, null, 0);
        c2imA0Y.A2V();
        c2imA0Y.A37(false);
        c2imA0Y.A2m(0);
        c2imA0Y.A2l(1);
        c2imA0Y.A33(null);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
