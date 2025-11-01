package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPk */
/* loaded from: classes8.dex */
public final class C38543IPk extends C1H4 {
    public int A00;
    public C29X A01;
    public C27806D5g A02;
    public C39458IpM A03;
    public EnumC40033Iyx A04;
    public Function1 A05;

    public C38543IPk(C29X c29x, C27806D5g c27806D5g, C39458IpM c39458IpM, EnumC40033Iyx enumC40033Iyx, Function1 function1, int i) {
        C18O.A1N(c39458IpM, 1, c29x);
        C24750yX.A0G(c27806D5g, 7);
        this.A03 = c39458IpM;
        this.A05 = function1;
        this.A00 = i;
        this.A04 = enumC40033Iyx;
        this.A01 = c29x;
        this.A02 = c27806D5g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C39458IpM c39458IpM = this.A03;
        if (c39458IpM.A00 == 0) {
            return AbstractC22352AkD.A0P();
        }
        C29X c29x = this.A01;
        Integer num = C0RG.A00;
        C61672qw c61672qwA0f = AbstractC22355AkG.A0f(num, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0f);
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA00 = C61682qx.A00(AbstractC22362AkN.A0W(c29xA0d, AbstractC165607oQ.A0s(C0RG.A1G, 0, AbstractC22358AkJ.A08()), 0, jA0B), C0RG.A02, 0, jA0B);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = c39458IpM.A02;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        Integer num2 = C0RG.A01;
        c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0O(C61672qw.A00(null, num2, 1.0f, 1), 16.0d, 0), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str, null, null, null, 1, 0, false));
        return AbstractC22354AkF.A0b(new C38550IPr(new C29X(null, null).A00(AbstractC165627oS.A0Y(null, num, C43983Koa.A00(this, 37))), this.A04, AbstractC480029j.A08(c2h4A0V, this.A00), num2, C43757Kkf.A01(this, 35)), c41681s6, c2h4A0V, c29xA00);
    }
}
