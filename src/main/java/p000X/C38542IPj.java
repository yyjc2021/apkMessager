package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38542IPj extends C1H4 {
    public final int A00;
    public final C27806D5g A01;
    public final String A02;
    public final Function2 A03;
    public final InterfaceC60216UDy A04;
    public final C29X A05;

    public C38542IPj(C29X c29x, C27806D5g c27806D5g, String str, Function2 function2, InterfaceC60216UDy interfaceC60216UDy, int i) {
        C18P.A1J(interfaceC60216UDy, function2);
        AbstractC93754aD.A1M(c29x, c27806D5g);
        this.A04 = interfaceC60216UDy;
        this.A00 = i;
        this.A03 = function2;
        this.A02 = str;
        this.A05 = c29x;
        this.A01 = c27806D5g;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43541Kh8.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43540Kh7.A00);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA002);
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        int i = this.A00;
        C2JI.A00(c479229a, new C43390Kec(1, c120855moA00, this, c2jgA002, zA1Y, zBooleanValue), new Object[]{Integer.valueOf(i), bool});
        C29X c29x = this.A05;
        Integer num = C0RG.A00;
        C61672qw c61672qwA0f = AbstractC22355AkG.A0f(num, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0f);
        long jA0O = AbstractC36437HSs.A0O();
        Integer num2 = C0RG.A0C;
        C29X c29xA0U = AbstractC22360AkL.A0U(AbstractC165637oT.A0Q(AbstractC22362AkN.A0I(C61682qx.A00(c29xA0d, num2, 0, jA0O), 10.0d, 0), num, AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A3J, null), 2), num2, 1);
        C43757Kkf c43757KkfA01 = C43757Kkf.A01(c2jgA00, 17);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        int i2 = 0;
        for (Object obj : this.A04) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C39458IpM c39458IpM = (C39458IpM) obj;
            String str = this.A02;
            boolean zA1P = AnonymousClass001.A1P(i2, i);
            Function2 function2 = this.A03;
            C27806D5g c27806D5g = this.A01;
            C24750yX.A0G(c39458IpM, 2);
            AbstractC93754aD.A1M(function2, c27806D5g);
            IN7 in7 = new IN7();
            in7.A00 = i2;
            in7.A02 = c39458IpM;
            in7.A05 = zA1P;
            in7.A03 = str;
            in7.A04 = function2;
            in7.A01 = c27806D5g;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c120905mt.A02(in7, c39458IpM.A03);
            i2 = i3;
        }
        return new C120995n2(c4fk, null, null, null, null, c29xA0U, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, c120855moA00, null, null, null, null, null, null, null, null, null, 2, null, null, null, null, c43757KkfA01, null, null, true, true, true, false, true, false, false);
    }
}
