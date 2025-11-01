package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.IQv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38579IQv extends C1H4 {
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A0A;
    public final int A00;
    public final long A01;
    public final JAI A02;
    public final Function1 A03;
    public final boolean A04;
    public static final long A09 = AbstractC165617oR.A06();
    public static final long A08 = Double.doubleToRawLongBits(96.0d);

    static {
        long jA0F = AbstractC165627oS.A0F();
        A05 = jA0F;
        A06 = AbstractC165617oR.A03();
        A0A = jA0F;
        A07 = AbstractC165627oS.A0G();
    }

    public C38579IQv(JAI jai, Function1 function1, long j, boolean z) {
        C24750yX.A0G(function1, 3);
        this.A02 = jai;
        this.A04 = z;
        this.A03 = function1;
        this.A00 = 2;
        this.A01 = j;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA03 = AbstractC42038JuL.A03(c479229a, this.A04 ? EnumC40033Iyx.A2j : EnumC40033Iyx.A2i, null);
        long j = A07;
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A2i(true);
        AbstractC22361AkM.A1L(c479229a, c6g4A05, iA03, j);
        AbstractC165647oU.A15(c479229a, c6g4A05, jA0H, false);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A08, 0, A09), C0RG.A0u, 0, this.A01);
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C28u c28u2 = C28u.FLEX_START;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        JAI jai = this.A02;
        String str = jai.A01;
        if (str != null) {
            c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0b(null, EnumC49692Gu.A04, C0RG.A0j, 0), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A0a, C39688ItG.A00(A05), str, null, null, null, 0, 0, false));
        }
        String str2 = jai.A03;
        c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0b(C61682qx.A00(null, C0RG.A0A, 0, A0A), EnumC49692Gu.A06, C0RG.A0j, 0), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A02, C39688ItG.A00(A06), str2, null, null, null, this.A00, 0, false));
        c6g4A05.A2d(C2H5.A0K(c41681s6, c2h4A0V, c29xA00, c28u, c28u2, enumC49622Gn));
        return AbstractC36435HSq.A16(c6g4A05.A2N(), c29y, new KKZ(C0RG.A01, C0RG.A00, C0RG.A0C), C43744KkS.A00(this, 38), null);
    }
}
