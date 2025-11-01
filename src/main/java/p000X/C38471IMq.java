package p000X;

/* renamed from: X.IMq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38471IMq extends C1H4 {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = this.A00;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(i == 0 ? 16.0d : 6.0d);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i == this.A01 - 1 ? 16.0d : 6.0d);
        C29Y c29y = C29X.A02;
        long j = this.A03;
        C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(null, C0RG.A0C, 0, j), AbstractC22354AkF.A0o(0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits2);
        long j2 = this.A02;
        C29X c29xA0U = AbstractC36439HSu.A0U(c29xA0M, C0RG.A05, C37262Hm3.A00(c479229a, j2));
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC165607oQ.A0a(new IQJ(null, AbstractC22352AkD.A0f(j2), AbstractC22352AkD.A0f(this.A04), AbstractC22352AkD.A0f(j), null, null, null, C0RG.A00, i), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0U);
    }
}
