package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IOM extends C1H4 {
    public C29X A00;
    public static final long A02 = Double.doubleToRawLongBits(102.0d);
    public static final long A01 = AbstractC22356AkH.A06();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long jA08;
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        long j = A01;
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, j);
        Integer num2 = C0RG.A0u;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, j);
        long jA0P = AbstractC36437HSs.A0P();
        int i = 0;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int i2 = 0;
        do {
            jA08 = AbstractC22358AkJ.A08();
            long jA0A = AbstractC22357AkI.A0A();
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(60.0d);
            C38471IMq c38471IMq = new C38471IMq();
            c38471IMq.A00 = i2;
            c38471IMq.A01 = 2;
            c38471IMq.A02 = jA08;
            c38471IMq.A03 = jA0A;
            c38471IMq.A04 = jDoubleToRawLongBits;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c38471IMq);
            i2++;
        } while (i2 < 2);
        c2h4A0V.A00(new BtZ(C2H5.A0U(c41681s62, c2h4A0V2), c29xA002, null, null, null, 1, jA04, jA0P, false, true));
        long j2 = A02;
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num, 0, j2), num2, 0, j2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        do {
            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(80.0d);
            C38470IMp c38470IMp = new C38470IMp();
            c38470IMp.A00 = i;
            c38470IMp.A01 = 4;
            c38470IMp.A02 = jA08;
            c38470IMp.A03 = jDoubleToRawLongBits2;
            c38470IMp.A04 = jDoubleToRawLongBits2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(c38470IMp);
            i++;
        } while (i < 4);
        return AbstractC165607oQ.A0a(new BtZ(C2H5.A0U(c41681s62, c2h4A0V3), c29xA003, null, null, null, 1, jA04, jA0P, false, true), c41681s6, c2h4A0V, c29x);
    }
}
