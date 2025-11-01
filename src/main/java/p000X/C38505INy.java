package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.INy */
/* loaded from: classes8.dex */
public final class C38505INy extends C1H4 {
    public float A00;
    public int A01;
    public C29X A02;
    public DAK A03;
    public C27806D5g A04;
    public EnumC39956Ixd A05;
    public String A06;
    public Function0 A07;
    public Function1 A08;
    public Function1 A09;
    public InterfaceC60216UDy A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C120855mo c120855mo = (C120855mo) C2J4.A00(c479229a, C43529Kgw.A00, AbstractC22352AkD.A1b(c479229a));
        Object objA00 = C2J4.A00(c479229a, C43530Kgx.A00, new Object[0]);
        InterfaceC60216UDy interfaceC60216UDy = this.A0A;
        Object objA002 = C2J4.A00(c479229a, C43759Kkh.A01(this, 44), new Object[]{interfaceC60216UDy});
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA00 = C61672qw.A00(C61672qw.A00(C61682qx.A00(null, C0RG.A0I, 0, jA0B), C0RG.A0Y, this.A00, 1), C0RG.A01, 100.0f, 0);
        Integer num = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num, 100.0f, 0);
        Object objA003 = C2J4.A00(c479229a, C43759Kkh.A01(c479229a, 45), new Object[0]);
        C08R c08rA04 = AbstractC76923hg.A04(c479229a, new E54(objA00, 8));
        C27096Con c27096Con = new C27096Con(C43759Kkh.A01(this, 43), 0);
        C29X c29x = this.A02;
        C61682qx c61682qxA0m = AbstractC22353AkE.A0m(0, jA0B);
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61682qxA0m);
        Integer numA0s = AbstractC22354AkF.A0s();
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s6);
        C120895ms.A04(c120895ms, interfaceC60216UDy, C43862KmY.A00, new E49(25, c29xA002, objA003, this, objA002));
        if (this.A0C) {
            C29X c29xA0J = AbstractC165637oT.A0J(C61672qw.A00(null, num, 100.0f, 0), 64.0d, 0);
            IKD ikd = new IKD();
            ikd.A00 = c29xA0J;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C120895ms.A02(ikd, c120895ms, AbstractC22351AkC.A00(590));
        }
        return new C120995n2(c4fk, null, null, null, null, c29xA0d, null, AnonymousClass657.A02(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120895ms.A01, c120855mo, c27096Con, null, null, null, null, null, null, null, null, numA0s, null, null, null, null, null, null, c08rA04, true, true, true, false, true, false, false);
    }
}
