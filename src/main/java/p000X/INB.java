package p000X;

/* loaded from: classes8.dex */
public final class INB extends C1H4 {
    public long A00;
    public long A01;
    public C29X A02;
    public EnumC40033Iyx A03;
    public EnumC40033Iyx A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C43752Kka.A00(c479229a, this, 43), new Object[]{this.A03, AbstractC22352AkD.A0f(this.A00), AbstractC22352AkD.A0f(this.A01)});
        Object objA002 = C2J4.A00(c479229a, C43752Kka.A00(c479229a, this, 44), new Object[]{this.A04});
        C29X c29x = this.A02;
        C80U c80u = new C80U(C0RG.A1O, AbstractC165627oS.A0B());
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c80u);
        Integer num = C0RG.A00;
        C29X c29xA00 = C80U.A00(C61692qy.A01(c29xA0d, num, objA00, 2), C0RG.A1G, AbstractC165617oR.A06());
        boolean z = this.A05;
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3l, null);
        if (!z) {
            c29xA00 = AbstractC22362AkN.A0f(c29xA00, C0RG.A15, iA03);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        AbstractC22355AkG.A1K(c2h4A0V.A00, c2h4A0V, AbstractC165637oT.A0N(C61672qw.A00(null, C0RG.A01, 50.0f, 0), AbstractC165607oQ.A0q(num, 25.0f, 0), num, objA002, 2));
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
