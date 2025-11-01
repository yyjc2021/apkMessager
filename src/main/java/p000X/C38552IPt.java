package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.IPt */
/* loaded from: classes8.dex */
public final class C38552IPt extends C1H4 {
    public static final long A06 = Double.doubleToRawLongBits(76.0d);
    public int A00;
    public int A01;
    public C40341JAk A02;
    public Function1 A03;
    public Function1 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C40341JAk c40341JAk = this.A02;
        String str = c40341JAk.A01;
        if (str == null) {
            return AbstractC22352AkD.A0P();
        }
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str, null);
        int i = this.A00;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(i == 0 ? 16.0d : 6.0d);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i == this.A01 + (-1) ? 16.0d : 6.0d);
        C29Y c29y = C29X.A02;
        C29X c29xA0i = AbstractC36438HSt.A0i(C61672qw.A00(null, C0RG.A0Y, 1.0f, 1), 0, A06);
        long jA0C = AbstractC36439HSu.A0C(c479229a, new C43761Kkj(c479229a, 2), new Object[0]);
        long jA0C2 = AbstractC36439HSu.A0C(c479229a, new C43761Kkj(c479229a, 3), new Object[0]);
        Object objA00 = C2J4.A00(c479229a, new C29105DnE(c479229a, jA0C2, 14), new Object[0]);
        C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC22360AkL.A0W(AbstractC165637oT.A0M(null, AbstractC22354AkF.A0o(0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits2), C43990Kol.A01(this, 43), 2), C43990Kol.A01(this, 44));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A05 ? new IPD(C61692qy.A01(AbstractC22362AkN.A0P(c29xA0i, 2.0d, 0), C0RG.A01, objA00, 1), null, new C29110DnJ(14, jA0C, c2h4A0V, interfaceC162197iLA02), jA0C2) : AbstractC40497JGq.A00(interfaceC162197iLA02, c29xA0i, jA0C2));
        String str2 = c40341JAk.A00;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0f;
        return AbstractC165607oQ.A0a(new IQY(null, AbstractC22362AkN.A0K(null, 8.0d, 0), EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, enumC40028Iys, C39687ItF.A00, str2, null, null, null, 1, 0, false), c41681s6, c2h4A0V, c29xA0V);
    }
}
