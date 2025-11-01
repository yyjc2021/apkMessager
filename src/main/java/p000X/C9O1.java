package p000X;

/* renamed from: X.9O1 */
/* loaded from: classes5.dex */
public final class C9O1 extends C1H4 {
    public static final long A02;
    public static final long A03;
    public static final long A04;
    public static final long A05 = AbstractC165627oS.A0E();
    public static final long A06;
    public static final long A07;
    public final EnumC78663l7 A00;
    public final String A01;

    static {
        long jA0G = AbstractC165627oS.A0G();
        A03 = jA0G;
        A06 = jA0G;
        long jA0B = AbstractC165627oS.A0B();
        A02 = jA0B;
        A04 = AbstractC165617oR.A05();
        A07 = jA0B;
    }

    public C9O1(EnumC78663l7 enumC78663l7, String str) {
        C24750yX.A0G(str, 2);
        this.A00 = enumC78663l7;
        this.A01 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, iA1b);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(C61692qy.A01(null, num, C2J4.A00(c479229a, new C188018sx(44, c2h4A0V, this), new Object[iA1b]), 2), C0RG.A0N, 100.0f, iA1b);
        long j = A07;
        long j2 = A02;
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA002, C0RG.A07, iA1b, j), C0RG.A1G, iA1b, j2), C0RG.A02, iA1b, A04);
        long j3 = A05;
        C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(c29xA003, C0RG.A0H, iA1b, A06), AbstractC165607oQ.A0s(C0RG.A09, iA1b, j3), iA1b, A03);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        c2h4A0V2.A00((C1GB) C187658sI.A01(c479229a, this, new Object[iA1b], 6));
        c2h4A0V.A00(AbstractC165607oQ.A0c((C1GB) C187658sI.A01(c479229a, this, new Object[iA1b], 7), c41681s62, c2h4A0V2, c29xA0M));
        return C2H5.A0e(c41681s6, c2h4A0V, c29xA00);
    }
}
