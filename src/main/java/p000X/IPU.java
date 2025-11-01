package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IPU extends C1H4 {
    public final C27806D5g A00;
    public final C39457IpL A01;
    public final Function1 A02;
    public final Function1 A03;
    public final C29X A04;

    public IPU(C29X c29x, C27806D5g c27806D5g, C39457IpL c39457IpL, Function1 function1, Function1 function12) {
        C24750yX.A0J(function1, function12);
        C24750yX.A0G(c27806D5g, 6);
        this.A01 = c39457IpL;
        this.A02 = function1;
        this.A03 = function12;
        this.A04 = c29x;
        this.A00 = c27806D5g;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC162197iL interfaceC162197iLA02;
        C24750yX.A0G(c479229a, 0);
        C39457IpL c39457IpL = this.A01;
        String str = c39457IpL.A07;
        if (str == null || (interfaceC162197iLA02 = C5LL.A02(str, null)) == null) {
            return AbstractC22352AkD.A0P();
        }
        C29X c29x = this.A04;
        C43983Koa c43983KoaA00 = C43983Koa.A00(this, 17);
        Integer num = C0RG.A00;
        C50192Ix c50192Ix = new C50192Ix(num, c43983KoaA00);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c50192Ix);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = AbstractC41946JsF.A00;
        c2h4A0V.A00(new IPE(interfaceC162197iLA02, AbstractC165647oU.A0P(null, num, 0, j), C43757Kkf.A01(this, 14), C43757Kkf.A01(this, 15)));
        String str2 = c39457IpL.A04;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A06;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        long jA0F = AbstractC165627oS.A0F();
        return AbstractC165607oQ.A0a(new IQY(null, AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0j, 0, j), AbstractC22353AkE.A0m(0, AbstractC165627oS.A0B()), 0, jA0F), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39688ItG.A00(jA0F), str2, null, null, null, 1, 0, false), c41681s6, c2h4A0V, c29xA0d);
    }
}
