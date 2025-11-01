package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.INe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38485INe extends C1H4 {
    public int A00;
    public C29X A01;
    public EnumC40032Iyw A02;
    public EnumC40033Iyx A03;
    public EnumC40033Iyx A04;
    public String A05;
    public Function0 A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A01;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A00 == 0 ? 16.0d : 6.0d);
        long jA03 = AbstractC165617oR.A03();
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A09, 0, jDoubleToRawLongBits);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0M = AbstractC165637oT.A0M(c29x, c61682qxA0s, 0, jA03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC40032Iyw enumC40032Iyw = this.A02;
        String str = this.A05;
        c2h4A0V.A00(new IQN(C61672qw.A00(AbstractC36438HSt.A0i(null, 0, C38552IPt.A06), C0RG.A0Y, 1.0f, 1), enumC40032Iyw, null, AbstractC42038JuL.A0B(c2h4A0V, this.A04, null), AbstractC42038JuL.A0B(c2h4A0V, this.A03, null), str, this.A06, (int) AbstractC42038JuL.A00(c2h4A0V, EnumC40024Iyo.A0V), this.A07));
        return AbstractC36439HSu.A0R(new IQY(null, AbstractC22362AkN.A0K(null, 8.0d, 0), EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0f, C39687ItF.A00, str, null, null, null, 1, 0, false), c41681s6, c2h4A0V, c29xA0M);
    }
}
