package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.IPx */
/* loaded from: classes8.dex */
public final class C38556IPx extends C1H4 {
    public final int A00;
    public final int A01;
    public final C27806D5g A02;
    public final C39453IpH A03;
    public final Function1 A04;
    public final Function1 A05;
    public final boolean A06;

    public C38556IPx(C27806D5g c27806D5g, C39453IpH c39453IpH, Function1 function1, Function1 function12, int i) {
        AbstractC93764aE.A0j(1, c39453IpH, function1, function12);
        C24750yX.A0G(c27806D5g, 5);
        this.A03 = c39453IpH;
        this.A04 = function1;
        this.A05 = function12;
        this.A00 = i;
        this.A02 = c27806D5g;
        this.A06 = true;
        this.A01 = 10;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43549KhG.A00);
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43550KhH.A00, new Object[0]);
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC60216UDy interfaceC60216UDy = this.A03.A02;
        JSK jsk = (JSK) AbstractC12100Xa.A0V(interfaceC60216UDy);
        C2JI.A00(c479229a, new C22431AlV(24, c120855mo, this, zBooleanValue), new Object[]{jsk != null ? jsk.A00 : null, bool});
        C29Y c29y = C29X.A02;
        C29X c29xA0N = AbstractC22362AkN.A0N(AbstractC165637oT.A0J(AbstractC165637oT.A0P(null, C0RG.A00, 0), 130.0d, 0), 10.0d, 0);
        C43757Kkf c43757KkfA01 = C43757Kkf.A01(c2jgA00, 32);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A00(C2H5.A0Q(anonymousClass655A0Y.A00, AbstractC165637oT.A0R(C61682qx.A00(null, C0RG.A1G, 0, AbstractC22352AkD.A05(this.A01)), C0RG.A0u, 2, false)), anonymousClass655A0Y, null, false);
        AnonymousClass655.A02(anonymousClass655A0Y, interfaceC60216UDy, C43874Kmk.A00, C36628Had.A00(this, 19));
        return new C120995n2(c4fk, null, null, null, null, c29xA0N, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, c120855mo, null, null, null, null, null, null, null, null, null, 2, null, null, null, null, c43757KkfA01, null, null, true, true, true, false, true, false, false);
    }
}
