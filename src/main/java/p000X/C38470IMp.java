package p000X;

/* renamed from: X.IMp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38470IMp extends C1H4 {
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
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i == this.A01 + (-1) ? 16.0d : 6.0d);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A09, 0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new IQJ(null, AbstractC22352AkD.A0f(this.A02), AbstractC22352AkD.A0f(this.A04), AbstractC22352AkD.A0f(this.A03), null, null, null, C0RG.A00, i));
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0M, enumC49622Gn);
    }
}
