package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Ioa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39410Ioa extends J6K {
    public final float A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final Integer A05;

    public C39410Ioa(InterfaceC44222Kt4 interfaceC44222Kt4, JR2 jr2, Integer num, Integer num2, float f, int i, int i2, long j, long j2, long j3) {
        long jDoubleToRawLongBits;
        long jDoubleToRawLongBits2;
        C18O.A1N(num, 3, num2);
        if (i > 3) {
            jDoubleToRawLongBits = AbstractC165627oS.A0D();
            jDoubleToRawLongBits2 = jDoubleToRawLongBits;
        } else {
            jDoubleToRawLongBits = Double.doubleToRawLongBits(50.0d);
            jDoubleToRawLongBits2 = Double.doubleToRawLongBits(64.0d);
        }
        long jA07 = AbstractC22357AkI.A07();
        long jA04 = AbstractC165617oR.A04();
        super.A02 = jDoubleToRawLongBits;
        super.A00 = jDoubleToRawLongBits2;
        super.A01 = jA07;
        this.A06 = jr2;
        this.A07 = num;
        super.A05 = interfaceC44222Kt4;
        super.A03 = jA04;
        super.A04 = AbstractC22352AkD.A04(AbstractC41928Jrt.A00(interfaceC44222Kt4, C0RG.A0P));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = num2;
        this.A00 = f;
        this.A03 = j;
        this.A04 = j2;
        this.A02 = j3;
        this.A01 = i2;
    }
}
